package org.mongol.lang.siqinbilige.controller.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.utils.ConverterCyrillic;
import org.mongol.lang.siqinbilige.utils.CyrillicMongolMap;
import org.mongol.lang.siqinbilige.utils.MongolWordMap;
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
@RequestMapping("/service/cyrillictomongol")
public class ServiceCyrillicToMongolianController {

	public static String KEY_LOING_ID			= "US";
	public static String KEY_PASSWORD			= "PW";
	public static String KEY_LINE				= "LN";

	@Autowired
	private MongolWordMap mongolWordMap;

	@Autowired
	private CyrillicMongolMap cyrillicMongolMap;

	@SuppressWarnings("unchecked")
	@PostMapping("/")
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

	    mongolWordMap.load(false);
	    cyrillicMongolMap.load(false);

		String userId  = (String)dataMap.get(KEY_LOING_ID);

		String password  = (String)dataMap.get(KEY_PASSWORD);

		Map<String,String> nMap = new HashMap<String,String>();
    	List<String> lineList =  (List<String>)dataMap.get(KEY_LINE);
    	for (int i = 0; i < lineList.size(); i++) {
    		String line = lineList.get(i);
    		line = ConverterCyrillic.convertToMongol( line, mongolWordMap, cyrillicMongolMap, nMap );
    		line = UtilsMongolian.correctMongolianWords(line, mongolWordMap.map, mongolWordMap.mapCorrection, null );
    		lineList.set(i, line);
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
