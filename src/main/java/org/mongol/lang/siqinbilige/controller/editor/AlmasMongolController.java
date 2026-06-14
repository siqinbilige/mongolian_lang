package org.mongol.lang.siqinbilige.controller.editor;

import java.util.Date;

import org.mongol.lang.siqinbilige.dao.AlmasMongolDao;
import org.mongol.lang.siqinbilige.dao.MongolWordCorrectionDao;
import org.mongol.lang.siqinbilige.dao.UserDao;
import org.mongol.lang.siqinbilige.entity.AlmasMongol;
import org.mongol.lang.siqinbilige.entity.MongolWordCorrection;
import org.mongol.lang.siqinbilige.entity.User;
import org.mongol.lang.siqinbilige.utils.AlmasWordMap;
import org.mongol.lang.siqinbilige.utils.Constants;
import org.mongol.lang.siqinbilige.utils.MongolWordMap;
import org.mongol.lang.siqinbilige.utils.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/editor/almasmongol")
public class AlmasMongolController {

	public static String HTML_PATH = "/editor/almasmongol";

	@Autowired
	private UserDao userDao;

	@Autowired
	private AlmasMongolDao almasMongolDao;

	@Autowired
	private AlmasWordMap almasWordMap;

	@Autowired
	private MongolWordCorrectionDao mongolWordCorrectionDao;

	@Autowired
	private MongolWordMap mongolWordMap;

	@RequestMapping(value = "/list", method = RequestMethod.GET)
	String listGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model
			) {

		almasWordMap.load(false);
		mongolWordMap.load(false);

		model.addAttribute("keyword", keyword);
		model.addAttribute("list", almasMongolDao.found(keyword, Constants.SELECT_LIMIT));
		model.addAttribute("count", almasMongolDao.count(keyword));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	String listPost(
			@RequestParam("keyword") String keyword,
			Model model) {

		almasWordMap.load(false);

		model.addAttribute("keyword", keyword);
		model.addAttribute("list", almasMongolDao.found(keyword, Constants.SELECT_LIMIT));
		model.addAttribute("count", almasMongolDao.count(keyword));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.GET)
	public String detailGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			@RequestParam("id") long id,
			Model model) {

		almasWordMap.load(false);

		AlmasMongol entity = new AlmasMongol();
		if( almasMongolDao.exists(id) ) {
			entity = almasMongolDao.getById(id);
		}

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", entity);

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value = "/delete", method = RequestMethod.GET)
	public String delete(
			@RequestParam(value = "keyword", required = false) String keyword,
			@RequestParam("id") long id,
			Model model) {

		almasWordMap.load(false);

		if( almasMongolDao.exists(id) ) {
			almasMongolDao.delete(id);
		}

		model.addAttribute("keyword", keyword);
		model.addAttribute("list", almasMongolDao.found(keyword, Constants.SELECT_LIMIT));
		model.addAttribute("count", almasMongolDao.count(keyword));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.POST)
	public String detailPost(
			@RequestParam(value = "keyword", required = false) String keyword,
			@RequestParam("id") long id,
			@RequestParam("almas") String almas,
			@RequestParam("mongol") String mongol,
			@RequestParam("mongol2") String mongol2,
			@RequestParam("delete") String delete,
			Model model) {

		almasWordMap.load(false);

		if( "1".equals(delete) ) {
			almasMongolDao.delete(id);
			if( mongolWordMap.map.containsKey(almas) ) {
				mongolWordMap.map.remove(almas);
			}
			model.addAttribute("keyword", keyword);
			return HTML_PATH + "/list";
		}

		User loginUser = userDao.getByName(Utils.getLoginUserName());

		AlmasMongol entity = new AlmasMongol();
		if( almasMongolDao.exists(id) ) {
			entity = almasMongolDao.getById(id);
			if( entity.getMongol() != null && entity.getMongol().trim().length() > 0 &&
				mongol != null && mongol.trim().length() > 0 &&
				!mongol.equals(entity.getMongol()) &&
				entity.getMongol().trim().length() >= 4 &&
				!mongolWordMap.map.containsKey(entity.getMongol()) &&
				entity.getMongol().charAt(0) >= 0x1820 ) {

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
		entity.setAlmas(almas);
		entity.setMongol(mongol);
		entity.setMongol2(mongol2);
		entity.setConfidence("100");

		almasMongolDao.updateWithInsert(entity);
		almasWordMap.map.put(almas, mongol);
		almasWordMap.mapC.put(almas, "100");
		if( mongol2 != null && mongol2.trim().length() > 0 ) {
			almasWordMap.map2.put(almas, mongol2);
		}

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", almasMongolDao.getById(entity.getId()));

		return HTML_PATH + "/detail";
	}

}
