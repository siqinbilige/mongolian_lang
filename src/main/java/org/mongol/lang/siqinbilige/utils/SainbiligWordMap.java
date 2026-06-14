package org.mongol.lang.siqinbilige.utils;

import java.util.Map;

import org.mongol.lang.siqinbilige.dao.SainbiligMongolDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SainbiligWordMap {

	@Autowired
	private SainbiligMongolDao sainbiligWordDao;

	public Map<String,String> map = null;

	public void setSainbiligMongolDao(SainbiligMongolDao sainbiligWordDao) {
		this.sainbiligWordDao = sainbiligWordDao;
	}

	public void load( boolean reload ) {
		if( map == null || reload ) {
			map = sainbiligWordDao.getAllWords();
		}
	}

}
