package org.mongol.lang.siqinbilige.dao;

import java.util.List;

import org.mongol.lang.siqinbilige.entity.User;
import org.mongol.lang.siqinbilige.entity.UserRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class UserDaoImpl implements UserDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<User> rowMapper = new UserRowMapper();

	@Override
	public List<User> getAll() {
		String sql = "SELECT * FROM users";
		return this.jdbcTemplate.query(sql, rowMapper);
	}

	@Override
	public List<User> found(String word, int limit) {
		if( word == null ) {
			word = "";
		}
		String sql = "SELECT * FROM users WHERE username LIKE ? ORDER BY username limit ? ";
		return this.jdbcTemplate.query(sql, rowMapper, word + "%", limit);
	}

	@Override
	public User getById(long id) {
		String sql = "SELECT * FROM users WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public User getByName(String name) {
		String sql = "SELECT * FROM users WHERE username = ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, name);
	}

	@Override
	public void updateWithInsert(User entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE users SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " username = ?, "
					+ " password = ?, "
					+ " enabled = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getUsername(),
					entity.getPassword(),
					entity.getEnabled(),
					entity.getId()
					);
		} else {
			if( entity.getId() <= 0 ) {
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('users_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO users ("
					+ " id,"
					+ " user_id,"
					+ " update_date,"
					+ " username,"
					+ " password,"
					+ " enabled"
					+ "  ) VALUES ("
					+ " ?, ?, ?, ?, ?, ? ) ";
			jdbcTemplate.update(sql, 
					entity.getId(),
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getUsername(),
					entity.getPassword(),
					entity.getEnabled()
					);
		}
	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM users WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM users WHERE id = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {id}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

}
