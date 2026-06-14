package org.mongol.lang.siqinbilige.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.CyrillicMongolAbbreviation;
import org.mongol.lang.siqinbilige.entity.CyrillicMongolAbbreviationRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class CyrillicMongolAbbreviationDaoImpl implements CyrillicMongolAbbreviationDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<CyrillicMongolAbbreviation> rowMapper = new CyrillicMongolAbbreviationRowMapper();

	@Override
	public List<CyrillicMongolAbbreviation> getAll() {
		String sql = "SELECT * FROM cyrillic_mongol_abbreviation ";
		return this.jdbcTemplate.query(sql, rowMapper);
	}

	@Override
	public List<CyrillicMongolAbbreviation> found(String keyword, int limit) {
		if( keyword == null ) {
			keyword = "";
		}
		String sql = "SELECT * FROM cyrillic_mongol_abbreviation WHERE cyrillic_short LIKE ? ORDER BY cyrillic_short limit ? ";
		return this.jdbcTemplate.query(sql, rowMapper, keyword + "%", limit);
	}

	@Override
	public CyrillicMongolAbbreviation getById(long id) {
		String sql = "SELECT * FROM cyrillic_mongol_abbreviation WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public void updateWithInsert(CyrillicMongolAbbreviation entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE cyrillic_mongol_abbreviation SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " cyrillic_short = ?, "
					+ " cyrillic = ?, "
					+ " mongol = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getCyrillicShort(),
					entity.getCyrillic(),
					entity.getMongol(),
					entity.getId()
					);
		} else {
			if( entity.getId() <= 0 ) {
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('cyrillic_mongol_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO cyrillic_mongol_abbreviation ("
					+ " id, "
					+ " user_id, "
					+ " update_date, "
					+ " cyrillic_short, "
					+ " cyrillic, "
					+ " mongol "
					+ "  ) VALUES ( ?, ?, ?, ?, ?, ?  ) ";
			jdbcTemplate.update(sql,
					entity.getId(),
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getCyrillicShort(),
					entity.getCyrillic(),
					entity.getMongol()
					);
		}
	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM cyrillic_mongol_abbreviation WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM cyrillic_mongol_abbreviation WHERE id = ?";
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
		String sql = "SELECT cyrillic_short, mongol FROM cyrillic_mongol_abbreviation WHERE mongol IS NOT NULL ";
		List<Map<String, Object>> list = this.jdbcTemplate.queryForList(sql);
		if ( list != null && list.size() > 0 ) {
			for (Map<String, Object> map : list) {
				mapReturn.put((String)map.get("cyrillic_short"), (String)map.get("mongol"));
			}
		}
		return mapReturn;

	}

}
