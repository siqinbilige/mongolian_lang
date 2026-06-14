package org.mongol.lang.siqinbilige.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.MenksoftMongol;
import org.mongol.lang.siqinbilige.entity.MenksoftMongolRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class MenksoftMongolDaoImpl implements MenksoftMongolDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<MenksoftMongol> rowMapper = new MenksoftMongolRowMapper();

	@Override
	public List<MenksoftMongol> getAll() {
		String sql = "SELECT * FROM menksoft_mongol ";
		return this.jdbcTemplate.query(sql, rowMapper);
	}

	@Override
	public List<MenksoftMongol> found(String keyword, int limit) {
		if( keyword == null ) {
			keyword = "";
		}
		String sql = "SELECT * FROM menksoft_mongol WHERE ( menksoft LIKE ? OR mongol LIKE ? ) ";
		if( keyword.trim().length() <= 0 ) {
			sql += " AND confirmed = 0 ";
		}
		sql += " ORDER BY menksoft limit ? ";
		return this.jdbcTemplate.query(sql, rowMapper, keyword + "%", keyword + "%", limit);
	}

	@Override
	public long count(String keyword ) {
		if( keyword == null ) {
			keyword = "";
		}
		String sql = "SELECT COUNT(*) FROM menksoft_mongol WHERE ( menksoft LIKE ? OR mongol LIKE ? ) ";
		if( keyword.trim().length() <= 0 ) {
			sql += " AND confirmed = 0 ";
		}
		return jdbcTemplate.queryForObject(sql, new Object[] {keyword + "%", keyword + "%"}, Long.class );
	}

	@Override
	public MenksoftMongol getById(long id) {
		String sql = "SELECT * FROM menksoft_mongol WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public void updateWithInsert(MenksoftMongol entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE menksoft_mongol SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " menksoft = ?, "
					+ " mongol = ?, "
					+ " confirmed = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getMenksoft(),
					entity.getMongol(),
					entity.getConfirmed(),
					entity.getId()
					);
		} else {
			if( entity.getId() <= 0 ) {
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('menksoft_mongol_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO menksoft_mongol ("
					+ " id, "
					+ " user_id, "
					+ " update_date, "
					+ " menksoft, "
					+ " mongol, "
					+ " confirmed "
					+ "  ) VALUES ( ?, ?, ?, ?, ?, ?  ) ";
			jdbcTemplate.update(sql,
					entity.getId(),
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getMenksoft(),
					entity.getMongol(),
					entity.getConfirmed()
					);
		}
	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM menksoft_mongol WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM menksoft_mongol WHERE id = ?";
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
		String sql = "SELECT menksoft, mongol FROM menksoft_mongol WHERE mongol IS NOT NULL ";
		List<Map<String, Object>> list = this.jdbcTemplate.queryForList(sql);
		if ( list != null && list.size() > 0 ) {
			for (Map<String, Object> map : list) {
				mapReturn.put((String)map.get("menksoft"), (String)map.get("mongol"));
			}
		}
		return mapReturn;

	}

}
