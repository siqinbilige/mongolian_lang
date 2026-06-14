package org.mongol.lang.siqinbilige.dao;

import java.util.List;

import org.mongol.lang.siqinbilige.entity.MongolWordOther;

public interface MongolWordOtherDao {

	List<MongolWordOther> getAll();

	List<MongolWordOther> found(String keyword, int limit);

	MongolWordOther getById(long id);

	void updateWithInsert(MongolWordOther entity);

	int delete(long id);
	
    boolean exists(long id);

    boolean exists(String word);
    
}
