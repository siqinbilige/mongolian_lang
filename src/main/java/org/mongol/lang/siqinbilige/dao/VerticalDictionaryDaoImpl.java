package org.mongol.lang.siqinbilige.dao;

import java.util.Date;
import java.util.List;

import org.mongol.lang.siqinbilige.entity.VerticalDictionary;
import org.mongol.lang.siqinbilige.entity.VerticalDictionaryRowMapper;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class VerticalDictionaryDaoImpl implements VerticalDictionaryDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<VerticalDictionary> rowMapper = new VerticalDictionaryRowMapper();

	@Override
	public List<VerticalDictionary> getAll( int dicType ) {
		String sql = "SELECT * FROM vertical_dictionary WHERE dic_type=? ";
		return this.jdbcTemplate.query(sql, rowMapper,dicType);
	}

	@Override
	public List<VerticalDictionary> found( int dicType, String keyword, int limit) {
		if( keyword == null ) {
			keyword = "";
		}
		String sql = "SELECT * FROM vertical_dictionary WHERE dic_type=? AND ( word LIKE ? OR word_ambiguous LIKE ? ) ORDER BY word limit ? ";
		return this.jdbcTemplate.query(sql, rowMapper, dicType, keyword + "%", UtilsMongolian.convertMongolWordToAmbiguous(keyword) + "%", limit);
	}

	@Override
	public VerticalDictionary getById(long id) {
		String sql = "SELECT * FROM vertical_dictionary WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public void updateWithInsert(VerticalDictionary entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE vertical_dictionary SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " dic_type = ?, "
					+ " word = ?, "
					+ " word_ambiguous = ?, "
					+ " pronunciation = ?, "
					+ " description = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					new java.sql.Timestamp(new Date().getTime()),
					entity.getDicType(),
					entity.getWord(),
					UtilsMongolian.convertMongolWordToAmbiguous(entity.getWord()),
					entity.getPronunciation(),
					entity.getDescription(),
					entity.getId()
					);
		} else {
			if( entity.getId() <= 0 ) {
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('vertical_dictionary_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO vertical_dictionary ("
					+ " id, "
					+ " user_id, "
					+ " update_date, "
					+ " dic_type, "
					+ " word, "
					+ " word_ambiguous, "
					+ " pronunciation, "
					+ " description "
					+ "  ) VALUES ( ?, ?, ?, ?, ?, ?, ?, ?  ) ";
			jdbcTemplate.update(sql,
					entity.getId(),
					entity.getUserId(),
					new java.sql.Timestamp(new Date().getTime()),
					entity.getDicType(),
					entity.getWord(),
					UtilsMongolian.convertMongolWordToAmbiguous(entity.getWord()),
					entity.getPronunciation(),
					entity.getDescription()
					);
		}
	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM vertical_dictionary WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM vertical_dictionary WHERE id = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {id}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

}
