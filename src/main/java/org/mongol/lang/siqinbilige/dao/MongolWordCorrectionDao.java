package org.mongol.lang.siqinbilige.dao;

import java.util.List;

import org.mongol.lang.siqinbilige.entity.MongolWordCorrection;
import org.mongol.lang.siqinbilige.utils.MongolMap;

public interface MongolWordCorrectionDao {

	List<MongolWordCorrection> getAll();

	List<MongolWordCorrection> found(String keyword, int limit);

	MongolWordCorrection getById(long id);

	MongolWordCorrection getByInvalidWord(String InvalidWord);

	void updateWithInsert(MongolWordCorrection entity);

	int delete(long id);
	
    boolean exists(long id);

    boolean exists(String wordInvalid);

    public MongolMap getAllWords();
    
}
