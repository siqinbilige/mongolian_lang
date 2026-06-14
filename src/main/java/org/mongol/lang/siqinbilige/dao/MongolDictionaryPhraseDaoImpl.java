package org.mongol.lang.siqinbilige.dao;

import java.util.List;

import org.mongol.lang.siqinbilige.entity.MongolDictionaryPhrase;
import org.mongol.lang.siqinbilige.entity.MongolDictionaryPhraseRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class MongolDictionaryPhraseDaoImpl implements MongolDictionaryPhraseDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<MongolDictionaryPhrase> rowMapper = new MongolDictionaryPhraseRowMapper();

	@Override
	public List<MongolDictionaryPhrase> getAll() {
		String sql = "SELECT * FROM mongol_dictionary_phrase";
		return this.jdbcTemplate.query(sql, rowMapper);
	}

	@Override
	public List<MongolDictionaryPhrase> getByWordId(long wordId) {
		String sql = "SELECT * FROM mongol_dictionary_phrase WHERE word_id = ? ORDER BY phrase ";
		return this.jdbcTemplate.query(sql, rowMapper, wordId);
	}

	@Override
	public List<MongolDictionaryPhrase> found(String word, int limit) {
		if( word == null ) {
			word = "";
		}
		String sql = "SELECT * FROM mongol_dictionary_phrase WHERE phrase LIKE ? ORDER BY phrase limit ? ";
		return this.jdbcTemplate.query(sql, rowMapper, word + "%", word + "%", limit);
	}

	@Override
	public MongolDictionaryPhrase getById(long id) {
		String sql = "SELECT * FROM mongol_dictionary_phrase WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public void updateWithInsert(MongolDictionaryPhrase entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE mongol_dictionary_phrase SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " word_id = ?, "
					+ " phrase = ?, "
					+ " description = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getWordId(),
					entity.getPhrase(),
					entity.getDescription(),
					entity.getId()
					);
		} else {
			if( entity.getId() <= 0 ) {
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('mongol_dictionary_phrase_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO mongol_dictionary_phrase ("
					+ " id,"
					+ " user_id,"
					+ " update_date,"
					+ " word_id,"
					+ " phrase,"
					+ " description"
					+ "  ) VALUES ("
					+ " ?, ?, ?, ?, ?, ?  ) ";
			jdbcTemplate.update(sql, 
					entity.getId(),
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getWordId(),
					entity.getPhrase(),
					entity.getDescription()
					);
		}

	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM mongol_dictionary_phrase WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM mongol_dictionary_phrase WHERE id = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {id}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

}
