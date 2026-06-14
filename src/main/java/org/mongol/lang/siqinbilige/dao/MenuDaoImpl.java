package org.mongol.lang.siqinbilige.dao;

import java.util.List;

import org.mongol.lang.siqinbilige.entity.Menu;
import org.mongol.lang.siqinbilige.entity.MenuRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class MenuDaoImpl implements MenuDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<Menu> rowMapper = new MenuRowMapper();

	@Override
	public List<Menu> getAll() {
		String sql = "SELECT * FROM menu";
		return this.jdbcTemplate.query(sql, rowMapper);
	}

	@Override
	public List<Menu> getActive( String userName ) {
		String sql = "SELECT * FROM menu WHERE active = 1 AND authority IN ( SELECT authority FROM authorities WHERE username = ? ) ORDER BY menu_order";
		return this.jdbcTemplate.query(sql, rowMapper, userName);
	}

	@Override
	public List<Menu> found(String word, int limit) {
		if( word == null ) {
			word = "";
		}
		String sql = "SELECT * FROM menu WHERE menu_name LIKE ? ORDER BY menu_order limit ? ";
		return this.jdbcTemplate.query(sql, rowMapper, word + "%", limit);
	}

	@Override
	public Menu getById(long id) {
		String sql = "SELECT * FROM menu WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public Menu getByName(String name) {
		String sql = "SELECT * FROM menu WHERE menu_name = ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, name);
	}

	@Override
	public void updateWithInsert(Menu entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE menu SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " menu_name = ?, "
					+ " menu_url = ?, "
					+ " authority = ?, "
					+ " menu_order = ?, "
					+ " active = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getMenuName(),
					entity.getMenuUrl(),
					entity.getAuthority(),
					entity.getMenuOrder(),
					entity.getActive(),
					entity.getId()
					);
		} else {
			if( entity.getId() <= 0 ) {
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('menu_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO menu ("
					+ " id,"
					+ " user_id,"
					+ " update_date,"
					+ " menu_name,"
					+ " menu_url,"
					+ " authority,"
					+ " menu_order,"
					+ " active"
					+ "  ) VALUES ("
					+ " ?, ?, ?, ?, ?, ?, ?, ? ) ";
			jdbcTemplate.update(sql, 
					entity.getId(),
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getMenuName(),
					entity.getMenuUrl(),
					entity.getAuthority(),
					entity.getMenuOrder(),
					entity.getActive()
					);
		}
	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM menu WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM menu WHERE id = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {id}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

}
