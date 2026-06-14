package org.mongol.lang.siqinbilige.dao;

import java.util.List;

import org.mongol.lang.siqinbilige.entity.CyrillicBigDictionary;

public interface CyrillicBigDictionaryDao {

	List<CyrillicBigDictionary> getAll();

	List<CyrillicBigDictionary> getByParentId( long parentId );

	List<CyrillicBigDictionary> found(String keyword, int limit);

	CyrillicBigDictionary getById(long id);

	void updateWithInsert(CyrillicBigDictionary entity);

	int delete(long id);
	
    boolean exists(long id);
    
}
