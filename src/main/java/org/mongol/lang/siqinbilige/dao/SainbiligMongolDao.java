package org.mongol.lang.siqinbilige.dao;

import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.SainbiligMongol;

public interface SainbiligMongolDao {

	List<SainbiligMongol> getAll();

	List<SainbiligMongol> found(String keyword, int limit);

	long count(String keyword );

	SainbiligMongol getById(long id);

	void updateWithInsert(SainbiligMongol entity);

	int delete(long id);
	
    boolean exists(long id);

    public Map<String,String> getAllWords();
    
}
