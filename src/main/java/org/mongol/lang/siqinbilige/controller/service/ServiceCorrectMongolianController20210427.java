package org.mongol.lang.siqinbilige.controller.service;

import java.util.List;
import java.util.Map;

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
@RequestMapping("/service/correctmongol2")
public class ServiceCorrectMongolianController20210427 {

	public static String FZSB_KEY_LOING_ID			= "US";
	public static String FZSB_KEY_PASSWORD			= "PW";
	public static String FZSB_KEY_LINE				= "LN";
	public static String FZSB_KEY_MENKSOFT			= "MK";

	@Autowired
	private MongolWordMap mongolWordMap;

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

		String userId  = (String)dataMap.get(FZSB_KEY_LOING_ID);

		String password  = (String)dataMap.get(FZSB_KEY_PASSWORD);

		String menksoft  = (String)dataMap.get(FZSB_KEY_MENKSOFT);

		boolean isMenkSoft = false;
		if( "1".equals(menksoft) ) {
			isMenkSoft = true;
		}
		
    	List<String> lineList =  (List<String>)dataMap.get(FZSB_KEY_LINE);
    	for (int i = 0; i < lineList.size(); i++) {
    		lineList.set(i, UtilsMongolian.correctMongolianWords(lineList.get(i), mongolWordMap.map, mongolWordMap.mapCorrection, null ));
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
