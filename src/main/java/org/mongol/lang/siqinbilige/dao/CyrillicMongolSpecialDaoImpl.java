package org.mongol.lang.siqinbilige.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.CyrillicMongolSpecial;
import org.mongol.lang.siqinbilige.entity.CyrillicMongolSpecialRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class CyrillicMongolSpecialDaoImpl implements CyrillicMongolSpecialDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<CyrillicMongolSpecial> rowMapper = new CyrillicMongolSpecialRowMapper();

	@Override
	public List<CyrillicMongolSpecial> getAll() {
		String sql = "SELECT * FROM cyrillic_mongol_special ";
		return this.jdbcTemplate.query(sql, rowMapper);
	}

	@Override
	public List<CyrillicMongolSpecial> found(String keyword, int limit) {
		if( keyword == null ) {
			keyword = "";
		}
		String sql = "SELECT * FROM cyrillic_mongol_special WHERE cyrillic LIKE ? OR mongol LIKE ? ORDER BY cyrillic limit ? ";
		return this.jdbcTemplate.query(sql, rowMapper, keyword + "%", keyword + "%", limit);
	}

	@Override
	public CyrillicMongolSpecial getById(long id) {
		String sql = "SELECT * FROM cyrillic_mongol_special WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public void updateWithInsert(CyrillicMongolSpecial entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE cyrillic_mongol_special SET "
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
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('cyrillic_mongol_special_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO cyrillic_mongol_special ("
					+ " id, "
					+ " user_id, "
					+ " update_date, "
					+ " cyrillic, "
					+ " mongol ) VALUES ( ?, ?, ?, ?, ?  ) ";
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
		String sql = "DELETE FROM cyrillic_mongol_special WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM cyrillic_mongol_special WHERE id = ?";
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
		String sql = "SELECT cyrillic, mongol FROM cyrillic_mongol_special WHERE mongol IS NOT NULL ";
		List<Map<String, Object>> list = this.jdbcTemplate.queryForList(sql);
		if ( list != null && list.size() > 0 ) {
			for (Map<String, Object> map : list) {
				mapReturn.put((String)map.get("cyrillic"), (String)map.get("mongol"));
			}
		}
		return mapReturn;

	}

}
