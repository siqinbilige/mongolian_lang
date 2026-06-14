package org.mongol.lang.siqinbilige.utils;

import java.util.Map;

import org.mongol.lang.siqinbilige.dao.CyrillicMongolAbbreviationDao;
import org.mongol.lang.siqinbilige.dao.CyrillicMongolDao;
import org.mongol.lang.siqinbilige.dao.CyrillicMongolMultiDao;
import org.mongol.lang.siqinbilige.dao.CyrillicMongolSpecialDao;
import org.mongol.lang.siqinbilige.dao.CyrillicMongolSupplementDao;
import org.mongol.lang.siqinbilige.entity.Relation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CyrillicMongolMap {

	@Autowired
	private CyrillicMongolDao cyrillicMongolDao;

	@Autowired
	private CyrillicMongolAbbreviationDao cyrillicMongolAbbreviationDao;

	@Autowired
	private CyrillicMongolSupplementDao cyrillicMongolSupplementDao;

	@Autowired
	private CyrillicMongolSpecialDao cyrillicMongolSpecialDao;

	@Autowired
	private CyrillicMongolMultiDao cyrillicMongolMultiDao;

	public CyrillicMap map = null;
	public Map<String,String> mapOther = null;
	public Map<String,String> mapAbbreviation = null;
	public Map<String,String> mapSupplement = null;
	public Map<String,String> mapSpecial = null;
	public Map<String,Relation> mapRelation = null;

	public void setCyrillicMongolDao(CyrillicMongolDao cyrillicMongolDao) {
		this.cyrillicMongolDao = cyrillicMongolDao;
	}

	public void setCyrillicMongolAbbreviationDao(CyrillicMongolAbbreviationDao cyrillicMongolAbbreviationDao) {
		this.cyrillicMongolAbbreviationDao = cyrillicMongolAbbreviationDao;
	}

	public void setCyrillicMongolSupplementDao(CyrillicMongolSupplementDao cyrillicMongolSupplementDao) {
		this.cyrillicMongolSupplementDao = cyrillicMongolSupplementDao;
	}

	public void setCyrillicMongolSpecialDao(CyrillicMongolSpecialDao cyrillicMongolSpecialDao) {
		this.cyrillicMongolSpecialDao = cyrillicMongolSpecialDao;
	}

	public void setCyrillicMongolMultiDao(CyrillicMongolMultiDao cyrillicMongolMultiDao) {
		this.cyrillicMongolMultiDao = cyrillicMongolMultiDao;
	}

	public void load( boolean isReload) {
		if( map == null || isReload ) {
			map				= cyrillicMongolDao.getAllWords();
			mapOther		= cyrillicMongolDao.getAllWordsOther();
			mapAbbreviation	= cyrillicMongolAbbreviationDao.getAllWords();
			mapSupplement	= cyrillicMongolSupplementDao.getAllWords();
			mapSpecial		= cyrillicMongolSpecialDao.getAllWords();
			mapRelation		= cyrillicMongolMultiDao.getAllWords();
		}
	}

}
