package org.mongol.lang.siqinbilige.controller.editor;

import java.util.Date;

import org.mongol.lang.siqinbilige.dao.CyrillicMongolMultiDao;
import org.mongol.lang.siqinbilige.dao.CyrillicMongolMultiRelationDao;
import org.mongol.lang.siqinbilige.dao.UserDao;
import org.mongol.lang.siqinbilige.entity.CyrillicMongolMulti;
import org.mongol.lang.siqinbilige.entity.CyrillicMongolMultiRelation;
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
@RequestMapping("/editor/cyrillicmongolmultirelation")
public class CyrillicMongolMultiRelationController {

	public static String HTML_PATH = "/editor/cyrillicmongolmultirelation";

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
			@RequestParam("parentId") long parentId,
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model
			) {

		cyrillicMongolMap.load(false);
		
		model.addAttribute("parentId", parentId);
		model.addAttribute("parentEntity", cyrillicMongolMultiDao.getById(parentId) );
		model.addAttribute("keyword", keyword);
		//model.addAttribute("list", cyrillicMongolMultiRelationDao.found(parentId, keyword, Constants.SELECT_LIMIT));
		model.addAttribute("list", cyrillicMongolMultiRelationDao.found(parentId, keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	String listPost(
			@RequestParam("parentId") long parentId,
			@RequestParam("keyword") String keyword,
			Model model) {

		cyrillicMongolMap.load(false);

		keyword = keyword.trim().toLowerCase();

		model.addAttribute("parentId", parentId);
		model.addAttribute("parentEntity", cyrillicMongolMultiDao.getById(parentId) );
		model.addAttribute("keyword", keyword);
		//model.addAttribute("list", cyrillicMongolMultiRelationDao.found(parentId, keyword, Constants.SELECT_LIMIT));
		model.addAttribute("list", cyrillicMongolMultiRelationDao.found(parentId, keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.GET)
	public String detailGet(
			@RequestParam("parentId") long parentId,
			@RequestParam(value = "keyword", required = false) String keyword,
			@RequestParam("id") long id,
			Model model) {

		cyrillicMongolMap.load(false);

		CyrillicMongolMultiRelation entity = new CyrillicMongolMultiRelation();
		if( cyrillicMongolMultiRelationDao.exists(id) ) {
			entity = cyrillicMongolMultiRelationDao.getById(id);
		}

		model.addAttribute("parentId", parentId);
		model.addAttribute("parentEntity", cyrillicMongolMultiDao.getById(parentId) );
		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", entity);

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.POST)
	public String detailPost(
			@RequestParam("parentId") long parentId,
			@RequestParam("id") long id,
			@RequestParam("cyrillicPrev") String cyrillicPrev,
			@RequestParam("cyrillicNext") String cyrillicNext,
			@RequestParam("mongol") String mongol,
			@RequestParam("keyword") String keyword,
			Model model) {

		cyrillicMongolMap.load(false);

		CyrillicMongolMultiRelation entity = new CyrillicMongolMultiRelation();
		entity.setId(id);
		User loginUser = userDao.getByName(Utils.getLoginUserName());
		if( loginUser != null  ) {
			entity.setUserId(loginUser.getId());
		}
		entity.setUpdateDate(new Date());
		entity.setParentId(parentId);
		entity.setCyrillicPrev(cyrillicPrev);
		entity.setCyrillicNext(cyrillicNext);
		entity.setMongol(mongol);

		cyrillicMongolMultiRelationDao.updateWithInsert(entity);
		CyrillicMongolMulti parent = cyrillicMongolMultiDao.getById(parentId);
		if( parent != null ) {
			cyrillicMongolMap.mapRelation.put(parent.getCyrillic(), cyrillicMongolMultiRelationDao.geWordsByParentId(parentId));
		}

		model.addAttribute("parentId", parentId);
		model.addAttribute("parentEntity", cyrillicMongolMultiDao.getById(parentId) );
		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", cyrillicMongolMultiRelationDao.getById(entity.getId()));

		return HTML_PATH + "/detail";
	}

}
