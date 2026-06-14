package org.mongol.lang.siqinbilige.controller.editor;

import java.util.Date;

import org.mongol.lang.siqinbilige.dao.MongolDictionaryDao;
import org.mongol.lang.siqinbilige.dao.MongolDictionaryPhraseDao;
import org.mongol.lang.siqinbilige.dao.UserDao;
import org.mongol.lang.siqinbilige.entity.MongolDictionary;
import org.mongol.lang.siqinbilige.entity.MongolDictionaryPhrase;
import org.mongol.lang.siqinbilige.entity.User;
import org.mongol.lang.siqinbilige.utils.Constants;
import org.mongol.lang.siqinbilige.utils.Utils;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/editor/mongoldictionary")
public class MongolDictionaryController {

	public static String HTML_PATH = "/editor/mongoldictionary";

	@Autowired
	private UserDao userDao;

	@Autowired
	private MongolDictionaryDao mongolDictionaryDao;

	@Autowired
	private MongolDictionaryPhraseDao mongolDictionaryPhraseDao;

	@RequestMapping(value = "/list", method = RequestMethod.GET)
	String listGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model
			) {

		model.addAttribute("keyword", keyword);
		model.addAttribute("list", mongolDictionaryDao.found(keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	String listPost(
			@RequestParam("keyword") String keyword,
			Model model) {

		model.addAttribute("keyword", keyword);
		model.addAttribute("list", mongolDictionaryDao.found(keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.GET)
	public String detailGet(
			@RequestParam("id") long id,
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model) {

		MongolDictionary entity = new MongolDictionary();
		if( mongolDictionaryDao.exists(id) ) {
			entity = mongolDictionaryDao.getById(id);
		}

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", entity);
		model.addAttribute("wordType", UtilsMongolian.WORD_TYPE_MAP);
		model.addAttribute("phraseList", mongolDictionaryPhraseDao.getByWordId(entity.getId()));

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.POST)
	public String detailPost(
			@RequestParam("id") long id,
			@RequestParam("wordType") int wordType,
			@RequestParam("word") String word,
			@RequestParam("wordOther") String wordOther,
			@RequestParam("pronunciation") String pronunciation,
			@RequestParam("description") String description,
			@RequestParam("keyword") String keyword,
			Model model) {

		MongolDictionary entity = new MongolDictionary();
		entity.setId(id);
		User loginUser = userDao.getByName(Utils.getLoginUserName());
		if( loginUser != null  ) {
			entity.setUserId(loginUser.getId());
		}
		entity.setUpdateDate(new Date());
		entity.setWordType(wordType);
		entity.setWord(word);
		entity.setWordOther(wordOther);
		entity.setPronunciation(pronunciation);
		entity.setDescription(description);
		
		mongolDictionaryDao.updateWithInsert(entity);

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", mongolDictionaryDao.getById(entity.getId()));
		model.addAttribute("wordType", UtilsMongolian.WORD_TYPE_MAP);
		model.addAttribute("phraseList", mongolDictionaryPhraseDao.getByWordId(entity.getId()));

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value = "/phrase", method = RequestMethod.GET)
	public String phraseGet(
			@RequestParam("id") long id,
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model) {

		MongolDictionaryPhrase entity = new MongolDictionaryPhrase();
		if( mongolDictionaryPhraseDao.exists(id) ) {
			entity = mongolDictionaryPhraseDao.getById(id);
		}

		model.addAttribute("keyword", keyword);
		model.addAttribute("phrase", entity);

		return HTML_PATH + "/phrase";
	}

	@RequestMapping(value = "/phrase", method = RequestMethod.POST)
	public String phrasePost(
			@RequestParam("id") long id,
			@RequestParam("wordId") long wordId,
			@RequestParam("phrase") String phrase,
			@RequestParam("description") String description,
			@RequestParam("keyword") String keyword,
			Model model) {

		MongolDictionaryPhrase entity = new MongolDictionaryPhrase();
		entity.setId(id);
		entity.setUserId(1);
		entity.setUpdateDate(new Date());
		entity.setWordId(wordId);
		entity.setPhrase(phrase);
		entity.setDescription(description);
		
		mongolDictionaryPhraseDao.updateWithInsert(entity);

		model.addAttribute("keyword", keyword);
		model.addAttribute("phrase", mongolDictionaryPhraseDao.getById(entity.getId()));

		return HTML_PATH + "/phrase";
	}

}
