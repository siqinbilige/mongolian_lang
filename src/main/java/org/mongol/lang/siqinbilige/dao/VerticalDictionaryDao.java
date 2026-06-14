package org.mongol.lang.siqinbilige.dao;

import java.util.List;

import org.mongol.lang.siqinbilige.entity.VerticalDictionary;

public interface VerticalDictionaryDao {

	List<VerticalDictionary> getAll( int dicType );

	List<VerticalDictionary> found(int dicType, String keyword, int limit);

	VerticalDictionary getById(long id);

	void updateWithInsert(VerticalDictionary entity);

	int delete(long id);
	
    boolean exists(long id);
    
}
