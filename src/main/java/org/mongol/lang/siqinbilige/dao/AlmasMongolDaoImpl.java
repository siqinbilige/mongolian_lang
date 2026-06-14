package org.mongol.lang.siqinbilige.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.AlmasMongol;
import org.mongol.lang.siqinbilige.entity.AlmasMongolRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class AlmasMongolDaoImpl implements AlmasMongolDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<AlmasMongol> rowMapper = new AlmasMongolRowMapper();

	@Override
	public List<AlmasMongol> getAll() {
		String sql = "SELECT * FROM almas_mongol ";
		return this.jdbcTemplate.query(sql, rowMapper);
	}

	@Override
	public List<AlmasMongol> found(String keyword, int limit ) {
		if( keyword == null ) {
			keyword = "";
		}
		String sql = "SELECT * FROM almas_mongol WHERE ( almas LIKE ? OR mongol LIKE ? OR mongol2 LIKE ? ) ";
		if( keyword.length() <= 0) {
			sql += " AND TO_NUMBER(confidence,'999') < 90 ";
		}
		sql += " ORDER BY almas limit ? ";
		return this.jdbcTemplate.query(sql, rowMapper, keyword + "%", keyword + "%", keyword + "%", limit);
	}

	@Override
	public long count(String keyword ) {
		if( keyword == null ) {
			keyword = "";
		}
		String sql = "SELECT COUNT(*) FROM almas_mongol WHERE ( almas LIKE ? OR mongol LIKE ? OR mongol2 LIKE ? ) ";
		if( keyword.length() <= 0) {
			sql += " AND TO_NUMBER(confidence,'999') < 90 ";
		}
		return jdbcTemplate.queryForObject(sql, new Object[] {keyword + "%", keyword + "%", keyword + "%"}, Long.class );
	}

	@Override
	public AlmasMongol getById(long id) {
		String sql = "SELECT * FROM almas_mongol WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public void updateWithInsert(AlmasMongol entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE almas_mongol SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " almas = ?, "
					+ " mongol = ?, "
					+ " mongol2 = ?, "
					+ " confidence = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getAlmas(),
					entity.getMongol(),
					entity.getMongol2(),
					entity.getConfidence(),
					entity.getId()
					);
		} else {
			if( entity.getId() <= 0 ) {
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('almas_mongol_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO almas_mongol ("
					+ " id, "
					+ " user_id, "
					+ " update_date, "
					+ " almas, "
					+ " mongol, "
					+ " mongol2, "
					+ " confidence "
					+ "  ) VALUES ( ?, ?, ?, ?, ?, ?, ?  ) ";
			jdbcTemplate.update(sql,
					entity.getId(),
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getAlmas(),
					entity.getMongol(),
					entity.getMongol2(),
					entity.getConfidence()
					);
		}
	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM almas_mongol WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM almas_mongol WHERE id = ?";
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
		String sql = "SELECT almas, mongol FROM almas_mongol WHERE mongol IS NOT NULL ";
		List<Map<String, Object>> list = this.jdbcTemplate.queryForList(sql);
		if ( list != null && list.size() > 0 ) {
			for (Map<String, Object> map : list) {
				mapReturn.put((String)map.get("almas"), (String)map.get("mongol"));
			}
		}
		return mapReturn;

	}

	@Override
	public Map<String, String> getAllWords2() {
		Map<String,String> mapReturn = new HashMap<String,String>();
		String sql = "SELECT almas, mongol2 FROM almas_mongol WHERE mongol2 IS NOT NULL ";
		List<Map<String, Object>> list = this.jdbcTemplate.queryForList(sql);
		if ( list != null && list.size() > 0 ) {
			for (Map<String, Object> map : list) {
				mapReturn.put((String)map.get("almas"), (String)map.get("mongol2"));
			}
		}
		return mapReturn;

	}

	@Override
	public Map<String, String> getAllConfidence() {
		Map<String,String> mapReturn = new HashMap<String,String>();
		String sql = "SELECT almas, confidence FROM almas_mongol WHERE mongol IS NOT NULL ";
		List<Map<String, Object>> list = this.jdbcTemplate.queryForList(sql);
		if ( list != null && list.size() > 0 ) {
			for (Map<String, Object> map : list) {
				mapReturn.put((String)map.get("almas"), (String)map.get("confidence"));
			}
		}
		return mapReturn;

	}

}
