package org.mongol.lang.siqinbilige.dao;

import java.util.Date;
import java.util.List;

import org.mongol.lang.siqinbilige.entity.CyrillicBigDictionary;
import org.mongol.lang.siqinbilige.entity.CyrillicBigDictionaryRowMapper;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class CyrillicBigDictionaryDaoImpl implements CyrillicBigDictionaryDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<CyrillicBigDictionary> rowMapper = new CyrillicBigDictionaryRowMapper();

	@Override
	public List<CyrillicBigDictionary> getAll() {
		String sql = "SELECT * FROM cyrillic_big_dictionary ";
		return this.jdbcTemplate.query(sql, rowMapper);
	}

	@Override
	public List<CyrillicBigDictionary> getByParentId(long parentId) {
		String sql = "SELECT * FROM cyrillic_big_dictionary WHERE parent_id = ? ORDER BY id ";
		return this.jdbcTemplate.query(sql, rowMapper, parentId);
	}

	@Override
	public List<CyrillicBigDictionary> found( String keyword, int limit) {
		if( keyword == null ) {
			keyword = "";
		}
		String sql = "SELECT * FROM cyrillic_big_dictionary WHERE ( word LIKE ? OR mongol LIKE ? OR mongol_ambiguous LIKE ? ) AND parent_id = 0 ORDER BY word limit ? ";
		return this.jdbcTemplate.query(sql, rowMapper, keyword.toLowerCase() + "%", keyword + "%", UtilsMongolian.convertMongolWordToAmbiguous(keyword) + "%", limit);
	}

	@Override
	public CyrillicBigDictionary getById(long id) {
		String sql = "SELECT * FROM cyrillic_big_dictionary WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public void updateWithInsert(CyrillicBigDictionary entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE cyrillic_big_dictionary SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " parent_id = ?, "
					+ " word = ?, "
					+ " description = ?, "
					+ " mongol = ?, "
					+ " mongol_ambiguous = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					new java.sql.Timestamp(new Date().getTime()),
					entity.getParentId(),
					entity.getWord(),
					entity.getDescription(),
					entity.getMongol(),
					UtilsMongolian.convertMongolWordToAmbiguous(entity.getWord()),
					entity.getId()
					);
		} else {
			String sql = "INSERT INTO cyrillic_big_dictionary ("
					+ " id, "
					+ " user_id, "
					+ " update_date, "
					+ " parent_id = ?, "
					+ " word, "
					+ " description, "
					+ " mongol = ?, "
					+ " mongol_ambiguous = ? "
					+ "  ) VALUES ( ?, ?, ?, ?, ?, ?, ?, ?  ) ";
			jdbcTemplate.update(sql,
					entity.getId(),
					entity.getUserId(),
					new java.sql.Timestamp(new Date().getTime()),
					entity.getParentId(),
					entity.getWord(),
					entity.getDescription(),
					entity.getMongol(),
					UtilsMongolian.convertMongolWordToAmbiguous(entity.getWord())
					);
		}
	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM cyrillic_big_dictionary WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM cyrillic_big_dictionary WHERE id = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {id}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

}
