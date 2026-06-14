package org.mongol.lang.siqinbilige.dao;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.CyrillicMongolMultiRelation;
import org.mongol.lang.siqinbilige.entity.CyrillicMongolMultiRelationRowMapper;
import org.mongol.lang.siqinbilige.entity.Relation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class CyrillicMongolMultiRelationDaoImpl implements CyrillicMongolMultiRelationDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<CyrillicMongolMultiRelation> rowMapper = new CyrillicMongolMultiRelationRowMapper();

	@Override
	public List<CyrillicMongolMultiRelation> getAll() {
		String sql = "SELECT * FROM cyrillic_mongol_multi_relation ";
		return this.jdbcTemplate.query(sql, rowMapper);
	}

	@Override
	public List<CyrillicMongolMultiRelation> found(long parentId, String keyword, int limit ) {
		if( keyword == null ) {
			keyword = "";
		}
		String sql = "SELECT * FROM cyrillic_mongol_multi_relation WHERE parent_id = ? AND ( cyrillic_prev LIKE ? OR cyrillic_next LIKE ? OR mongol LIKE ? ) limit ? ";
		return this.jdbcTemplate.query(sql, rowMapper, parentId, keyword + "%", keyword + "%", keyword + "%", limit);
	}

	@Override
	public CyrillicMongolMultiRelation getById(long id) {
		String sql = "SELECT * FROM cyrillic_mongol_multi_relation WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public void updateWithInsert(CyrillicMongolMultiRelation entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE cyrillic_mongol_multi_relation SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " cyrillic_prev = ?, "
					+ " cyrillic_next = ?, "
					+ " mongol = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					new java.sql.Timestamp(new Date().getTime()),
					entity.getCyrillicPrev(),
					entity.getCyrillicNext(),
					entity.getMongol(),
					entity.getId()
					);
		} else {
			if( entity.getId() <= 0 ) {
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('cyrillic_mongol_multi_relation_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO cyrillic_mongol_multi_relation ("
					+ " id, "
					+ " user_id, "
					+ " update_date, "
					+ " parent_id, "
					+ " cyrillic_prev, "
					+ " cyrillic_next, "
					+ " mongol "
					+ "  ) VALUES ( ?, ?, ?, ?, ?, ?, ? ) ";
			jdbcTemplate.update(sql,
					entity.getId(),
					entity.getUserId(),
					new java.sql.Timestamp(new Date().getTime()),
					entity.getParentId(),
					entity.getCyrillicPrev(),
					entity.getCyrillicNext(),
					entity.getMongol()
					);
		}
	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM cyrillic_mongol_multi_relation WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM cyrillic_mongol_multi_relation WHERE id = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {id}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

	@Override
	public Relation geWordsByParentId(long parentId) {
		Relation relation = new Relation();
		String sql = "SELECT cyrillic_prev, cyrillic_next, mongol FROM cyrillic_mongol_multi_relation WHERE parent_id = ? AND mongol IS NOT NULL AND ( cyrillic_prev IS NOT NULL OR cyrillic_next IS NOT NULL ) ";
		List<Map<String, Object>> list = this.jdbcTemplate.queryForList(sql,parentId);
		if ( list != null && list.size() > 0 ) {
			for (Map<String, Object> map : list) {

				String cyrillicPrev = (String)map.get("cyrillic_prev");
				if( cyrillicPrev == null ) {
					cyrillicPrev = "";
				}
				cyrillicPrev = cyrillicPrev.trim();

				String cyrillicNext = (String)map.get("cyrillic_next");
				if( cyrillicNext == null ) {
					cyrillicNext = "";
				}
				cyrillicNext = cyrillicNext.trim();

				String mongol = (String)map.get("mongol");
				if( mongol == null ) {
					mongol = "";
				}
				mongol = mongol.trim();

				if( mongol.length() > 0 && ( cyrillicPrev.length() > 0 || cyrillicNext.length() > 0 ) ) {
					if( cyrillicPrev.length() > 0 ) {
						relation.prevMap.put(cyrillicPrev, mongol);
					}
					if( cyrillicNext.length() > 0 ) {
						relation.nextMap.put(cyrillicNext, mongol);
					}
				}
			}
		}

		return relation;

	}

}
