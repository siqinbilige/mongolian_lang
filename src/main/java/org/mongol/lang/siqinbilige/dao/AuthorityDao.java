package org.mongol.lang.siqinbilige.dao;

import java.util.List;

import org.mongol.lang.siqinbilige.entity.Authority;

public interface AuthorityDao {

	List<Authority> getAll();

	List<Authority> found(String keyword, int limit);

	Authority getById(long id);

	String [] getByName(String name );

	void updateWithInsert(Authority entity);

	int delete(long id);
	
	int deleteByName(String name);
	
    boolean exists(long id);
    
}
