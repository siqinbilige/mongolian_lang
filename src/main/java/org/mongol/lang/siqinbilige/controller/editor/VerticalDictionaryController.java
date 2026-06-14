package org.mongol.lang.siqinbilige.controller.editor;

import java.util.Date;

import org.mongol.lang.siqinbilige.dao.UserDao;
import org.mongol.lang.siqinbilige.dao.VerticalDictionaryDao;
import org.mongol.lang.siqinbilige.entity.User;
import org.mongol.lang.siqinbilige.entity.VerticalDictionary;
import org.mongol.lang.siqinbilige.utils.Constants;
import org.mongol.lang.siqinbilige.utils.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/editor/verticaldictionary")
public class VerticalDictionaryController {

	public static String HTML_PATH = "/editor/verticaldictionary";

	@Autowired
	private UserDao userDao;

	@Autowired
	private VerticalDictionaryDao verticalDictionaryDao;

	@RequestMapping(value = "/list", method = RequestMethod.GET)
	String listGet(
			@RequestParam("dicType") int dicType,
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model) {

		model.addAttribute("dicType", dicType);
		model.addAttribute("dicTypeList", Constants.DICTIONARY_TYPE_MAP);
		model.addAttribute("keyword", keyword);
		model.addAttribute("list", verticalDictionaryDao.found(dicType, keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	String listPost(
			@RequestParam("dicType") int dicType,
			@RequestParam("keyword") String keyword,
			Model model) {

		model.addAttribute("dicType", dicType);
		model.addAttribute("dicTypeList", Constants.DICTIONARY_TYPE_MAP);
		model.addAttribute("keyword", keyword);
		model.addAttribute("list", verticalDictionaryDao.found(dicType, keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.GET)
	public String detailGet(
			@RequestParam("id") long id,
			@RequestParam("keyword") String keyword,
			Model model) {

		VerticalDictionary entity = new VerticalDictionary();
		if( verticalDictionaryDao.exists(id) ) {
			entity = verticalDictionaryDao.getById(id);
		}

		model.addAttribute("keyword", keyword);
		model.addAttribute("dicTypeList", Constants.DICTIONARY_TYPE_MAP);
		model.addAttribute("detail", entity);

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.POST)
	public String detailPost(
			@RequestParam("id") long id,
			@RequestParam("dicType") int dicType,
			@RequestParam("word") String word,
			@RequestParam("pronunciation") String pronunciation,
			@RequestParam("description") String description,
			@RequestParam("keyword") String keyword,
			Model model) {

		VerticalDictionary entity = new VerticalDictionary();
		entity.setId(id);
		User loginUser = userDao.getByName(Utils.getLoginUserName());
		if( loginUser != null  ) {
			entity.setUserId(loginUser.getId());
		}
		entity.setUpdateDate(new Date());
		entity.setDicType(dicType);
		entity.setWord(word);
		entity.setPronunciation(pronunciation);
		entity.setDescription(description);
		
		verticalDictionaryDao.updateWithInsert(entity);

		model.addAttribute("keyword", keyword);
		model.addAttribute("dicTypeList", Constants.DICTIONARY_TYPE_MAP);
		model.addAttribute("detail", entity);

		return HTML_PATH + "/detail";
	}

}
