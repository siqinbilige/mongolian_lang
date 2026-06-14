package org.mongol.lang.siqinbilige.utils;

import java.util.Map;

import org.mongol.lang.siqinbilige.dao.AlmasMongolDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AlmasWordMap {

	@Autowired
	private AlmasMongolDao almasWordDao;

	public Map<String,String> map = null;
	public Map<String,String> map2 = null;
	public Map<String,String> mapC = null;

	public void setAlmasMongolDao(AlmasMongolDao almasWordDao) {
		this.almasWordDao = almasWordDao;
	}

	public void load( boolean reload ) {
		if( map == null || reload ) {
			map = almasWordDao.getAllWords();
		}
		if( map2 == null || reload ) {
			map2 = almasWordDao.getAllWords2();
		}
		if( mapC == null || reload ) {
			mapC = almasWordDao.getAllConfidence();
		}
	}

}
