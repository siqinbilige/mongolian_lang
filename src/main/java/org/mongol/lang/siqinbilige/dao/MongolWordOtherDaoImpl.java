package org.mongol.lang.siqinbilige.dao;

import java.util.List;

import org.mongol.lang.siqinbilige.entity.MongolWordOther;
import org.mongol.lang.siqinbilige.entity.MongolWordOtherRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class MongolWordOtherDaoImpl implements MongolWordOtherDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<MongolWordOther> rowMapper = new MongolWordOtherRowMapper();

	@Override
	public List<MongolWordOther> getAll() {
		String sql = "SELECT * FROM mongol_word_other";
		return this.jdbcTemplate.query(sql, rowMapper);
	}

	@Override
	public List<MongolWordOther> found(String word, int limit) {
		if( word == null ) {
			word = "";
		}
		String sql = "SELECT * FROM mongol_word_other "; 
		sql += "   WHERE word_other LIKE ? OR word_auto LIKE ? OR word LIKE ? "; 
		sql += "   ORDER BY word_auto limit ? "; 
		return this.jdbcTemplate.query(sql, rowMapper, word + "%", word + "%", word + "%", limit);
	}

	@Override
	public MongolWordOther getById(long id) {
		String sql = "SELECT * FROM mongol_word_other WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public void updateWithInsert(MongolWordOther entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE mongol_word_other SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " word_other = ?, "
					+ " word_auto = ?, "
					+ " word = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getWordOther(),
					entity.getWordAuto(),
					entity.getWord(),
					entity.getId()
					);
		} else {
			if( entity.getId() <= 0 ) {
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('mongol_word_other_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO mongol_word_other ("
					+ " id,"
					+ " user_id,"
					+ " update_date,"
					+ " word_other,"
					+ " word_auto,"
					+ " word"
					+ "  ) VALUES ("
					+ " ?, ?, ?, ?, ?, ? ) ";
			jdbcTemplate.update(sql, 
					entity.getId(),
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getWordOther(),
					entity.getWordAuto(),
					entity.getWord()
					);
		}
	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM mongol_word_other WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM mongol_word_other WHERE id = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {id}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

	@Override
	public boolean exists(String word ) {
		String sql = "SELECT count(*) FROM mongol_word_other WHERE word = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {word}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

}
