package org.mongol.lang.siqinbilige.dao;

import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.HasMongol;

public interface HasMongolDao {

	List<HasMongol> getAll();

	List<HasMongol> found(String keyword, int limit);

	HasMongol getById(long id);

	void updateWithInsert(HasMongol entity);

	int delete(long id);
	
    boolean exists(long id);

    public Map<String,String> getAllWords();
    
}
