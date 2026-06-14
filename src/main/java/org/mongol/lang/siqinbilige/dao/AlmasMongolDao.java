package org.mongol.lang.siqinbilige.dao;

import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.AlmasMongol;

public interface AlmasMongolDao {

	List<AlmasMongol> getAll();

	List<AlmasMongol> found(String keyword, int limit );

	long count(String keyword );

	AlmasMongol getById(long id);

	void updateWithInsert(AlmasMongol entity);

	int delete(long id);
	
    boolean exists(long id);

    public Map<String,String> getAllWords();
    
    public Map<String,String> getAllWords2();
    
    public Map<String,String> getAllConfidence();
    
}
