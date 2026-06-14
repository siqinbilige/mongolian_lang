package org.mongol.lang.siqinbilige.dao;

import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.MongolWordOldNew;

public interface MongolWordOldNewDao {

	List<MongolWordOldNew> getAll();

	List<MongolWordOldNew> found(String keyword, int limit);

	MongolWordOldNew getById(long id);

	void updateWithInsert(MongolWordOldNew entity);

	int delete(long id);
	
    boolean exists(long id);

    public Map<String,String> getAllWords();

}
