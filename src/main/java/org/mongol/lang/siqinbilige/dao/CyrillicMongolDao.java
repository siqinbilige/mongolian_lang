package org.mongol.lang.siqinbilige.dao;

import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.CyrillicMongol;
import org.mongol.lang.siqinbilige.utils.CyrillicMap;

public interface CyrillicMongolDao {

	List<CyrillicMongol> getAll();

	List<CyrillicMongol> found(String keyword, int limit, int isCorrect, int notTranslated );

	CyrillicMongol getById(long id);

	void updateWithInsert(CyrillicMongol entity);

	int delete(long id);
	
    boolean exists(long id);
    boolean exists(String cyrillic);

    public CyrillicMap getAllWords();
    public Map<String,String> getAllWordsOther();
    
}
