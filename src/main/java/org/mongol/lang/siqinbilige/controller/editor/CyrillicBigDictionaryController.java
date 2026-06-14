package org.mongol.lang.siqinbilige.controller.editor;

import java.util.Date;
import java.util.List;

import org.mongol.lang.siqinbilige.dao.CyrillicBigDictionaryDao;
import org.mongol.lang.siqinbilige.dao.UserDao;
import org.mongol.lang.siqinbilige.entity.CyrillicBigDictionary;
import org.mongol.lang.siqinbilige.entity.User;
import org.mongol.lang.siqinbilige.utils.Constants;
import org.mongol.lang.siqinbilige.utils.ConverterCyrillic;
import org.mongol.lang.siqinbilige.utils.CyrillicMongolMap;
import org.mongol.lang.siqinbilige.utils.MongolWordMap;
import org.mongol.lang.siqinbilige.utils.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/editor/cyrillicbigdictionary")
public class CyrillicBigDictionaryController {

	public static String HTML_PATH = "/editor/cyrillicbigdictionary";

	@Autowired
	private UserDao userDao;

	@Autowired
	private CyrillicBigDictionaryDao cyrillicBigDictionaryDao;

	@Autowired
	private MongolWordMap mongolWordMap;

	@Autowired
	private CyrillicMongolMap cyrillicMongolMap;

	@RequestMapping(value = "/list", method = RequestMethod.GET)
	String listGet(
			@RequestParam(value = "keyword", required=false) String keyword,
			Model model) {

		cyrillicMongolMap.load(false);

		model.addAttribute("keyword", keyword);
		model.addAttribute("list", cyrillicBigDictionaryDao.found(keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	String listPost(
			@RequestParam("keyword") String keyword,
			Model model) {

		cyrillicMongolMap.load(false);

		model.addAttribute("keyword", keyword);
		model.addAttribute("list", cyrillicBigDictionaryDao.found(keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.GET)
	public String detailGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			@RequestParam("id") long id,
			Model model) {

		cyrillicMongolMap.load(false);

		CyrillicBigDictionary entity = new CyrillicBigDictionary();
		if( cyrillicBigDictionaryDao.exists(id) ) {
			entity = cyrillicBigDictionaryDao.getById(id);
		}
		if( entity.getMongol() == null || entity.getMongol().trim().length() <= 0 ) {
			entity.setMongol( ConverterCyrillic.convertToMongol(entity.getWord(), mongolWordMap, cyrillicMongolMap, null) );
		}
		entity.setDescriptionMongol(ConverterCyrillic.convertToMongol(entity.getDescription(), mongolWordMap, cyrillicMongolMap, null));

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", entity);

		List<CyrillicBigDictionary> phraseList = cyrillicBigDictionaryDao.getByParentId(id);
		if( phraseList != null && phraseList.size() > 0 ) {
			for (CyrillicBigDictionary oneEntity : phraseList) {
				oneEntity.setMongol( ConverterCyrillic.convertToMongol(oneEntity.getWord(), mongolWordMap, cyrillicMongolMap, null) );
				oneEntity.setDescriptionMongol( ConverterCyrillic.convertToMongol(oneEntity.getDescription(), mongolWordMap, cyrillicMongolMap, null) );
			}
		}
		model.addAttribute("phraseList", phraseList);

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.POST)
	public String detailPost(
			@RequestParam("keyword") String keyword,
			@RequestParam("id") long id,
			@RequestParam("parentId") int parentId,
			@RequestParam("word") String word,
			@RequestParam("mongol") String mongol,
			@RequestParam("description") String description,
			Model model) {

		cyrillicMongolMap.load(false);

		CyrillicBigDictionary entity = new CyrillicBigDictionary();
		entity.setId(id);
		User loginUser = userDao.getByName(Utils.getLoginUserName());
		if( loginUser != null  ) {
			entity.setUserId(loginUser.getId());
		}
		entity.setUpdateDate(new Date());
		entity.setParentId(parentId);
		entity.setWord(word);
		entity.setDescription(description);
		if( entity.getMongol() == null || entity.getMongol().trim().length() <= 0 ) {
			entity.setMongol( ConverterCyrillic.convertToMongol(entity.getWord(), mongolWordMap, cyrillicMongolMap, null) );
		}
		
		cyrillicBigDictionaryDao.updateWithInsert(entity);
		entity.setDescriptionMongol(ConverterCyrillic.convertToMongol(entity.getDescription(), mongolWordMap, cyrillicMongolMap, null));

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", entity);

		List<CyrillicBigDictionary> phraseList = cyrillicBigDictionaryDao.getByParentId(id);
		if( phraseList != null && phraseList.size() > 0 ) {
			for (CyrillicBigDictionary oneEntity : phraseList) {
				oneEntity.setMongol( ConverterCyrillic.convertToMongol(oneEntity.getWord(), mongolWordMap, cyrillicMongolMap, null) );
				oneEntity.setDescriptionMongol( ConverterCyrillic.convertToMongol(oneEntity.getDescription(), mongolWordMap, cyrillicMongolMap, null) );
			}
		}
		model.addAttribute("phraseList", phraseList);

		return HTML_PATH + "/detail";
	}

}
