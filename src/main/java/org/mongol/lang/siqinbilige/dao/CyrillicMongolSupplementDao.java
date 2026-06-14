package org.mongol.lang.siqinbilige.dao;

import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.CyrillicMongolSupplement;

public interface CyrillicMongolSupplementDao {

	List<CyrillicMongolSupplement> getAll();

	List<CyrillicMongolSupplement> found(String keyword, int limit);

	CyrillicMongolSupplement getById(long id);

	void updateWithInsert(CyrillicMongolSupplement entity);

	int delete(long id);
	
    boolean exists(long id);

    public Map<String,String> getAllWords();
    
}
