package org.mongol.lang.siqinbilige.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.CyrillicMongolSupplement;
import org.mongol.lang.siqinbilige.entity.CyrillicMongolSupplementRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class CyrillicMongolSupplementDaoImpl implements CyrillicMongolSupplementDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<CyrillicMongolSupplement> rowMapper = new CyrillicMongolSupplementRowMapper();

	@Override
	public List<CyrillicMongolSupplement> getAll() {
		String sql = "SELECT * FROM cyrillic_mongol_supplement ";
		return this.jdbcTemplate.query(sql, rowMapper);
	}

	@Override
	public List<CyrillicMongolSupplement> found(String keyword, int limit) {
		if( keyword == null ) {
			keyword = "";
		}
		String sql = "SELECT * FROM cyrillic_mongol_supplement WHERE cyrillic LIKE ? OR mongol LIKE ? ORDER BY cyrillic limit ? ";
		return this.jdbcTemplate.query(sql, rowMapper, keyword + "%", keyword + "%", limit);
	}

	@Override
	public CyrillicMongolSupplement getById(long id) {
		String sql = "SELECT * FROM cyrillic_mongol_supplement WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public void updateWithInsert(CyrillicMongolSupplement entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE cyrillic_mongol_supplement SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " cyrillic = ?, "
					+ " mongol = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getCyrillic(),
					entity.getMongol(),
					entity.getId()
					);
		} else {
			if( entity.getId() <= 0 ) {
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('cyrillic_mongol_supplement_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO cyrillic_mongol_supplement ("
					+ " id, "
					+ " user_id, "
					+ " update_date, "
					+ " cyrillic, "
					+ " mongol "
					+ "  ) VALUES ( ?, ?, ?, ?, ?  ) ";
			jdbcTemplate.update(sql,
					entity.getId(),
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getCyrillic(),
					entity.getMongol()
					);
		}
	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM cyrillic_mongol_supplement WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM cyrillic_mongol_supplement WHERE id = ?";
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
		String sql = "SELECT cyrillic, mongol FROM cyrillic_mongol_supplement WHERE mongol IS NOT NULL ";
		List<Map<String, Object>> list = this.jdbcTemplate.queryForList(sql);
		if ( list != null && list.size() > 0 ) {
			for (Map<String, Object> map : list) {
				mapReturn.put((String)map.get("cyrillic"), (String)map.get("mongol"));
			}
		}
		return mapReturn;

	}

}
