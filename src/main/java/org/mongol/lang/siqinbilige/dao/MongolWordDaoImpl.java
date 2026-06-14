package org.mongol.lang.siqinbilige.dao;

import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.MongolWord;
import org.mongol.lang.siqinbilige.entity.MongolWordRowMapper;
import org.mongol.lang.siqinbilige.utils.MongolMap;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class MongolWordDaoImpl implements MongolWordDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<MongolWord> rowMapper = new MongolWordRowMapper();

	@Override
	public List<MongolWord> getAll() {
		String sql = "SELECT * FROM mongol_word";
		return this.jdbcTemplate.query(sql, rowMapper);
	}

	@Override
	public List<MongolWord> found(String word, boolean isAmbiguous, int limit) {
		if( word == null ) {
			word = "";
		}
		if( isAmbiguous ) {
			String sql = "SELECT * FROM mongol_word "; 
			sql += "   WHERE word_ambiguous ~ '^" +  UtilsMongolian.getLatin(word, isAmbiguous) + "' ";
			sql += "   ORDER BY word limit " + limit; 
			return this.jdbcTemplate.query(sql, rowMapper);
		} else {
			String sql = "SELECT * FROM mongol_word "; 
			sql += "   WHERE word_ambiguous LIKE ? "; 
			sql += "   ORDER BY word limit ? "; 
			return this.jdbcTemplate.query(sql, rowMapper, UtilsMongolian.getLatin(word, isAmbiguous) + "%", limit);
		}
	}

	@Override
	public MongolWord getById(long id) {
		String sql = "SELECT * FROM mongol_word WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public void updateWithInsert(MongolWord entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE mongol_word SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " word_type = ?, "
					+ " word = ?, "
					+ " pronunciation = ?, "
					+ " root_word = ?, "
					+ " supplement = ?, "
					+ " increase = ?, "
					+ " decrease = ?, "
					+ " word_ambiguous = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getWordType(),
					entity.getWord(),
					entity.getPronunciation(),
					entity.getRootWord(),
					entity.getSupplement(),
					entity.getIncrease(),
					entity.getDecrease(),
					UtilsMongolian.getLatin(entity.getWord(), false),
					entity.getId()
					);
		} else {
			if( entity.getId() <= 0 ) {
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('mongol_word_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO mongol_word ("
					+ " id,"
					+ " user_id,"
					+ " update_date,"
					+ " word_type,"
					+ " word,"
					+ " pronunciation,"
					+ " root_word,"
					+ " supplement,"
					+ " increase,"
					+ " decrease,"
					+ " word_ambiguous"
					+ "  ) VALUES ("
					+ " ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?  ) ";
			jdbcTemplate.update(sql, 
					entity.getId(),
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getWordType(),
					entity.getWord(),
					entity.getPronunciation(),
					entity.getRootWord(),
					entity.getSupplement(),
					entity.getIncrease(),
					entity.getDecrease(),
					UtilsMongolian.getLatin(entity.getWord(), false)
					);
		}
	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM mongol_word WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM mongol_word WHERE id = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {id}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

	@Override
	public boolean exists(String word ) {
		String sql = "SELECT count(*) FROM mongol_word WHERE word = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {word}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

	@Override
	public MongolMap getAllWords() {
		MongolMap mapReturn = new MongolMap();
		String sql = "SELECT word FROM mongol_word ";
		List<Map<String, Object>> list = this.jdbcTemplate.queryForList(sql);
		if ( list != null && list.size() > 0 ) {
			for (Map<String, Object> map : list) {
				mapReturn.put((String)map.get("word"), null);
			}
		}
		return mapReturn;
	}

}
