package org.mongol.lang.siqinbilige.dao;

import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.MenksoftMongol;

public interface MenksoftMongolDao {

	List<MenksoftMongol> getAll();

	List<MenksoftMongol> found(String keyword, int limit);

	long count(String keyword );

	MenksoftMongol getById(long id);

	void updateWithInsert(MenksoftMongol entity);

	int delete(long id);
	
    boolean exists(long id);

    public Map<String,String> getAllWords();
    
}
