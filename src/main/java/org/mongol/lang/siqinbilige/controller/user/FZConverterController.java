package org.mongol.lang.siqinbilige.controller.user;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

import javax.servlet.http.HttpServletResponse;

import org.mongol.lang.siqinbilige.utils.Constants;
import org.mongol.lang.siqinbilige.utils.ConverterFangZheng;
import org.mongol.lang.siqinbilige.utils.ConverterFangZhengXML;
import org.mongol.lang.siqinbilige.utils.MongolWordMap;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@RequestMapping("/user/fzconverter")
@Controller
public class FZConverterController {

	final Logger logger = LoggerFactory.getLogger(FZConverterController.class);

	public static String HTML_PATH = "/user/fzconverter";

	@Autowired
	private MongolWordMap mongolWordMap;

	@RequestMapping(value="/", method = RequestMethod.GET)
	public String index(Model model) {

		model.addAttribute("srcText", "");
		model.addAttribute("desText", "");
		model.addAttribute("convertType", Constants.CONVERT_TYPE_MONGOLIAN);
		model.addAttribute("convertTypeMap", Constants.CONVERT_MAP_FZ);

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value="/", method = RequestMethod.POST)
	public String list(
			Model model,
			@RequestParam( "flag" ) String flag,
			@RequestParam( "flag2" ) String flag2,
			@RequestParam( "convertType" ) String convertType,
			@RequestParam( "srcText") String srcText,
            @RequestParam( name = "fileName", required = false) MultipartFile file,
			HttpServletResponse response) {

		mongolWordMap.load(false);

//		Document doc = Jsoup.parse(srcText);
//		srcText = doc.body().text();
//
		if( "file".equalsIgnoreCase(flag) ) {
	        if (file.getSize() > 0) {
	        	try {
	    			String fileName = file.getOriginalFilename().toLowerCase();

	    			response.setContentType("text/plain;charset=UTF-8");
	    			response.setHeader("Content-Disposition", "attachment; filename=" + new String(fileName.getBytes("UTF-8"), "ISO-8859-1"));
	    			if ( fileName.endsWith(".txt") && Constants.CONVERT_TYPE_MONGOLIAN.equals(convertType) &&  "FangZheng".equalsIgnoreCase(flag2)  ) {
	    				response.setCharacterEncoding("UTF_16LE");
	    			} else {
	    				response.setCharacterEncoding("UTF_8");
	    			}
	    			PrintWriter writer = response.getWriter();

	    			if( fileName.endsWith(".mbd") ) {
	    				fileName = fileName.replace(".mbd", ".txt");
		    			response.setHeader("Content-Disposition", "attachment; filename=" + new String(fileName.getBytes("UTF-8"), "ISO-8859-1"));
		    			String [] lines = ConverterFangZheng.convertToMongol(file.getBytes(),false).split("\r\n");
		    			for (int i = 0; i < lines.length; i++) {
		    				String line = UtilsMongolian.correctMongolianWords(lines[i], mongolWordMap.map, mongolWordMap.mapCorrection, null);
			                writer.write( line + "\r\n" );
		    			}
	    			} else {
			        	BufferedReader bufferedReader = null;
		    			if ( fileName.endsWith(".txt") && Constants.CONVERT_TYPE_FANGZHENG.equals(convertType) ) {
		    				bufferedReader = new BufferedReader(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_16LE));
		    			} else {
				        	bufferedReader = new BufferedReader(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8));
		    			}
			        	String line;
			        	while ((line = bufferedReader.readLine()) != null) {
			        		line = line.trim();
			    			if ( line.length() > 0 ) {
			    				if( Constants.CONVERT_TYPE_FANGZHENG.equals(convertType) ) {
			    					line = ConverterFangZhengXML.convertToMongol(line);
			    					line = UtilsMongolian.correctMongolianWords(line, mongolWordMap.map, mongolWordMap.mapCorrection, null);
			    				} else {
			    					if( "FangZheng".equalsIgnoreCase(flag2) ) {
			    						line = ConverterFangZhengXML.convertToFangZheng(line);
			    					} else {
				    					line = UtilsMongolian.correctMongolianWords(line, mongolWordMap.map, mongolWordMap.mapCorrection, null);
			    					}
			    				}
			    			}
	
			                writer.write(line + "\r\n");
			        	}

			        	bufferedReader.close();
	    			}

	    			writer.close();
	        	} catch (Exception e) {
					e.printStackTrace();
				}
	        }
			return null;
		} else {
			String convertText = "";
			if ( srcText.trim().length() > 0 ) {
				if( Constants.CONVERT_TYPE_FANGZHENG.equals(convertType) ) {
					if( "left".equalsIgnoreCase(flag) ) {
						convertText = ConverterFangZhengXML.convertToFangZheng(srcText);
						model.addAttribute("srcText", convertText.replaceAll("\r\n", "<br>"));
						model.addAttribute("desText", srcText.replaceAll("\r\n", "<br>"));
					} else {
						convertText = ConverterFangZhengXML.convertToMongol(srcText);
						convertText = UtilsMongolian.correctMongolianWords(convertText, mongolWordMap.map, mongolWordMap.mapCorrection, null);
						convertText = UtilsMongolian.checkMongolianWords(convertText, mongolWordMap);
						model.addAttribute("srcText", srcText.replaceAll("\r\n", "<br>"));
						model.addAttribute("desText", convertText.replaceAll("\r\n", "<br>"));
					}
				} else {
					convertText = srcText;
					convertText = UtilsMongolian.correctMongolianWords(convertText, mongolWordMap.map, mongolWordMap.mapCorrection, null);
					convertText = UtilsMongolian.checkMongolianWords(convertText, mongolWordMap);
					model.addAttribute("srcText", srcText.replaceAll("\r\n", "<br>"));
					model.addAttribute("desText", convertText.replaceAll("\r\n", "<br>"));
				}
			}

			model.addAttribute("convertType", convertType);
			model.addAttribute("convertTypeMap", Constants.CONVERT_MAP_FZ);

			return HTML_PATH + "/detail";

		}
	}

}
