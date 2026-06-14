package org.mongol.lang.siqinbilige.controller.editor;

import java.util.Date;
import java.util.List;

import org.mongol.lang.siqinbilige.dao.MongolWordCorrectionDao;
import org.mongol.lang.siqinbilige.dao.MongolWordDao;
import org.mongol.lang.siqinbilige.dao.MongolWordOtherDao;
import org.mongol.lang.siqinbilige.dao.UserDao;
import org.mongol.lang.siqinbilige.entity.MongolWord;
import org.mongol.lang.siqinbilige.entity.MongolWordCorrection;
import org.mongol.lang.siqinbilige.entity.MongolWordOther;
import org.mongol.lang.siqinbilige.entity.User;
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
@RequestMapping("/editor/mongolwordother")
public class MongolWordOtherController {

	public static String HTML_PATH = "/editor/mongolwordother";

	@Autowired
	private UserDao userDao;

	@Autowired
	private MongolWordDao mongolWordDao;

	@Autowired
	private MongolWordCorrectionDao mongolWordCorrectionDao;

	@Autowired
	private MongolWordOtherDao mongolWordOtherDao;

	@Autowired
	private MongolWordMap mongolWordMap;

	@RequestMapping(value = "/list", method = RequestMethod.GET)
	String listGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model
			) {

		mongolWordMap.load(false);
		
		model.addAttribute("keyword", keyword);
		model.addAttribute("list", mongolWordOtherDao.found(keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	String listPost(
			@RequestParam("keyword") String keyword,
			Model model) {

		mongolWordMap.load(false);

		model.addAttribute("keyword", keyword);
		model.addAttribute("list", mongolWordOtherDao.found(keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.GET)
	public String detailGet(
			@RequestParam("id") long id,
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model) {

		mongolWordMap.load(false);

		MongolWordOther entity = new MongolWordOther();
		if( mongolWordOtherDao.exists(id) ) {
			entity = mongolWordOtherDao.getById(id);
		}

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", entity);

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.POST)
	public String detailPost(
			@RequestParam("id") long id,
			@RequestParam("word") String word,
			@RequestParam("keyword") String keyword,
			@RequestParam("delete") String delete,
			Model model) {

		mongolWordMap.load(false);

		if( !"1".equals(delete) ) {
			MongolWordOther entity = mongolWordOtherDao.getById(id);
			if ( entity != null && entity.getId() > 0 ) {
				if( !mongolWordMap.map.containsKey(entity.getWordAuto()) &&
					!mongolWordMap.mapCorrection.containsKey(entity.getWordAuto()) &&
					!entity.getWordAuto().equals(word) ) {

					if( !mongolWordCorrectionDao.exists(entity.getWordAuto()) ) {
						mongolWordMap.mapCorrection.put(entity.getWordAuto(), word);
						MongolWordCorrection mwc = new MongolWordCorrection();
						User loginUser = userDao.getByName(Utils.getLoginUserName());
						if( loginUser != null  ) {
							mwc.setUserId(loginUser.getId());
						}
						mwc.setUpdateDate(new Date());
						mwc.setInvalidWord(entity.getWordAuto());
						mwc.setValidWord(word);
	
						mongolWordCorrectionDao.updateWithInsert(mwc);
					}
				}

				if( !mongolWordMap.map.containsKey(word) ) {
					mongolWordMap.map.put(word, null);
					MongolWord mw = new MongolWord();
					User loginUser = userDao.getByName(Utils.getLoginUserName());
					if( loginUser != null  ) {
						mw.setUserId(loginUser.getId());
					}
					mw.setUpdateDate(new Date());
					mw.setWord(word);

					mongolWordDao.updateWithInsert(mw);
				}
			}
		}
		mongolWordOtherDao.delete(id);
		model.addAttribute("keyword", keyword);

		List<MongolWordOther> list = mongolWordOtherDao.found(keyword, 1);
		if( list != null && list.size() > 0 ) {
			return "redirect:" + HTML_PATH + "/detail?id=" + list.get(0).getId() + "&keyword=";
		} else {
			return "redirect:" + HTML_PATH + "/list";
		}

		//return HTML_PATH + "/list";
	}

}
