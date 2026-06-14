package org.mongol.lang.siqinbilige.controller.editor;

import java.util.Date;

import org.mongol.lang.siqinbilige.dao.CyrillicDictionaryDao;
import org.mongol.lang.siqinbilige.dao.UserDao;
import org.mongol.lang.siqinbilige.entity.CyrillicDictionary;
import org.mongol.lang.siqinbilige.entity.User;
import org.mongol.lang.siqinbilige.utils.Constants;
import org.mongol.lang.siqinbilige.utils.ConverterCyrillic;
import org.mongol.lang.siqinbilige.utils.CyrillicMongolMap;
import org.mongol.lang.siqinbilige.utils.MongolWordMap;
import org.mongol.lang.siqinbilige.utils.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/editor/cyrillicdictionary")
public class CyrillicDictionaryController {

	public static String HTML_PATH = "/editor/cyrillicdictionary";

	@Autowired
	private UserDao userDao;

	@Autowired
	private CyrillicDictionaryDao cyrillicDictionaryDao;

	@Autowired
	private MongolWordMap mongolWordMap;

	@Autowired
	private CyrillicMongolMap cyrillicMongolMap;

	@RequestMapping(value = "/list", method = RequestMethod.GET)
	String listGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			@RequestParam("dicType") int dicType,
			Model model) {

		mongolWordMap.load(false);
		cyrillicMongolMap.load(false);

		model.addAttribute("dicType", dicType);
		model.addAttribute("dicTypeList", ConverterCyrillic.DICTIONARY_TYPE_MAP);
		model.addAttribute("keyword", keyword);
		model.addAttribute("list", cyrillicDictionaryDao.found(dicType, keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	String listPost(
			@RequestParam("dicType") int dicType,
			@RequestParam("keyword") String keyword,
			Model model) {

		mongolWordMap.load(false);
		cyrillicMongolMap.load(false);

		model.addAttribute("dicType", dicType);
		model.addAttribute("dicTypeList", ConverterCyrillic.DICTIONARY_TYPE_MAP);
		model.addAttribute("keyword", keyword);
		model.addAttribute("list", cyrillicDictionaryDao.found(dicType, keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.GET)
	public String detailGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			@RequestParam("id") long id,
			Model model) {

		mongolWordMap.load(false);
		cyrillicMongolMap.load(false);

		CyrillicDictionary entity = new CyrillicDictionary();
		if( cyrillicDictionaryDao.exists(id) ) {
			entity = cyrillicDictionaryDao.getById(id);
		}
		entity.setDescriptionMongol(ConverterCyrillic.convertToMongol(entity.getDescription(), mongolWordMap, cyrillicMongolMap, null));

		model.addAttribute("keyword", keyword);
		model.addAttribute("dicTypeList", ConverterCyrillic.DICTIONARY_TYPE_MAP);
		model.addAttribute("detail", entity);

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.POST)
	public String detailPost(
			@RequestParam("id") long id,
			@RequestParam("dicType") int dicType,
			@RequestParam("cyrillic") String cyrillic,
			@RequestParam("mongol") String mongol,
			@RequestParam("description") String description,
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model) {

		mongolWordMap.load(false);
		cyrillicMongolMap.load(false);

		CyrillicDictionary entity = new CyrillicDictionary();
		entity.setId(id);
		User loginUser = userDao.getByName(Utils.getLoginUserName());
		if( loginUser != null  ) {
			entity.setUserId(loginUser.getId());
		}
		entity.setUpdateDate(new Date());
		entity.setDicType(dicType);
		entity.setCyrillic(cyrillic);
		entity.setMongol(mongol);
		entity.setDescription(description);
		
		cyrillicDictionaryDao.updateWithInsert(entity);
		entity.setDescriptionMongol(ConverterCyrillic.convertToMongol(entity.getDescription(), mongolWordMap, cyrillicMongolMap, null));

		model.addAttribute("keyword", keyword);
		model.addAttribute("dicTypeList", ConverterCyrillic.DICTIONARY_TYPE_MAP);
		model.addAttribute("detail", entity);

		return HTML_PATH + "/detail";
	}

}
