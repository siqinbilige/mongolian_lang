package org.mongol.lang.siqinbilige.dao;

import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.CyrillicMongolSpecial;

public interface CyrillicMongolSpecialDao {

	List<CyrillicMongolSpecial> getAll();

	List<CyrillicMongolSpecial> found(String keyword, int limit);

	CyrillicMongolSpecial getById(long id);

	void updateWithInsert(CyrillicMongolSpecial entity);

	int delete(long id);
	
    boolean exists(long id);

    public Map<String,String> getAllWords();
    
}
