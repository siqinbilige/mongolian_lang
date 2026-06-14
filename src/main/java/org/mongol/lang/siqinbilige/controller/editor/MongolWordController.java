package org.mongol.lang.siqinbilige.controller.editor;

import java.util.Date;

import org.mongol.lang.siqinbilige.dao.MongolWordDao;
import org.mongol.lang.siqinbilige.dao.UserDao;
import org.mongol.lang.siqinbilige.entity.MongolWord;
import org.mongol.lang.siqinbilige.entity.User;
import org.mongol.lang.siqinbilige.utils.Constants;
import org.mongol.lang.siqinbilige.utils.MongolWordMap;
import org.mongol.lang.siqinbilige.utils.Utils;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/editor/mongolword")
public class MongolWordController {

	public static String HTML_PATH = "/editor/mongolword";

	@Autowired
	private UserDao userDao;

	@Autowired
	private MongolWordDao mongolWordDao;

	@Autowired
	private MongolWordMap mongolWordMap;

	@RequestMapping(value = "/list", method = RequestMethod.GET)
	String listGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			@RequestParam(value = "isAmbiguous", required = false) boolean isAmbiguous,
			Model model
		) {

		mongolWordMap.load(false);
		
		if( ( keyword == null || keyword.trim().length() <= 0 ) && model.getAttribute("keyword") != null ) {
			keyword = model.getAttribute("keyword").toString();
		}

		model.addAttribute("keyword", keyword);
		model.addAttribute("isAmbiguous", isAmbiguous);
		model.addAttribute("list", mongolWordDao.found(keyword, isAmbiguous, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/listPost", method = RequestMethod.POST)
	String listPost(
			@RequestParam("keyword") String keyword,
			@RequestParam(value = "isAmbiguous", required = false) boolean isAmbiguous,
			Model model) {

		mongolWordMap.load(false);

		if( ( keyword == null || keyword.trim().length() <= 0 ) && model.getAttribute("keyword") != null ) {
			keyword = model.getAttribute("keyword").toString();
		}

		model.addAttribute("keyword", keyword);
		model.addAttribute("isAmbiguous", isAmbiguous);
		model.addAttribute("list", mongolWordDao.found(keyword, isAmbiguous, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.GET)
	public String detailGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			@RequestParam("id") long id,
			Model model) {

		mongolWordMap.load(false);

		MongolWord entity = new MongolWord();
		entity.setWordType(2);
		if( mongolWordDao.exists(id) ) {
			entity = mongolWordDao.getById(id);
		}

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", entity);
		model.addAttribute("wordType", UtilsMongolian.WORD_TYPE_MAP);

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.POST)
	public String detailPost(
			@RequestParam("keyword") String keyword,
			@RequestParam("id") long id,
			@RequestParam("wordType") int wordType,
			@RequestParam("word") String word,
			@RequestParam("pronunciation") String pronunciation,
			@RequestParam("rootWord") String rootWord,
			@RequestParam("supplement") String supplement,
			@RequestParam("increase") String increase,
			@RequestParam("decrease") String decrease,
			@RequestParam("delete") String delete,
			Model model) {

		mongolWordMap.load(false);

		if( "1".equals(delete) ) {
			mongolWordDao.delete(id);
			if( mongolWordMap.map.containsKey(word) ) {
				mongolWordMap.map.remove(word);
			}
			model.addAttribute("keyword", keyword);

			return "redirect:list";
			// return HTML_PATH + "/list";
		}

		MongolWord entity = new MongolWord();
		entity.setId(id);
		User loginUser = userDao.getByName(Utils.getLoginUserName());
		if( loginUser != null  ) {
			entity.setUserId(loginUser.getId());
		}
		entity.setUpdateDate(new Date());
		entity.setWordType(wordType);
		entity.setWord(word);
		entity.setPronunciation(pronunciation);
		entity.setRootWord(rootWord);
		entity.setSupplement(supplement);
		entity.setIncrease(increase);
		entity.setDecrease(decrease);

		mongolWordDao.updateWithInsert(entity);
		mongolWordMap.map.put(word, null);

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", mongolWordDao.getById(entity.getId()));
		model.addAttribute("wordType", UtilsMongolian.WORD_TYPE_MAP);

		return HTML_PATH + "/detail";
	}

}
