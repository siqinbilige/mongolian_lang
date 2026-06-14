package org.mongol.lang.siqinbilige.controller.service;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.dao.AlmasMongolDao;
import org.mongol.lang.siqinbilige.entity.AlmasMongol;
import org.mongol.lang.siqinbilige.utils.AlmasWordMap;
import org.mongol.lang.siqinbilige.utils.ConverterAlmas;
import org.mongol.lang.siqinbilige.utils.MongolWordMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@Controller
@RequestMapping("/service/puatounicode")
public class ServicePUAToUnicodeController {

	public static String FZSB_KEY_LOING_ID			= "US";
	public static String FZSB_KEY_PASSWORD			= "PW";
	public static String FZSB_KEY_TYPE				= "LX";
	public static String FZSB_KEY_FILE_NAME			= "FN";
	public static String FZSB_KEY_PAGE_NUMBER		= "PN";
	public static String FZSB_KEY_LINE				= "LN";
	public static String FZSB_KEY_NUMBER				= "NM";
	public static String FZSB_KEY_WORD					= "WD";
	public static String FZSB_KEY_POSITION					= "GP";
	public static String FZSB_KEY_SOURCE_CODE				= "SC";
	public static String FZSB_KEY_DESTINATION_CODE			= "DC";
	public static String FZSB_KEY_CONFIDENCE				= "CN";
	public static String FZSB_KEY_MULTI_SELECTTION			= "DC1";

//	public static String DOCUMENT_PATH = "O:/burgood/BMZH/DOC/";
	public static String DOCUMENT_PATH = "O:/burgood/BMZH/DOC2/";
	
	@Autowired
	private AlmasWordMap almasWordMap;

	@Autowired
	private MongolWordMap mongolWordMap;

	@Autowired
	private AlmasMongolDao almasMongolDao;

	@SuppressWarnings("unchecked")
	@PostMapping("/fzsb")
    @ResponseBody
	public Map<String,Object> post(@RequestBody Map<String,Object> dataMap) throws Exception {
		
        String json = "";
	    ObjectMapper objectMapper = new ObjectMapper();
	    try {
	        json = objectMapper.writeValueAsString(dataMap);
	        System.out.println(json.toString());
	    } catch (JsonProcessingException e) {
	        e.printStackTrace();
	    }

	    almasWordMap.load(false);
	    mongolWordMap.load(false);

	    StringBuffer sbSrc = new StringBuffer();
	    StringBuffer sbDes = new StringBuffer();
	    
	    List<String> listSrc = new ArrayList<String>();
	    List<String> listDes = new ArrayList<String>();
	    

    	List<Map<String,Object>> lineList =  (List<Map<String,Object>>)dataMap.get(FZSB_KEY_LINE);
    	for (Map<String, Object> lineMap : lineList) {
        	List<Map<String,String>> wordList =  (List<Map<String,String>>)lineMap.get(FZSB_KEY_WORD);
        	for (Map<String, String> wordMap : wordList) {
    			String sc  = ConverterAlmas.ligiture(wordMap.get(FZSB_KEY_SOURCE_CODE));
    			String dc  = wordMap.get(FZSB_KEY_DESTINATION_CODE);
    			if( dc == null || dc.trim().length() <= 0) {
    				if( almasWordMap.map.containsKey(sc) ) {
    					dc = almasWordMap.map.get(sc);
    				} else {
            			dc  = ConverterAlmas.convert(sc, almasWordMap, mongolWordMap);
    				}
    			} else {
    				AlmasMongol entity = new AlmasMongol();
    				entity.setId(0);
    				entity.setUserId(1);
    				entity.setUpdateDate(new Date());
    				entity.setAlmas(sc);
    				entity.setMongol(dc);
    				entity.setConfidence("100");
    				almasMongolDao.updateWithInsert(entity);
    				almasWordMap.map.put(sc, dc);
    				almasWordMap.mapC.put(sc, "100");
    			}
    			wordMap.put(FZSB_KEY_DESTINATION_CODE, dc);

    			String cn = "100";
    			if( almasWordMap.map.containsKey(sc) ) {
    				cn = almasWordMap.mapC.get(sc);
				} else if( mongolWordMap.map.containsKey(dc) ) {
					if( sc.length() <= 4 ) {
						cn = "75";
					} else {
						cn = "99";
					}
				} else if( mongolWordMap.mapCorrection.containsKey(dc) ) {
					if( sc.length() <= 4 ) {
						cn = "75";
					} else {
						cn = "95";
					}
				} else {
					cn = "75";
				}
				wordMap.put(FZSB_KEY_CONFIDENCE, cn );

				if( almasWordMap.map2.containsKey(sc) ) {
					wordMap.put(FZSB_KEY_MULTI_SELECTTION, almasWordMap.map2.get(sc));
				}

				if( !almasWordMap.map.containsKey(sc) && ConverterAlmas.map.containsKey( sc.substring(0,1) ) ) {
    				AlmasMongol entity = new AlmasMongol();
    				entity.setId(0);
    				entity.setUserId(1);
    				entity.setUpdateDate(new Date());
    				entity.setAlmas(sc);
    				entity.setMongol(dc);
    				entity.setConfidence(cn);
    				almasMongolDao.updateWithInsert(entity);
    				almasWordMap.map.put(sc, dc);
    				almasWordMap.mapC.put(sc, cn);
				}

				sbSrc.append(sc +" ");
				sbDes.append(dc +" ");

        	}

        	listSrc.add( sbSrc.toString() );
        	sbSrc = new StringBuffer();
        	listDes.add( sbDes.toString() );
        	sbDes = new StringBuffer();
		}

    	// For test
    	File path = new File(DOCUMENT_PATH);
        if(path.exists()){
		    String fn  = (String)dataMap.get(FZSB_KEY_FILE_NAME);
		    if( fn != null && fn.trim().length() > 0 ) {
				if( fn.indexOf(".") > 0 ) {
					fn = fn.substring(0,fn.indexOf("."));
				}
		
				String pn  = (String)dataMap.get(FZSB_KEY_PAGE_NUMBER);
			    if( pn != null && pn.trim().length() > 0 ) {
					pn = String.valueOf(Integer.valueOf(pn) + 1);
			        while ( pn.length() < 4 ) {
			        	pn = "0" + pn;
			        }

			        String fileName = DOCUMENT_PATH + fn + "/";
			        path = new File(fileName);
			        if(!path.exists()){
			        	path.mkdir();
			        }
			        fileName += pn;
			        
					Writer out = new BufferedWriter(new OutputStreamWriter(	new FileOutputStream(new File(fileName + ".txt")), "UTF8"));
					Writer outU = new BufferedWriter(new OutputStreamWriter(	new FileOutputStream(new File(fileName + "u.txt")), "UTF8"));
			
				    for (int i = 0; i < listSrc.size(); i++) {
				    	out.append(listSrc.get(i));
				    	out.append(System.getProperty("line.separator"));
				    	outU.append(listDes.get(i));
				    	outU.append(System.getProperty("line.separator"));
					}
			
				    out.flush();
					out.close();
					outU.flush();
					outU.close();
			    }
		    }
        }

		try {
	        json = objectMapper.writeValueAsString(dataMap);
	        System.out.println(json.toString());
	    } catch (JsonProcessingException e) {
	        e.printStackTrace();
	    }

	    return dataMap;
	}

}
