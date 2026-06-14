package org.mongol.lang.siqinbilige.dao;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.CyrillicMongolMulti;
import org.mongol.lang.siqinbilige.entity.CyrillicMongolMultiRowMapper;
import org.mongol.lang.siqinbilige.entity.Relation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class CyrillicMongolMultiDaoImpl implements CyrillicMongolMultiDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Autowired
	private CyrillicMongolMultiRelationDao cyrillicMongolMultiRelationDao;

	private RowMapper<CyrillicMongolMulti> rowMapper = new CyrillicMongolMultiRowMapper();

	@Override
	public List<CyrillicMongolMulti> getAll() {
		String sql = "SELECT * FROM cyrillic_mongol_multi ";
		return this.jdbcTemplate.query(sql, rowMapper);
	}

	@Override
	public List<CyrillicMongolMulti> found(String keyword, int limit ) {
		if( keyword == null ) {
			keyword = "";
		}
		String sql = "SELECT * FROM cyrillic_mongol_multi WHERE cyrillic LIKE ? ORDER BY cyrillic limit ? ";
		return this.jdbcTemplate.query(sql, rowMapper, keyword + "%", limit);
	}

	@Override
	public CyrillicMongolMulti getById(long id) {
		String sql = "SELECT * FROM cyrillic_mongol_multi WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public void updateWithInsert(CyrillicMongolMulti entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE cyrillic_mongol_multi SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " cyrillic = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					new java.sql.Timestamp(new Date().getTime()),
					entity.getCyrillic(),
					entity.getId()
					);
		} else if( exists(entity.getCyrillic()) ) {
			String sql = "UPDATE cyrillic_mongol_multi SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " cyrillic = ? "
					+ "WHERE cyrillic = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					new java.sql.Timestamp(new Date().getTime()),
					entity.getCyrillic(),
					entity.getCyrillic()
					);

		} else {
			if( entity.getId() <= 0 ) {
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('cyrillic_mongol_multi_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO cyrillic_mongol_multi ("
					+ " id, "
					+ " user_id, "
					+ " update_date, "
					+ " cyrillic "
					+ "  ) VALUES ( ?, ?, ?, ? ) ";
			jdbcTemplate.update(sql,
					entity.getId(),
					entity.getUserId(),
					new java.sql.Timestamp(new Date().getTime()),
					entity.getCyrillic()
					);
		}
	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM cyrillic_mongol_multi WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM cyrillic_mongol_multi WHERE id = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {id}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

	@Override
	public boolean exists(String cyrillic) {
		String sql = "SELECT count(*) FROM cyrillic_mongol_multi WHERE cyrillic = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {cyrillic}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

	@Override
	public Map<String, Relation> getAllWords() {
		Map<String,Relation> mapReturn = new HashMap<String,Relation>();
		String sql = "SELECT id, cyrillic FROM cyrillic_mongol_multi ";
		List<Map<String, Object>> list = this.jdbcTemplate.queryForList(sql);
		if ( list != null && list.size() > 0 ) {
			for (Map<String, Object> map : list) {
				mapReturn.put((String)map.get("cyrillic"), cyrillicMongolMultiRelationDao.geWordsByParentId((Long)map.get("id")));
			}
		}
		return mapReturn;

	}

}
