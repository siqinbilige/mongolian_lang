package org.mongol.lang.siqinbilige.controller.editor;

import java.util.Date;

import org.mongol.lang.siqinbilige.dao.CyrillicMongolAbbreviationDao;
import org.mongol.lang.siqinbilige.dao.UserDao;
import org.mongol.lang.siqinbilige.entity.CyrillicMongolAbbreviation;
import org.mongol.lang.siqinbilige.entity.User;
import org.mongol.lang.siqinbilige.utils.Constants;
import org.mongol.lang.siqinbilige.utils.CyrillicMongolMap;
import org.mongol.lang.siqinbilige.utils.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/editor/cyrillicmongolabbreviation")
public class CyrillicMongolAbbreviationController {

	public static String HTML_PATH = "/editor/cyrillicmongolabbreviation";

	@Autowired
	private UserDao userDao;

	@Autowired
	private CyrillicMongolAbbreviationDao cyrillicMongolAbbreviationDao;

	@Autowired
	private CyrillicMongolMap cyrillicMongolMap;

	@RequestMapping(value = "/list", method = RequestMethod.GET)
	String listGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model
			) {

		cyrillicMongolMap.load(false);

		model.addAttribute("keyword", keyword);
		model.addAttribute("list", cyrillicMongolAbbreviationDao.found(keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	String listPost(
			@RequestParam("keyword") String keyword,
			Model model) {

		cyrillicMongolMap.load(false);

		model.addAttribute("keyword", keyword);
		model.addAttribute("list", cyrillicMongolAbbreviationDao.found(keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.GET)
	public String detailGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			@RequestParam("id") long id,
			Model model) {

		cyrillicMongolMap.load(false);

		CyrillicMongolAbbreviation entity = new CyrillicMongolAbbreviation();
		if( cyrillicMongolAbbreviationDao.exists(id) ) {
			entity = cyrillicMongolAbbreviationDao.getById(id);
		}

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", entity);

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.POST)
	public String detailPost(
			@RequestParam("id") long id,
			@RequestParam("cyrillicShort") String cyrillicShort,
			@RequestParam("cyrillic") String cyrillic,
			@RequestParam("mongol") String mongol,
			@RequestParam("keyword") String keyword,
			Model model) {

		cyrillicMongolMap.load(false);

		CyrillicMongolAbbreviation entity = new CyrillicMongolAbbreviation();
		entity.setId(id);
		User loginUser = userDao.getByName(Utils.getLoginUserName());
		if( loginUser != null  ) {
			entity.setUserId(loginUser.getId());
		}
		entity.setUpdateDate(new Date());
		entity.setCyrillicShort(cyrillicShort);
		entity.setCyrillic(cyrillic);
		entity.setMongol(mongol);

		cyrillicMongolAbbreviationDao.updateWithInsert(entity);
		cyrillicMongolMap.mapAbbreviation.put(cyrillicShort, mongol);

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", cyrillicMongolAbbreviationDao.getById(entity.getId()));

		return HTML_PATH + "/detail";
	}

}
