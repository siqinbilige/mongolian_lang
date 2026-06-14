package org.mongol.lang.siqinbilige.dao;

import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.CyrillicMongolAbbreviation;

public interface CyrillicMongolAbbreviationDao {

	List<CyrillicMongolAbbreviation> getAll();

	List<CyrillicMongolAbbreviation> found(String keyword, int limit);

	CyrillicMongolAbbreviation getById(long id);

	void updateWithInsert(CyrillicMongolAbbreviation entity);

	int delete(long id);
	
    boolean exists(long id);

    public Map<String,String> getAllWords();
    
}
