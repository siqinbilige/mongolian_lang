package org.mongol.lang.siqinbilige.dao;

import java.util.List;

import org.mongol.lang.siqinbilige.entity.Authority;
import org.mongol.lang.siqinbilige.entity.AuthorityRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class AuthorityDaoImpl implements AuthorityDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<Authority> rowMapper = new AuthorityRowMapper();

	@Override
	public List<Authority> getAll() {
		String sql = "SELECT * FROM authorities";
		return this.jdbcTemplate.query(sql, rowMapper);
	}

	@Override
	public List<Authority> found(String word, int limit) {
		if( word == null ) {
			word = "";
		}
		String sql = "SELECT * FROM authorities WHERE username LIKE ? ORDER BY username limit ? ";
		return this.jdbcTemplate.query(sql, rowMapper, word + "%", limit);
	}

	@Override
	public Authority getById(long id) {
		String sql = "SELECT * FROM authorities WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public String [] getByName(String name) {

		String sql = "SELECT * FROM authorities WHERE username = ?";

		String [] roles = new String[] {};
		List<Authority> list = this.jdbcTemplate.query(sql, rowMapper, name);
		if( list != null && list.size() > 0 ) {
			roles = new String[list.size()];
			for (int i = 0; i < roles.length; i++) {
				roles[i] = list.get(i).getAuthority();
			}
		}

		return roles;
	}

	@Override
	public void updateWithInsert(Authority entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE authorities SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " username = ?, "
					+ " authority = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getUsername(),
					entity.getAuthority(),
					entity.getId()
					);
		} else {
			if( entity.getId() <= 0 ) {
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('authorities_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO authorities ("
					+ " id,"
					+ " user_id,"
					+ " update_date,"
					+ " username,"
					+ " authority"
					+ "  ) VALUES ("
					+ " ?, ?, ?, ?, ? ) ";
			jdbcTemplate.update(sql, 
					entity.getId(),
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getUsername(),
					entity.getAuthority()
					);
		}
	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM authorities WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public int deleteByName(String name ) {
		String sql = "DELETE FROM authorities WHERE username = ? AND authority <> 'ROLE_ADMINISTRATOR' ";
		return jdbcTemplate.update(sql, name);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM authorities WHERE id = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {id}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

}
