package org.mongol.lang.siqinbilige.dao;

import java.util.List;

import org.mongol.lang.siqinbilige.entity.CyrillicDictionary;

public interface CyrillicDictionaryDao {

	List<CyrillicDictionary> getAll( int dicType );

	List<CyrillicDictionary> found(int dicType, String keyword, int limit);

	CyrillicDictionary getById(long id);

	void updateWithInsert(CyrillicDictionary entity);

	int delete(long id);
	
    boolean exists(long id);
    
}
