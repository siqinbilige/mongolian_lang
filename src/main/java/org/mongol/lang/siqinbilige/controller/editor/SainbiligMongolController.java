package org.mongol.lang.siqinbilige.controller.editor;

import java.util.Date;

import org.mongol.lang.siqinbilige.dao.MongolWordCorrectionDao;
import org.mongol.lang.siqinbilige.dao.SainbiligMongolDao;
import org.mongol.lang.siqinbilige.dao.UserDao;
import org.mongol.lang.siqinbilige.entity.MongolWordCorrection;
import org.mongol.lang.siqinbilige.entity.SainbiligMongol;
import org.mongol.lang.siqinbilige.entity.User;
import org.mongol.lang.siqinbilige.utils.Constants;
import org.mongol.lang.siqinbilige.utils.MongolWordMap;
import org.mongol.lang.siqinbilige.utils.SainbiligWordMap;
import org.mongol.lang.siqinbilige.utils.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/editor/sainbiligmongol")
public class SainbiligMongolController {

	public static String HTML_PATH = "/editor/sainbiligmongol";

	@Autowired
	private UserDao userDao;

	@Autowired
	private SainbiligMongolDao sainbiligMongolDao;

	@Autowired
	private SainbiligWordMap sainbiligWordMap;

	@Autowired
	private MongolWordCorrectionDao mongolWordCorrectionDao;

	@Autowired
	private MongolWordMap mongolWordMap;

	@RequestMapping(value = "/list", method = RequestMethod.GET)
	String listGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model
			) {

		sainbiligWordMap.load(false);
		mongolWordMap.load(false);

		model.addAttribute("keyword", keyword);
		model.addAttribute("list", sainbiligMongolDao.found(keyword, Constants.SELECT_LIMIT));
		model.addAttribute("count", sainbiligMongolDao.count(keyword));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	String listPost(
			@RequestParam("keyword") String keyword,
			Model model) {

		sainbiligWordMap.load(false);
		mongolWordMap.load(false);

		model.addAttribute("keyword", keyword);
		model.addAttribute("list", sainbiligMongolDao.found(keyword, Constants.SELECT_LIMIT));
		model.addAttribute("count", sainbiligMongolDao.count(keyword));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.GET)
	public String detailGet(
			@RequestParam("id") long id,
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model) {

		sainbiligWordMap.load(false);
		mongolWordMap.load(false);

		SainbiligMongol entity = new SainbiligMongol();
		if( sainbiligMongolDao.exists(id) ) {
			entity = sainbiligMongolDao.getById(id);
		}

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", entity);

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.POST)
	public String detailPost(
			@RequestParam("id") long id,
			@RequestParam("sainbilig") String saingilig,
			@RequestParam("mongol") String mongol,
			@RequestParam("keyword") String keyword,
			@RequestParam("delete") String delete,
			Model model) {

		sainbiligWordMap.load(false);
		mongolWordMap.load(false);

		if( "1".equals(delete) ) {
			sainbiligMongolDao.delete(id);
			if( sainbiligWordMap.map.containsKey(saingilig) ) {
				sainbiligWordMap.map.remove(saingilig);
			}
			model.addAttribute("keyword", keyword);

			return "redirect:list";
			// return HTML_PATH + "/list";
		}

		User loginUser = userDao.getByName(Utils.getLoginUserName());

		SainbiligMongol entity = new SainbiligMongol();
		if( sainbiligMongolDao.exists(id) ) {
			entity = sainbiligMongolDao.getById(id);
			if( entity.getMongol() != null && entity.getMongol().trim().length() > 0 &&
				mongol != null && mongol.trim().length() > 0 &&
				!mongol.equals(entity.getMongol()) &&
				entity.getMongol().trim().length() >= 4 &&
				!sainbiligWordMap.map.containsKey(entity.getSainbilig()) &&
				entity.getMongol().charAt(0) >= 0x1820 &&
				entity.getMongol().indexOf(0x180A) < 0) {

				MongolWordCorrection entityMWC = new MongolWordCorrection();
				if(!mongolWordMap.mapCorrection.containsKey( entity.getMongol() )) {
					if( loginUser != null  ) {
						entityMWC.setUserId(loginUser.getId());
					}
					entityMWC.setUpdateDate(new Date());
					entityMWC.setInvalidWord(entity.getMongol());
					entityMWC.setValidWord(mongol);

					mongolWordCorrectionDao.updateWithInsert(entityMWC);
					mongolWordMap.mapCorrection.put(entity.getMongol(), mongol);
				}
			}
		}
		if( loginUser != null  ) {
			entity.setUserId(loginUser.getId());
		}
		entity.setUpdateDate(new Date());
		entity.setSainbilig(saingilig);
		entity.setMongol(mongol);
		entity.setConfirmed(100);
		
		sainbiligMongolDao.updateWithInsert(entity);
		sainbiligWordMap.map.put(saingilig, mongol);

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", sainbiligMongolDao.getById(entity.getId()));

		return HTML_PATH + "/detail";
	}

}
