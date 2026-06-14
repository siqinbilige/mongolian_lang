package org.mongol.lang.siqinbilige.dao;

import java.util.List;

import org.mongol.lang.siqinbilige.entity.MongolDictionary;

public interface MongolDictionaryDao {

	List<MongolDictionary> getAll();

	List<MongolDictionary> found(String keyword, int limit);

	MongolDictionary getById(long id);

	void updateWithInsert(MongolDictionary entity);

	int delete(long id);
	
    boolean exists(long id);

}
