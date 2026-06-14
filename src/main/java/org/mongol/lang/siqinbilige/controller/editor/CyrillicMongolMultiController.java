package org.mongol.lang.siqinbilige.controller.editor;

import java.util.Date;

import org.mongol.lang.siqinbilige.dao.CyrillicMongolMultiDao;
import org.mongol.lang.siqinbilige.dao.CyrillicMongolMultiRelationDao;
import org.mongol.lang.siqinbilige.dao.UserDao;
import org.mongol.lang.siqinbilige.entity.CyrillicMongolMulti;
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
@RequestMapping("/editor/cyrillicmongolmulti")
public class CyrillicMongolMultiController {

	public static String HTML_PATH = "/editor/cyrillicmongolmulti";

	@Autowired
	private UserDao userDao;

	@Autowired
	private CyrillicMongolMultiDao cyrillicMongolMultiDao;

	@Autowired
	private CyrillicMongolMultiRelationDao cyrillicMongolMultiRelationDao;

	@Autowired
	private CyrillicMongolMap cyrillicMongolMap;

	@RequestMapping(value = "/list", method = RequestMethod.GET)
	String listGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model
			) {

		cyrillicMongolMap.load(false);
		
		model.addAttribute("keyword", keyword);
		model.addAttribute("list", cyrillicMongolMultiDao.found(keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	String listPost(
			@RequestParam("keyword") String keyword,
			Model model) {

		cyrillicMongolMap.load(false);

		keyword = keyword.trim().toLowerCase();

		model.addAttribute("keyword", keyword);
		model.addAttribute("list", cyrillicMongolMultiDao.found(keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.GET)
	public String detailGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			@RequestParam("id") long id,
			Model model) {

		cyrillicMongolMap.load(false);

		CyrillicMongolMulti entity = new CyrillicMongolMulti();
		if( cyrillicMongolMultiDao.exists(id) ) {
			entity = cyrillicMongolMultiDao.getById(id);
		}

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", entity);

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.POST)
	public String detailPost(
			@RequestParam("id") long id,
			@RequestParam("cyrillic") String cyrillic,
			@RequestParam("keyword") String keyword,
			Model model) {

		cyrillicMongolMap.load(false);

		CyrillicMongolMulti entity = new CyrillicMongolMulti();
		entity.setId(id);
		User loginUser = userDao.getByName(Utils.getLoginUserName());
		if( loginUser != null  ) {
			entity.setUserId(loginUser.getId());
		}
		entity.setUpdateDate(new Date());
		entity.setCyrillic(cyrillic);

		cyrillicMongolMultiDao.updateWithInsert(entity);
		cyrillicMongolMap.mapRelation.put(cyrillic, cyrillicMongolMultiRelationDao.geWordsByParentId(id));

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", cyrillicMongolMultiDao.getById(entity.getId()));

		return HTML_PATH + "/detail";
	}

}
