package org.mongol.lang.siqinbilige.controller.editor;

import java.util.Date;

import org.mongol.lang.siqinbilige.dao.MongolWordOldNewDao;
import org.mongol.lang.siqinbilige.dao.UserDao;
import org.mongol.lang.siqinbilige.entity.MongolWordOldNew;
import org.mongol.lang.siqinbilige.entity.User;
import org.mongol.lang.siqinbilige.utils.Constants;
import org.mongol.lang.siqinbilige.utils.MongolWordOldNewMap;
import org.mongol.lang.siqinbilige.utils.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/editor/mongolwordoldnew")
public class MongolWordOldNewController {

	public static String HTML_PATH = "/editor/mongolwordoldnew";

	@Autowired
	private UserDao userDao;

	@Autowired
	private MongolWordOldNewDao mongolWordOldNewDao;

	@Autowired
	private MongolWordOldNewMap mongolWordOldNewMap;

	@RequestMapping(value = "/list", method = RequestMethod.GET)
	String listGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model
		) {

		mongolWordOldNewMap.load(false);
		
		model.addAttribute("keyword", keyword);
		model.addAttribute("list", mongolWordOldNewDao.found(keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	String listPost(
			@RequestParam("keyword") String keyword,
			Model model) {

		mongolWordOldNewMap.load(false);

		model.addAttribute("keyword", keyword);
		model.addAttribute("list", mongolWordOldNewDao.found(keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.GET)
	public String detailGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			@RequestParam("id") long id,
			Model model) {

		mongolWordOldNewMap.load(false);

		MongolWordOldNew entity = new MongolWordOldNew();
		if( mongolWordOldNewDao.exists(id) ) {
			entity = mongolWordOldNewDao.getById(id);
		}

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", entity);

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.POST)
	public String detailPost(
			@RequestParam("keyword") String keyword,
			@RequestParam("id") long id,
			@RequestParam("wordOld") String wordOld,
			@RequestParam("wordNew") String wordNew,
			@RequestParam("delete") String delete,
			Model model) {

		if( "1".equals(delete) ) {
			mongolWordOldNewDao.delete(id);
			model.addAttribute("keyword", keyword);
			return HTML_PATH + "/list";
		}

		mongolWordOldNewMap.load(false);

		MongolWordOldNew entity = new MongolWordOldNew();
		entity.setId(id);
		User loginUser = userDao.getByName(Utils.getLoginUserName());
		if( loginUser != null  ) {
			entity.setUserId(loginUser.getId());
		}
		entity.setUpdateDate(new Date());
		entity.setWordOld(wordOld);
		entity.setWordNew(wordNew);
		
		mongolWordOldNewDao.updateWithInsert(entity);
		mongolWordOldNewMap.map.put(wordOld, wordNew);

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", mongolWordOldNewDao.getById(entity.getId()));

		return HTML_PATH + "/detail";
	}

}
