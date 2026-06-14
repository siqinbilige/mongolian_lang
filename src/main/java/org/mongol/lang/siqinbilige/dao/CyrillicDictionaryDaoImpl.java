package org.mongol.lang.siqinbilige.dao;

import java.util.Date;
import java.util.List;

import org.mongol.lang.siqinbilige.entity.CyrillicDictionary;
import org.mongol.lang.siqinbilige.entity.CyrillicDictionaryRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class CyrillicDictionaryDaoImpl implements CyrillicDictionaryDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<CyrillicDictionary> rowMapper = new CyrillicDictionaryRowMapper();

	@Override
	public List<CyrillicDictionary> getAll( int dicType ) {
		String sql = "SELECT * FROM cyrillic_dictionary WHERE dic_type=? ";
		return this.jdbcTemplate.query(sql, rowMapper,dicType);
	}

	@Override
	public List<CyrillicDictionary> found( int dicType, String keyword, int limit) {
		if( keyword == null ) {
			keyword = "";
		}
		String sql = "SELECT * FROM cyrillic_dictionary WHERE dic_type=? AND ( cyrillic LIKE ? OR mongol LIKE ? ) ORDER BY cyrillic limit ? ";
		return this.jdbcTemplate.query(sql, rowMapper, dicType, keyword.toLowerCase() + "%", keyword + "%", limit);
	}

	@Override
	public CyrillicDictionary getById(long id) {
		String sql = "SELECT * FROM cyrillic_dictionary WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public void updateWithInsert(CyrillicDictionary entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE cyrillic_dictionary SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " dic_type = ?, "
					+ " cyrillic = ?, "
					+ " mongol = ?, "
					+ " description = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					new java.sql.Timestamp(new Date().getTime()),
					entity.getDicType(),
					entity.getCyrillic(),
					entity.getMongol(),
					entity.getDescription(),
					entity.getId()
					);
		} else {
			if( entity.getId() <= 0 ) {
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('cyrillic_dictionary_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO cyrillic_dictionary ("
					+ " id, "
					+ " user_id, "
					+ " update_date, "
					+ " dic_type, "
					+ " cyrillic, "
					+ " mongol, "
					+ " description "
					+ "  ) VALUES ( ?, ?, ?, ?, ?, ?, ?  ) ";
			jdbcTemplate.update(sql,
					entity.getId(),
					entity.getUserId(),
					new java.sql.Timestamp(new Date().getTime()),
					entity.getDicType(),
					entity.getCyrillic(),
					entity.getMongol(),
					entity.getDescription()
					);
		}
	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM cyrillic_dictionary WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM cyrillic_dictionary WHERE id = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {id}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

}
