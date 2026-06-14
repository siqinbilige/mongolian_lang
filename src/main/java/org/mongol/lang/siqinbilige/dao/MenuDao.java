package org.mongol.lang.siqinbilige.dao;

import java.util.List;

import org.mongol.lang.siqinbilige.entity.Menu;

public interface MenuDao {

	List<Menu> getAll();

	List<Menu> getActive( String userName );

	List<Menu> found(String keyword, int limit);

	Menu getById(long id);

	Menu getByName(String name );

	void updateWithInsert(Menu entity);

	int delete(long id);
	
    boolean exists(long id);
    
}
