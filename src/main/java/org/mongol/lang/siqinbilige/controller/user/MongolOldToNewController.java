package org.mongol.lang.siqinbilige.controller.user;

import javax.servlet.http.HttpServletResponse;

import org.mongol.lang.siqinbilige.utils.UtilsMongolianOldToNew;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping("/user/mongololdtonew")
@Controller
public class MongolOldToNewController {

	final Logger logger = LoggerFactory.getLogger(MongolOldToNewController.class);

	public static String HTML_PATH = "/user/mongololdtonew";

	@RequestMapping(value="/detail", method = RequestMethod.GET)
	public String index(Model model) {

		model.addAttribute("mongolOld", "");
		model.addAttribute("convertedText", "");

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value="/detail", method = RequestMethod.POST)
	public String list(
			Model model,
			@RequestParam("mongolOld") String mongolOld,
			HttpServletResponse response) {
		if ( mongolOld == null ) {
			mongolOld = "";
		}

		String mongolNew = "";

		if ( mongolOld.trim().length() > 0 ) {
			mongolNew = UtilsMongolianOldToNew.convert(mongolOld);
		}

		model.addAttribute("mongolOld", mongolOld);
		model.addAttribute("mongolNew", mongolNew);

		return HTML_PATH + "/detail";
	}

}
