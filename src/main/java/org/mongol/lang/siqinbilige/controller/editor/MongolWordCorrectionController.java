package org.mongol.lang.siqinbilige.controller.editor;

import java.util.Date;
import java.util.Map;

import org.mongol.lang.siqinbilige.dao.MongolWordCorrectionDao;
import org.mongol.lang.siqinbilige.dao.MongolWordDao;
import org.mongol.lang.siqinbilige.dao.UserDao;
import org.mongol.lang.siqinbilige.entity.MongolWord;
import org.mongol.lang.siqinbilige.entity.MongolWordCorrection;
import org.mongol.lang.siqinbilige.entity.User;
import org.mongol.lang.siqinbilige.utils.Constants;
import org.mongol.lang.siqinbilige.utils.MongolWordMap;
import org.mongol.lang.siqinbilige.utils.Utils;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.mongol.lang.siqinbilige.utils.UtilsMongolianDagabvri;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/editor/mongolwordcorrection")
public class MongolWordCorrectionController {

	public static String HTML_PATH = "/editor/mongolwordcorrection";

	@Autowired
	private UserDao userDao;

	@Autowired
	private MongolWordDao mongolWordDao;

	@Autowired
	private MongolWordCorrectionDao mongolWordCorrectionDao;

	@Autowired
	private MongolWordMap mongolWordMap;

	@RequestMapping(value = "/list", method = RequestMethod.GET)
	String listGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model
			) {

		mongolWordMap.load(false);
		
		model.addAttribute("keyword", keyword);
		model.addAttribute("list", mongolWordCorrectionDao.found(keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	String listPost(
			@RequestParam("keyword") String keyword,
			Model model) {

		mongolWordMap.load(false);

		model.addAttribute("keyword", keyword);
		model.addAttribute("list", mongolWordCorrectionDao.found(keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.GET)
	public String detailGet(
			@RequestParam("id") long id,
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model) {

		mongolWordMap.load(false);

		MongolWordCorrection entity = new MongolWordCorrection();
		if( mongolWordCorrectionDao.exists(id) ) {
			entity = mongolWordCorrectionDao.getById(id);
		}

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", entity);

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.POST)
	public String detailPost(
			@RequestParam("id") long id,
			@RequestParam("invalidWord") String invalidWord,
			@RequestParam("validWord") String validWord,
			@RequestParam("keyword") String keyword,
			@RequestParam("delete") String delete,
			Model model) {

		mongolWordMap.load(false);

		if( "1".equals(delete) ) {
			mongolWordCorrectionDao.delete(id);
			if( mongolWordMap.mapCorrection.containsKey(invalidWord) ) {
				mongolWordMap.mapCorrection.remove(invalidWord);
			}
			model.addAttribute("keyword", keyword);

			return "redirect:list";
			// return HTML_PATH + "/list";
		}

		MongolWordCorrection entity = new MongolWordCorrection();
		entity.setId(id);
		User loginUser = userDao.getByName(Utils.getLoginUserName());
		if( loginUser != null  ) {
			entity.setUserId(loginUser.getId());
		}
		entity.setUpdateDate(new Date());
		entity.setInvalidWord(invalidWord);
		entity.setValidWord(validWord);

		mongolWordCorrectionDao.updateWithInsert(entity);
		mongolWordMap.mapCorrection.put(invalidWord, validWord);
		
		String [] words = UtilsMongolianDagabvri.splitWithDagabvri(validWord);
		if( words[0].charAt(0) != UtilsMongolian.NIRVGV &&
			words[0].charAt(0) != UtilsMongolian.MVS &&
			words[0].indexOf(UtilsMongolian.NNBSP) < 0 &&
			words[0].indexOf(' ') < 0 &&
			!mongolWordDao.exists(words[0]) ) {

			MongolWord wordEntity = new MongolWord();
			if( loginUser != null  ) {
				wordEntity.setUserId(loginUser.getId());
			}
			wordEntity.setUpdateDate(new Date());
			wordEntity.setWord(words[0]);
			mongolWordDao.updateWithInsert(wordEntity);
			if( !mongolWordMap.map.containsKey(words[0]) ) {
				mongolWordMap.map.put(words[0],null);
			}
		}

		boolean isValidWord = false;
		Map<String,String> dagabvriMap = UtilsMongolianDagabvri.getDagabvriMap();
		if( validWord != null & validWord.trim().length() >0 ) {
			String [] subWords = validWord.split(" ");
			for( int i=0;i<subWords.length;i++ ) {
				String [] subSubWords = UtilsMongolianDagabvri.splitWithDagabvri(subWords[i]);
				for( int j=0;j<subSubWords.length;j++ ) {
					if( dagabvriMap.containsKey(subSubWords[j]) || mongolWordMap.map.containsKey(subSubWords[j]) ) {
						isValidWord = true;
					} else {
						isValidWord = false;
					}
				}
			}
		}

		model.addAttribute("isValidWord", isValidWord);
		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", mongolWordCorrectionDao.getById(entity.getId()));

		return HTML_PATH + "/detail";
	}

}
