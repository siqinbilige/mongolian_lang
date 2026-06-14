package org.mongol.lang.siqinbilige.controller.administrator;

import java.util.Date;

import org.mongol.lang.siqinbilige.dao.MenuDao;
import org.mongol.lang.siqinbilige.entity.Menu;
import org.mongol.lang.siqinbilige.utils.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/administrator/menu")
public class MenuController {

	public static String HTML_PATH = "/administrator/menu";

	@Autowired
	private MenuDao menuDao;

	@RequestMapping(value = "/list", method = RequestMethod.GET)
	String listGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model
			) {

		model.addAttribute("keyword", keyword);
		model.addAttribute("list", menuDao.found(keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	String listPost(
			@RequestParam("keyword") String keyword,
			Model model) {

		model.addAttribute("keyword", keyword);
		model.addAttribute("list", menuDao.found(keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.GET)
	public String detailGet(
			@RequestParam("id") long id,
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model) {

		Menu entity = new Menu();
		if( menuDao.exists(id) ) {
			entity = menuDao.getById(id);
		}

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", entity);
		model.addAttribute("authorities", Constants.AUTHORITY_MAP);
		model.addAttribute("enableds", Constants.ENABLED_MAP);

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.POST)
	public String detailPost(
			@RequestParam("id") long id,
			@RequestParam("menuName") String menuName,
			@RequestParam("menuUrl") String menuUrl,
			@RequestParam("authority") String authority,
			@RequestParam("menuOrder") int menuOrder,
			@RequestParam("active") int active,
			@RequestParam( "keyword") String keyword,
			Model model) {


		Menu entity = new Menu();
		if( menuDao.exists(id) ) {
			entity = menuDao.getById(id);
		}

		entity.setUpdateDate(new Date());
		entity.setMenuName(menuName);
		entity.setMenuUrl(menuUrl);
		entity.setAuthority(authority);
		entity.setMenuOrder(menuOrder);
		entity.setActive(active);
		
		menuDao.updateWithInsert(entity);

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", menuDao.getById(entity.getId()));
		model.addAttribute("authorities", Constants.AUTHORITY_MAP);
		model.addAttribute("enableds", Constants.ENABLED_MAP);

		return HTML_PATH + "/detail";
	}

}
