package org.mongol.lang.siqinbilige.controller.user;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

import org.mongol.lang.siqinbilige.dao.CyrillicMongolDao;
import org.mongol.lang.siqinbilige.dao.MenksoftMongolDao;
import org.mongol.lang.siqinbilige.entity.MenksoftMongol;
import org.mongol.lang.siqinbilige.utils.Constants;
import org.mongol.lang.siqinbilige.utils.ConverterCyrillic;
import org.mongol.lang.siqinbilige.utils.ConverterMenkSoft;
import org.mongol.lang.siqinbilige.utils.ConverterSainBilig;
import org.mongol.lang.siqinbilige.utils.CyrillicMongolMap;
import org.mongol.lang.siqinbilige.utils.MenksoftWordMap;
import org.mongol.lang.siqinbilige.utils.MongolWordMap;
import org.mongol.lang.siqinbilige.utils.SainbiligWordMap;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping("/user/cyrillictomongol")
@Controller
public class CyrillicToMongolController {

	final Logger logger = LoggerFactory.getLogger(CyrillicToMongolController.class);

	public static String HTML_PATH = "/user/cyrillictomongol";

	@Autowired
	private MenksoftMongolDao menksoftMongolDao;

	@Autowired
	private CyrillicMongolDao cyrillicMongolDao;

	@Autowired
	private MongolWordMap mongolWordMap;

	@Autowired
	private CyrillicMongolMap cyrillicMongolMap;

	@Autowired
	private MenksoftWordMap menksoftWordMap;

	@Autowired
	private SainbiligWordMap sainbiligWordMap;

	@RequestMapping(value="/detail", method = RequestMethod.GET)
	public String index(Model model) {

		model.addAttribute("convertType", Constants.CONVERT_TYPE_CYRILLIC);
		model.addAttribute("convertTypeMap", Constants.CONVERT_MAP);

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value="/convert", method = RequestMethod.POST)
	public String list(
			Model model,
			@RequestParam("cyrillic") String cyrillic,
			@RequestParam("convertType") String convertType,
			HttpServletResponse response) {

		mongolWordMap.load(false);
		menksoftWordMap.load(false);

		if ( cyrillic == null ) {
			cyrillic = "";
		}

		String convertText = "";
		
		if ( cyrillic.trim().length() > 0 ) {
			if( Constants.CONVERT_TYPE_CYRILLIC.equals(convertType) ) {
				Map<String,String> nMap = new HashMap<String,String>();
				convertText = ConverterCyrillic.convertToMongol( cyrillic, mongolWordMap, cyrillicMongolMap, nMap );
//				if( nMap != null && nMap.size() > 0 ) {
//					for (Map.Entry<String, String> entry : nMap.entrySet()) {
//						CyrillicMongol cyrillicMongol = new CyrillicMongol();
//						cyrillicMongol.setCyrillic(entry.getKey().toLowerCase());
//						cyrillicMongol.setMongol(entry.getValue());
//						cyrillicMongol.setIsCorrect(1);
//						cyrillicMongolDao.updateWithInsert(cyrillicMongol);
//					}
//				}
				convertText = UtilsMongolian.correctMongolianWords(convertText, mongolWordMap.map, mongolWordMap.mapCorrection, null );
			} else if( Constants.CONVERT_TYPE_MENKSOFT.equals(convertType) ) {
    			Map<String,String> mapNewWord = new HashMap<String,String>();
				convertText = ConverterMenkSoft.convertToMongol(cyrillic,menksoftWordMap, mongolWordMap.map, mongolWordMap.mapCorrection, mapNewWord);
				convertText = UtilsMongolian.correctMongolianWords(convertText, mongolWordMap.map, mongolWordMap.mapCorrection, null );
    			if( mapNewWord.size() > 0 ) {
    				for (Map.Entry<String, String> entry : mapNewWord.entrySet()) {
    				    System.out.println(entry.getKey() + "/" + entry.getValue());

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
			} else if( Constants.CONVERT_TYPE_SAINBILIG.equals(convertType) ) {
				convertText = ConverterSainBilig.convertToMongol(cyrillic,sainbiligWordMap);
				convertText = UtilsMongolian.correctMongolianWords(convertText, mongolWordMap.map, mongolWordMap.mapCorrection, null );
			} else {
				convertText = cyrillic;
				convertText = UtilsMongolian.correctMongolianWords(convertText, mongolWordMap.map, mongolWordMap.mapCorrection, null );
			}
			convertText = UtilsMongolian.checkMongolianWords(convertText, mongolWordMap);
		}

		model.addAttribute("convertText", convertText);

		return HTML_PATH + "/convert";
	}

}
