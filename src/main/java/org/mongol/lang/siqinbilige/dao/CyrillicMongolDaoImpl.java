package org.mongol.lang.siqinbilige.dao;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.CyrillicMongol;
import org.mongol.lang.siqinbilige.entity.CyrillicMongolRowMapper;
import org.mongol.lang.siqinbilige.utils.CyrillicMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class CyrillicMongolDaoImpl implements CyrillicMongolDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<CyrillicMongol> rowMapper = new CyrillicMongolRowMapper();

	@Override
	public List<CyrillicMongol> getAll() {
		String sql = "SELECT * FROM cyrillic_mongol ";
		return this.jdbcTemplate.query(sql, rowMapper);
	}

	@Override
	public List<CyrillicMongol> found(String keyword, int limit, int isCorrect, int notTranslated ) {
		if( keyword == null ) {
			keyword = "";
		}
		String sql = "SELECT * FROM cyrillic_mongol WHERE ( cyrillic LIKE ? OR mongol LIKE ? OR mongol_other LIKE ? ) ";
		if( isCorrect > 0 ) {
			sql += " AND is_correct = 1 ";
		}
		if( notTranslated > 0 ) {
			sql += " AND ( ( mongol ISNULL OR Length(Trim(mongol)) < 1 ) ) ";
		}
		sql += " ORDER BY cyrillic limit ? ";
		return this.jdbcTemplate.query(sql, rowMapper, keyword + "%", keyword + "%", keyword + "%", limit);
	}

	@Override
	public CyrillicMongol getById(long id) {
		String sql = "SELECT * FROM cyrillic_mongol WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public void updateWithInsert(CyrillicMongol entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE cyrillic_mongol SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " cyrillic = ?, "
					+ " mongol = ?, "
					+ " mongol_other = ?, "
					+ " is_correct = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					new java.sql.Timestamp(new Date().getTime()),
					entity.getCyrillic(),
					entity.getMongol(),
					entity.getMongolOther(),
					entity.getIsCorrect(),
					entity.getId()
					);
		} else if( exists(entity.getCyrillic()) ) {
			String sql = "UPDATE cyrillic_mongol SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " cyrillic = ?, "
					+ " mongol = ?, "
					+ " mongol_other = ?, "
					+ " is_correct = ? "
					+ "WHERE cyrillic = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					new java.sql.Timestamp(new Date().getTime()),
					entity.getCyrillic(),
					entity.getMongol(),
					entity.getMongolOther(),
					entity.getIsCorrect(),
					entity.getCyrillic()
					);

		} else {
			if( entity.getId() <= 0 ) {
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('cyrillic_mongol_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO cyrillic_mongol ("
					+ " id, "
					+ " user_id, "
					+ " update_date, "
					+ " cyrillic, "
					+ " mongol, "
					+ " mongol_other, "
					+ " is_correct "
					+ "  ) VALUES ( ?, ?, ?, ?, ?, ?,? ) ";
			jdbcTemplate.update(sql,
					entity.getId(),
					entity.getUserId(),
					new java.sql.Timestamp(new Date().getTime()),
					entity.getCyrillic(),
					entity.getMongol(),
					entity.getMongolOther(),
					entity.getIsCorrect()
					);
		}
	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM cyrillic_mongol WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM cyrillic_mongol WHERE id = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {id}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

	@Override
	public boolean exists(String cyrillic) {
		String sql = "SELECT count(*) FROM cyrillic_mongol WHERE cyrillic = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {cyrillic}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

	@Override
	public CyrillicMap getAllWords() {
		CyrillicMap mapReturn = new CyrillicMap();
		//String sql = "SELECT cyrillic, mongol FROM cyrillic_mongol WHERE mongol IS NOT NULL AND length(trim(mongol))>0 ";
		String sql = "SELECT cyrillic, mongol FROM cyrillic_mongol WHERE is_correct=1 AND mongol IS NOT NULL AND length(trim(mongol))>0 ";
		List<Map<String, Object>> list = this.jdbcTemplate.queryForList(sql);
		if ( list != null && list.size() > 0 ) {
			for (Map<String, Object> map : list) {
				mapReturn.put((String)map.get("cyrillic"), (String)map.get("mongol"));
			}
		}
		return mapReturn;

	}

	@Override
	public Map<String, String> getAllWordsOther() {
		Map<String,String> mapReturn = new HashMap<String,String>();
		// String sql = "SELECT cyrillic,mongol_other FROM cyrillic_mongol WHERE mongol_other IS NOT NULL AND length(trim(mongol_other))>0 ";
		String sql = "SELECT cyrillic,mongol_other FROM cyrillic_mongol WHERE  is_correct=1 AND mongol_other IS NOT NULL AND length(trim(mongol_other))>0 ";
		List<Map<String, Object>> list = this.jdbcTemplate.queryForList(sql);
		if ( list != null && list.size() > 0 ) {
			for (Map<String, Object> map : list) {
				mapReturn.put((String)map.get("cyrillic"), (String)map.get("mongol_other"));
			}
		}
		return mapReturn;

	}

}
