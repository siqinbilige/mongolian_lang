package org.mongol.lang.siqinbilige.utils;

import java.util.Map;

import org.mongol.lang.siqinbilige.dao.MongolWordOldNewDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MongolWordOldNewMap {

	@Autowired
	private MongolWordOldNewDao mongolWordOldNewDao;

	public Map<String,String> map = null;

	public void setMongolWordOldNewDao(MongolWordOldNewDao mongolWordOldNewDao) {
		this.mongolWordOldNewDao = mongolWordOldNewDao;
	}

	public void load( boolean isReload) {
		if( map == null || isReload ) {
			map = mongolWordOldNewDao.getAllWords();
		}
	}

}
