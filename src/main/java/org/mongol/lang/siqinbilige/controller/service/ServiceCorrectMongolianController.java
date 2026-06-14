package org.mongol.lang.siqinbilige.controller.service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.dao.MenksoftMongolDao;
import org.mongol.lang.siqinbilige.dao.SainbiligMongolDao;
import org.mongol.lang.siqinbilige.entity.MenksoftMongol;
import org.mongol.lang.siqinbilige.entity.SainbiligMongol;
import org.mongol.lang.siqinbilige.utils.ConverterCyrillic;
import org.mongol.lang.siqinbilige.utils.ConverterFangZhengXML;
import org.mongol.lang.siqinbilige.utils.ConverterMenkSoft;
import org.mongol.lang.siqinbilige.utils.ConverterSainBilig;
import org.mongol.lang.siqinbilige.utils.CyrillicMongolMap;
import org.mongol.lang.siqinbilige.utils.MenksoftWordMap;
import org.mongol.lang.siqinbilige.utils.MongolWordMap;
import org.mongol.lang.siqinbilige.utils.SainbiligWordMap;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@Controller
@RequestMapping("/service/correctmongol")
public class ServiceCorrectMongolianController {

	public static String USER_ID	= "FangZhengShuBan";
	public static String PASSWORD	= "1234567890";

	public static String FZSB_KEY_LOING_ID			= "US";
	public static String FZSB_KEY_SERVICE_TYPE		= "ST";
	public static String FZSB_KEY_PASSWORD			= "PW";
	public static String FZSB_KEY_LINE				= "LN";
	public static String FZSB_KEY_RESULT_CODE  		= "RC";
	public static String FZSB_KEY_ERROR_MESSAGE 	= "EM";

	public static String SERVICE_TYPE_MONTOL_TO_MONGOL		= "MONGOL_TO_MONGOL";
	public static String SERVICE_TYPE_MONTOL_TO_FANGZHENG	= "MONGOL_TO_FANGZHENG";
	public static String SERVICE_TYPE_FANGZHENG_TO_MONTOL	= "FANGZHENG_TO_MONGOL";
	public static String SERVICE_TYPE_CYRILLIC_TO_MONTOL	= "CYRILLIC_TO_MONGOL";

	public static String SERVICE_TYPE_MENKSOFT_TO_MONTOL	= "MENKSOFT_TO_MONGOL";
	public static String SERVICE_TYPE_SAINBILIG_TO_MONTOL	= "SAINBILIG_TO_MONGOL";

	@Autowired
	private MenksoftMongolDao menksoftMongolDao;

	@Autowired
	private MongolWordMap mongolWordMap;

	@Autowired
	private CyrillicMongolMap cyrillicMongolMap;

	@Autowired
	private MenksoftWordMap menksoftWordMap;

	@Autowired
	private SainbiligMongolDao sainbiligMongolDao;

	@Autowired
	private SainbiligWordMap sainbiligWordMap;

	@SuppressWarnings("unchecked")
	@PostMapping("/")
    @ResponseBody
	public Map<String,Object> post(@RequestBody Map<String,Object> dataMap) throws Exception {

        String json = "";
	    ObjectMapper objectMapper = new ObjectMapper();
	    try {
	        json = objectMapper.writeValueAsString(dataMap);
//	        System.out.println(json.toString());
	    } catch (JsonProcessingException e) {
	        e.printStackTrace();
	    }

	    mongolWordMap.load(false);
	    cyrillicMongolMap.load(false);
	    menksoftWordMap.load(false);
	    sainbiligWordMap.load(false);

		String userId  = (String)dataMap.get(FZSB_KEY_LOING_ID);

		String password  = (String)dataMap.get(FZSB_KEY_PASSWORD);

		String serviceType  = (String)dataMap.get(FZSB_KEY_SERVICE_TYPE);

		dataMap.put(FZSB_KEY_RESULT_CODE,	"0");
		dataMap.put(FZSB_KEY_ERROR_MESSAGE,	"");
		
		if( USER_ID.equals(userId) && PASSWORD.equals(password) ) {
			List<String> lineList =  (List<String>)dataMap.get(FZSB_KEY_LINE);
	    	for (int i = 0; i < lineList.size(); i++) {
	    		String line = "";
	    		if( SERVICE_TYPE_MONTOL_TO_MONGOL.equals(serviceType) ) {
	    			line = UtilsMongolian.correctMongolianWords(lineList.get(i), mongolWordMap.map, mongolWordMap.mapCorrection, null);
	    		} else if( SERVICE_TYPE_CYRILLIC_TO_MONTOL.equals(serviceType) ) {
	        		line = ConverterCyrillic.convertToMongol( line, mongolWordMap, cyrillicMongolMap, null );
	        		line = UtilsMongolian.correctMongolianWords(line, mongolWordMap.map, mongolWordMap.mapCorrection, null );
	    		} else if( SERVICE_TYPE_MONTOL_TO_FANGZHENG.equals(serviceType) ) {
	    			line = ConverterFangZhengXML.convertToFangZheng(lineList.get(i));
	    		} else if( SERVICE_TYPE_FANGZHENG_TO_MONTOL.equals(serviceType) ) {
	    			line = ConverterFangZhengXML.convertToMongol(lineList.get(i));
	    			line = UtilsMongolian.correctMongolianWords(line, mongolWordMap.map, mongolWordMap.mapCorrection, null);
	    		} else if( SERVICE_TYPE_MENKSOFT_TO_MONTOL.equals(serviceType) ) {
	    			Map<String,String> mapNewWord = new HashMap<String,String>();
	    			line = ConverterMenkSoft.convertToMongol(lineList.get(i), menksoftWordMap, mongolWordMap.map, mongolWordMap.mapCorrection, mapNewWord);
	    			line = UtilsMongolian.correctMongolianWords(line, mongolWordMap.map, mongolWordMap.mapCorrection, null);
	    			if( mapNewWord.size() > 0 ) {
	    				for (Map.Entry<String, String> entry : mapNewWord.entrySet()) {
//	    				    System.out.println(entry.getKey() + "/" + entry.getValue());

	    				    MenksoftMongol entity = new MenksoftMongol();
    						entity.setUserId(0);
	    					entity.setUpdateDate(new Date());
	    					entity.setMenksoft(entry.getKey());
	    					String [] words = entry.getValue().split(",");
	    					entity.setMongol(words[0]);
	    					entity.setConfirmed(Integer.valueOf( words[1] ));

	    					menksoftMongolDao.updateWithInsert(entity);
	    				}
	    			}
	    		} else if( SERVICE_TYPE_SAINBILIG_TO_MONTOL.equals(serviceType) ) {
	    			Map<String,String> mapNewWord = new HashMap<String,String>();
	    			line = ConverterSainBilig.convertToMongol(lineList.get(i), sainbiligWordMap, mongolWordMap.map, mongolWordMap.mapCorrection, mapNewWord);
	    			line = UtilsMongolian.correctMongolianWords(line, mongolWordMap.map, mongolWordMap.mapCorrection, null);
	    			if( mapNewWord.size() > 0 ) {
	    				for (Map.Entry<String, String> entry : mapNewWord.entrySet()) {
//	    				    System.out.println(entry.getKey() + "/" + entry.getValue());

	    					SainbiligMongol entity = new SainbiligMongol();
    						entity.setUserId(0);
	    					entity.setUpdateDate(new Date());
	    					entity.setSainbilig(entry.getKey());
	    					String [] words = entry.getValue().split(",");
	    					entity.setMongol(words[0]);
	    					entity.setConfirmed(Integer.valueOf( words[1] ));

	    					sainbiligMongolDao.updateWithInsert(entity);
	    				}
	    			}
	    		} else {
	    			lineList.set(i, UtilsMongolian.correctMongolianWords(lineList.get(i), mongolWordMap.map, mongolWordMap.mapCorrection, null));
	    		}
    			lineList.set(i, line);
			}
		} else {
			dataMap.put(FZSB_KEY_RESULT_CODE,	"E01");
			dataMap.put(FZSB_KEY_ERROR_MESSAGE,	"Login ID or Password not correct.");
		}

		try {
	        json = objectMapper.writeValueAsString(dataMap);
//	        System.out.println(json.toString());
	    } catch (JsonProcessingException e) {
	        e.printStackTrace();
	    }

	    return dataMap;
	}

}
