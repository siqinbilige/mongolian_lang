package org.mongol.lang.siqinbilige.dao;

import java.util.List;

import org.mongol.lang.siqinbilige.entity.MongolWord;
import org.mongol.lang.siqinbilige.utils.MongolMap;

public interface MongolWordDao {

	List<MongolWord> getAll();

	List<MongolWord> found(String keyword, boolean isAmbiguous, int limit);

	MongolWord getById(long id);

	void updateWithInsert(MongolWord entity);

	int delete(long id);
	
    boolean exists(long id);

    boolean exists(String word);

    public MongolMap getAllWords();
    
}
