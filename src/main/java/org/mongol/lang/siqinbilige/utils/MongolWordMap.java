package org.mongol.lang.siqinbilige.utils;

import org.mongol.lang.siqinbilige.dao.MongolWordCorrectionDao;
import org.mongol.lang.siqinbilige.dao.MongolWordDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MongolWordMap {

	@Autowired
	private MongolWordDao mongolWordDao;

	@Autowired
	private MongolWordCorrectionDao mongolWordCorrectionDao;

	public MongolMap map = null;
	public MongolMap mapCorrection = null;
	public void setMongolWordDao(MongolWordDao mongolWordDao) {
		this.mongolWordDao = mongolWordDao;
	}

	public void setMongolWordCorrectionDao(MongolWordCorrectionDao mongolWordCorrectionDao) {
		this.mongolWordCorrectionDao = mongolWordCorrectionDao;
	}

	public void load( boolean isReload) {
		if( map == null || isReload ) {
			map = mongolWordDao.getAllWords();
			mapCorrection = mongolWordCorrectionDao.getAllWords();
		}
	}

}
