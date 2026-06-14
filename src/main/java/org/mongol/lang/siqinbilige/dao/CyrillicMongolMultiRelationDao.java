package org.mongol.lang.siqinbilige.dao;

import java.util.List;

import org.mongol.lang.siqinbilige.entity.CyrillicMongolMultiRelation;
import org.mongol.lang.siqinbilige.entity.Relation;

public interface CyrillicMongolMultiRelationDao {

	List<CyrillicMongolMultiRelation> getAll();

	List<CyrillicMongolMultiRelation> found(long parentId, String keyword, int limit );

	CyrillicMongolMultiRelation getById(long id);

	void updateWithInsert(CyrillicMongolMultiRelation entity);

	int delete(long id);
	
    boolean exists(long id);

    public Relation geWordsByParentId(long parentId);
    
}
