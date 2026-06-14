package org.mongol.lang.siqinbilige.controller.editor;

import java.util.Date;

import org.mongol.lang.siqinbilige.dao.CyrillicMongolDao;
import org.mongol.lang.siqinbilige.dao.UserDao;
import org.mongol.lang.siqinbilige.entity.CyrillicMongol;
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
@RequestMapping("/editor/cyrillicmongol")
public class CyrillicMongolController {

	public static String HTML_PATH = "/editor/cyrillicmongol";

	@Autowired
	private UserDao userDao;

	@Autowired
	private CyrillicMongolDao cyrillicMongolDao;

	@Autowired
	private CyrillicMongolMap cyrillicMongolMap;

	@RequestMapping(value = "/list", method = RequestMethod.GET)
	String listGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model
			) {

		cyrillicMongolMap.load(false);
		
		int isCorrect = 0;
		int notTranslated = 0;
		
		model.addAttribute("isCorrect", isCorrect);
		model.addAttribute("notTranslated", notTranslated);
		model.addAttribute("keyword", keyword);
		model.addAttribute("list", cyrillicMongolDao.found(keyword, Constants.SELECT_LIMIT, isCorrect, notTranslated));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	String listPost(
			@RequestParam("keyword") String keyword,
			@RequestParam(value = "isCorrect", required = false) Integer isCorrect,
			@RequestParam(value = "notTranslated", required = false) Integer notTranslated,
			Model model) {

		cyrillicMongolMap.load(false);

		keyword = keyword.trim().toLowerCase();

		if( isCorrect == null ) {
			isCorrect = 0;
		}
		
		if( notTranslated == null ) {
			notTranslated = 0;
		}
		
		model.addAttribute("isCorrect", isCorrect);
		model.addAttribute("notTranslated", notTranslated);
		model.addAttribute("keyword", keyword);
		model.addAttribute("list", cyrillicMongolDao.found(keyword, Constants.SELECT_LIMIT, isCorrect, notTranslated));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.GET)
	public String detailGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			@RequestParam("id") long id,
			Model model) {

		cyrillicMongolMap.load(false);

		CyrillicMongol entity = new CyrillicMongol();
		if( cyrillicMongolDao.exists(id) ) {
			entity = cyrillicMongolDao.getById(id);
		}

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", entity);

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.POST)
	public String detailPost(
			@RequestParam("id") long id,
			@RequestParam("cyrillic") String cyrillic,
			@RequestParam("mongol") String mongol,
			@RequestParam("mongolOther") String mongolOther,
			@RequestParam("keyword") String keyword,
			@RequestParam(value = "isCorrect", required = false) Integer isCorrect,
			@RequestParam("delete") String delete,
			Model model) {

		if( isCorrect == null ) {
			isCorrect = 0;
		}
		
		cyrillicMongolMap.load(false);

		if( "1".equals(delete) ) {
			cyrillicMongolDao.delete(id);
			if( cyrillicMongolMap.map.containsKey(cyrillic) ) {
				cyrillicMongolMap.map.remove(cyrillic);
			}
			model.addAttribute("keyword", keyword);
			return HTML_PATH + "/list";
		}

		CyrillicMongol entity = new CyrillicMongol();
		entity.setId(id);
		User loginUser = userDao.getByName(Utils.getLoginUserName());
		if( loginUser != null  ) {
			entity.setUserId(loginUser.getId());
		}
		entity.setUpdateDate(new Date());
		entity.setCyrillic(cyrillic);
		entity.setMongol(mongol);
		entity.setMongolOther(mongolOther);
		entity.setIsCorrect(isCorrect.intValue());

		cyrillicMongolDao.updateWithInsert(entity);
		cyrillicMongolMap.map.put(cyrillic, mongol);
		cyrillicMongolMap.mapOther.put(cyrillic, mongolOther);

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", cyrillicMongolDao.getById(entity.getId()));

		return HTML_PATH + "/detail";
	}

}
