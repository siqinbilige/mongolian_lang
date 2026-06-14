package org.mongol.lang.siqinbilige.dao;

import java.util.List;

import org.mongol.lang.siqinbilige.entity.MongolDictionary;
import org.mongol.lang.siqinbilige.entity.MongolDictionaryRowMapper;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class MongolDictionaryDaoImpl implements MongolDictionaryDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<MongolDictionary> rowMapper = new MongolDictionaryRowMapper();

	@Override
	public List<MongolDictionary> getAll() {
		String sql = "SELECT * FROM mongol_dictionary";
		return this.jdbcTemplate.query(sql, rowMapper);
	}

	@Override
	public List<MongolDictionary> found(String word, int limit) {
		if( word == null ) {
			word = "";
		}
		String sql = "SELECT * FROM mongol_dictionary WHERE word LIKE ? OR word_other LIKE ? OR word_ambiguous LIKE ? ORDER BY word limit ? ";
		return this.jdbcTemplate.query(sql, rowMapper, word + "%", word + "%", word + "%", limit);
	}

	@Override
	public MongolDictionary getById(long id) {
		String sql = "SELECT * FROM mongol_dictionary WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public void updateWithInsert(MongolDictionary entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE mongol_dictionary SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " word_type = ?, "
					+ " word = ?, "
					+ " word_other = ?, "
					+ " pronunciation = ?, "
					+ " description = ?, "
					+ " word_ambiguous = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getWordType(),
					entity.getWord(),
					entity.getWordOther(),
					entity.getPronunciation(),
					entity.getDescription(),
					UtilsMongolian.convertMongolWordToAmbiguous(entity.getWord()),
					entity.getId()
					);
		} else {
			if( entity.getId() <= 0 ) {
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('mongol_dictionary_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO mongol_dictionary ("
					+ " id,"
					+ " user_id,"
					+ " update_date,"
					+ " word_type,"
					+ " word,"
					+ " word_other,"
					+ " pronunciation,"
					+ " description,"
					+ " word_ambiguous"
					+ "  ) VALUES ("
					+ " ?, ?, ?, ?, ?, ?, ?, ?, ?  ) ";
			jdbcTemplate.update(sql, 
					entity.getId(),
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getWordType(),
					entity.getWord(),
					entity.getWordOther(),
					entity.getPronunciation(),
					entity.getDescription(),
					UtilsMongolian.convertMongolWordToAmbiguous(entity.getWord())
					);
		}
	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM mongol_dictionary WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM mongol_dictionary WHERE id = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {id}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

}
