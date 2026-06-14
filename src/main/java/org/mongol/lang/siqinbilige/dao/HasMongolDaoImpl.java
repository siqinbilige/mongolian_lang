package org.mongol.lang.siqinbilige.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.HasMongol;
import org.mongol.lang.siqinbilige.entity.HasMongolRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class HasMongolDaoImpl implements HasMongolDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<HasMongol> rowMapper = new HasMongolRowMapper();

	@Override
	public List<HasMongol> getAll() {
		String sql = "SELECT * FROM has_mongol ";
		return this.jdbcTemplate.query(sql, rowMapper);
	}

	@Override
	public List<HasMongol> found(String keyword, int limit) {
		if( keyword == null ) {
			keyword = "";
		}
		String sql = "SELECT * FROM has_mongol WHERE has LIKE ? OR mongol LIKE ? ORDER BY has limit ? ";
		return this.jdbcTemplate.query(sql, rowMapper, keyword + "%", keyword + "%", limit);
	}

	@Override
	public HasMongol getById(long id) {
		String sql = "SELECT * FROM has_mongol WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public void updateWithInsert(HasMongol entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE has_mongol SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " has = ?, "
					+ " mongol = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getHas(),
					entity.getMongol(),
					entity.getId()
					);
		} else {
			if( entity.getId() <= 0 ) {
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('has_mongol_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO has_mongol ("
					+ " id, "
					+ " user_id, "
					+ " update_date, "
					+ " has, "
					+ " mongol "
					+ "  ) VALUES ( ?, ?, ?, ?, ?  ) ";
			jdbcTemplate.update(sql,
					entity.getId(),
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getHas(),
					entity.getMongol()
					);
		}
	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM has_mongol WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM has_mongol WHERE id = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {id}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

	@Override
	public Map<String, String> getAllWords() {
		Map<String,String> mapReturn = new HashMap<String,String>();
		String sql = "SELECT has, mongol FROM has_mongol WHERE mongol IS NOT NULL ";
		List<Map<String, Object>> list = this.jdbcTemplate.queryForList(sql);
		if ( list != null && list.size() > 0 ) {
			for (Map<String, Object> map : list) {
				mapReturn.put((String)map.get("has"), (String)map.get("mongol"));
			}
		}
		return mapReturn;

	}

}
