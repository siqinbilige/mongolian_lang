package org.mongol.lang.siqinbilige.controller.editor;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.mongol.lang.siqinbilige.dao.MongolWordDao;
import org.mongol.lang.siqinbilige.entity.MongolWord;
import org.mongol.lang.siqinbilige.utils.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/editor/mongolwordread")
public class MongolWordReadController {

	public static String KEY_WORD_LIST			= "wordList";

	@Autowired
	private MongolWordDao mongolWordDao;

	///@RequestMapping(method = RequestMethod.POST, produces="text/html;charset=UTF-8")
	@RequestMapping(method = RequestMethod.POST)
    @ResponseBody
	public List<String> post(
			@RequestParam(
			value = "keyword", required = false) String keyword,
			HttpServletRequest request
			) throws Exception {


		List<String> list = new ArrayList<String>();
		List<MongolWord> wordList = mongolWordDao.found(keyword, true, Constants.SELECT_LIMIT);
		for (MongolWord mongolWord : wordList) {
			list.add(mongolWord.getWord()+" ( "+ mongolWord.getSpelling() +" )");
		}

	    return list;
	}

}
