package org.mongol.lang.siqinbilige.utils;

import java.util.Map;

import org.mongol.lang.siqinbilige.dao.HasMongolDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class HasWordMap {

	@Autowired
	private HasMongolDao hasWordDao;

	public Map<String,String> map = null;

	public void setHasMongolDao(HasMongolDao hasWordDao) {
		this.hasWordDao = hasWordDao;
	}

	public void load( boolean reload ) {
		if( map == null || reload ) {
			map = hasWordDao.getAllWords();
		}
	}

}
