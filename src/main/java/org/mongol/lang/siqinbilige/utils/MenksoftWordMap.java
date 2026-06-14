package org.mongol.lang.siqinbilige.utils;

import java.util.Map;

import org.mongol.lang.siqinbilige.dao.MenksoftMongolDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MenksoftWordMap {

	@Autowired
	private MenksoftMongolDao menksoftMongolDao;

	public Map<String,String> map = null;

	public void setMenksoftWordDao(MenksoftMongolDao menksoftMongolDao) {
		this.menksoftMongolDao = menksoftMongolDao;
	}

	public void load( boolean reload ) {
		if( map == null || reload )
		map = menksoftMongolDao.getAllWords();
	}

}
