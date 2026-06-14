package org.mongol.lang.siqinbilige.dao;

import java.util.List;

import org.mongol.lang.siqinbilige.entity.User;

public interface UserDao {

	List<User> getAll();

	List<User> found(String keyword, int limit);

	User getById(long id);

	User getByName(String name );

	void updateWithInsert(User entity);

	int delete(long id);
	
    boolean exists(long id);
    
}
