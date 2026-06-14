package org.mongol.lang.siqinbilige.controller.user;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

import javax.servlet.http.HttpServletResponse;

import org.mongol.lang.siqinbilige.utils.Constants;
import org.mongol.lang.siqinbilige.utils.ConverterFangZheng;
import org.mongol.lang.siqinbilige.utils.ConverterHas;
import org.mongol.lang.siqinbilige.utils.ConverterMenkSoft;
import org.mongol.lang.siqinbilige.utils.ConverterSainBilig;
import org.mongol.lang.siqinbilige.utils.HasWordMap;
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
import org.springframework.web.multipart.MultipartFile;

@RequestMapping("/user/tomongol")
@Controller
public class ToMongolController {

	final Logger logger = LoggerFactory.getLogger(ToMongolController.class);

	public static String HTML_PATH = "/user/tomongol";

	@Autowired
	private MongolWordMap mongolWordMap;

	@Autowired
	private MenksoftWordMap menksoftWordMap;

	@Autowired
	private SainbiligWordMap sainbiligWordMap;

	@Autowired
	private HasWordMap hasWordMap;

	@RequestMapping(value="/", method = RequestMethod.GET)
	public String index(Model model) {

		model.addAttribute("srcText", "");
		model.addAttribute("desText", "");
		model.addAttribute("convertType", Constants.CONVERT_TYPE_MONGOLIAN);
		model.addAttribute("convertTypeMap", Constants.CONVERT_MAP_MW);

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value="/", method = RequestMethod.POST)
	public String list(
			Model model,
			@RequestParam( "flag" ) String flag,
			@RequestParam( "convertType" ) String convertType,
			@RequestParam( "srcText") String srcText,
            @RequestParam( name = "fileName", required = false) MultipartFile file,
			HttpServletResponse response) {

		mongolWordMap.load(false);
		menksoftWordMap.load(false);
		sainbiligWordMap.load(false);
		hasWordMap.load(false);

		if( "file".equalsIgnoreCase(flag) ) {
	        if (file.getSize() > 0) {
	        	try {
// 				String text = ConverterFangZheng.convertToMongol(Utils.read(listOfFiles[j].getPath()),false);

	    			String fileName = file.getOriginalFilename().toLowerCase();

	    			response.setContentType("text/plain;charset=UTF-8");
	    			response.setHeader("Content-Disposition", "attachment; filename=" + new String(fileName.getBytes("UTF-8"), "ISO-8859-1"));
    				response.setCharacterEncoding("UTF_8");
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
			        	BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8));
			        	String line;
			        	while ((line = bufferedReader.readLine()) != null) {
			        		line = line.trim();
			    			if ( line.length() > 0 ) {
			    				if( Constants.CONVERT_TYPE_MENKSOFT.equals(convertType) ) {
			    					line = ConverterMenkSoft.convertToMongol(line,menksoftWordMap);
			    					line = UtilsMongolian.correctMongolianWords(line, mongolWordMap.map, mongolWordMap.mapCorrection, null);
			    				} else if( Constants.CONVERT_TYPE_SAINBILIG.equals(convertType) ) {
			    					line = ConverterSainBilig.convertToMongol(line,sainbiligWordMap);
			    					line = UtilsMongolian.correctMongolianWords(line, mongolWordMap.map, mongolWordMap.mapCorrection, null);
			    				} else if( Constants.CONVERT_TYPE_HAS.equals(convertType) ) {
			    					line = ConverterHas.convertToMongol(line,hasWordMap);
			    					line = UtilsMongolian.correctMongolianWords(line, mongolWordMap.map, mongolWordMap.mapCorrection, null);
			    				} else {
			    					line = UtilsMongolian.correctMongolianWords(line, mongolWordMap.map, mongolWordMap.mapCorrection, null);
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
//			Document doc = Jsoup.parse(srcText);
//			srcText = doc.body().text();

			String srcTextTemp = srcText;
			srcTextTemp = srcTextTemp.replaceAll("&quot;", "\"");
			srcTextTemp = srcTextTemp.replaceAll("&amp;", "&");
			srcTextTemp = srcTextTemp.replaceAll("&lt;", "<");
			srcTextTemp = srcTextTemp.replaceAll("&gt;", ">");

			String convertText = "";
			if ( srcTextTemp.trim().length() > 0 ) {
				if( Constants.CONVERT_TYPE_MENKSOFT.equals(convertType) ) {
					convertText = ConverterMenkSoft.convertToMongol(srcTextTemp,menksoftWordMap);
					convertText = UtilsMongolian.correctMongolianWords(convertText, mongolWordMap.map, mongolWordMap.mapCorrection, null);
				} else if( Constants.CONVERT_TYPE_SAINBILIG.equals(convertType) ) {
					convertText = ConverterSainBilig.convertToMongol(srcTextTemp,sainbiligWordMap);
					convertText = UtilsMongolian.correctMongolianWords(convertText, mongolWordMap.map, mongolWordMap.mapCorrection, null);
				} else if( Constants.CONVERT_TYPE_HAS.equals(convertType) ) {
					convertText = ConverterHas.convertToMongol(srcTextTemp,hasWordMap);
					convertText = UtilsMongolian.correctMongolianWords(convertText, mongolWordMap.map, mongolWordMap.mapCorrection, null);
				} else {
					convertText = srcTextTemp;
					convertText = UtilsMongolian.correctMongolianWords(convertText, mongolWordMap.map, mongolWordMap.mapCorrection, null);
				}
				convertText = UtilsMongolian.checkMongolianWords(convertText, mongolWordMap);
			}

			model.addAttribute("srcText", srcText.replaceAll("\r\n", "<br>"));
			model.addAttribute("desText", convertText);
			model.addAttribute("convertType", convertType);
			model.addAttribute("convertTypeMap", Constants.CONVERT_MAP_MW);

			return HTML_PATH + "/detail";

		}
	}

}
