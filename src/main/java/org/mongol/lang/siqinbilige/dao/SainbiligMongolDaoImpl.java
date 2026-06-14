package org.mongol.lang.siqinbilige.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.SainbiligMongol;
import org.mongol.lang.siqinbilige.entity.SainbiligMongolRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class SainbiligMongolDaoImpl implements SainbiligMongolDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<SainbiligMongol> rowMapper = new SainbiligMongolRowMapper();

	@Override
	public List<SainbiligMongol> getAll() {
		String sql = "SELECT * FROM sainbilig_mongol ";
		return this.jdbcTemplate.query(sql, rowMapper);
	}

	@Override
	public List<SainbiligMongol> found(String keyword, int limit) {
		if( keyword == null ) {
			keyword = "";
		}

		String sql = "SELECT * FROM sainbilig_mongol WHERE ( sainbilig LIKE ? OR mongol LIKE ? ) ";
		if( keyword.trim().length() <= 0 ) {
			sql += " AND confirmed = 0 ";
		}
		sql += " ORDER BY sainbilig limit ? ";

		return this.jdbcTemplate.query(sql, rowMapper, keyword + "%", keyword + "%", limit);
	}

	@Override
	public long count(String keyword ) {
		if( keyword == null ) {
			keyword = "";
		}

		String sql = "SELECT COUNT(*) FROM sainbilig_mongol WHERE ( sainbilig LIKE ? OR mongol LIKE ? ) ";
		if( keyword.trim().length() <= 0 ) {
			sql += " AND confirmed = 0 ";
		}

		return jdbcTemplate.queryForObject(sql, new Object[] {keyword + "%", keyword + "%"}, Long.class );
	}

	@Override
	public SainbiligMongol getById(long id) {
		String sql = "SELECT * FROM sainbilig_mongol WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public void updateWithInsert(SainbiligMongol entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE sainbilig_mongol SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " sainbilig = ?, "
					+ " mongol = ?, "
					+ " confirmed = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getSainbilig(),
					entity.getMongol(),
					entity.getConfirmed(),
					entity.getId()
					);
		} else {
			if( entity.getId() <= 0 ) {
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('sainbilig_mongol_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO sainbilig_mongol ("
					+ " id, "
					+ " user_id, "
					+ " update_date, "
					+ " sainbilig, "
					+ " mongol, "
					+ " confirmed "
					+ "  ) VALUES ( ?, ?, ?, ?, ?, ?  ) ";
			jdbcTemplate.update(sql,
					entity.getId(),
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getSainbilig(),
					entity.getMongol(),
					entity.getConfirmed()
					);
		}
	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM sainbilig_mongol WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM sainbilig_mongol WHERE id = ?";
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
		String sql = "SELECT sainbilig, mongol FROM sainbilig_mongol WHERE mongol IS NOT NULL ";
		List<Map<String, Object>> list = this.jdbcTemplate.queryForList(sql);
		if ( list != null && list.size() > 0 ) {
			for (Map<String, Object> map : list) {
				mapReturn.put((String)map.get("sainbilig"), (String)map.get("mongol"));
			}
		}
		return mapReturn;

	}

}
