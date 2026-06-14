package org.mongol.lang.siqinbilige.dao;

import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.CyrillicMongolMulti;
import org.mongol.lang.siqinbilige.entity.Relation;

public interface CyrillicMongolMultiDao {

	List<CyrillicMongolMulti> getAll();

	List<CyrillicMongolMulti> found(String keyword, int limit );

	CyrillicMongolMulti getById(long id);

	void updateWithInsert(CyrillicMongolMulti entity);

	int delete(long id);
	
    boolean exists(long id);
    boolean exists(String cyrillic);

    public Map<String,Relation> getAllWords();
    
}
