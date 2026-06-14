package org.mongol.lang.siqinbilige.dao;

import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.MongolWordCorrection;
import org.mongol.lang.siqinbilige.entity.MongolWordCorrectionRowMapper;
import org.mongol.lang.siqinbilige.utils.MongolMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class MongolWordCorrectionDaoImpl implements MongolWordCorrectionDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<MongolWordCorrection> rowMapper = new MongolWordCorrectionRowMapper();

	@Override
	public List<MongolWordCorrection> getAll() {
		String sql = "SELECT * FROM mongol_word_correction ";
		return this.jdbcTemplate.query(sql, rowMapper);
	}

	@Override
	public List<MongolWordCorrection> found(String word, int limit) {
		if( word == null ) {
			word = "";
		}
		String sql = "SELECT * FROM mongol_word_correction WHERE invalid_word LIKE ? OR valid_word LIKE ? ORDER BY invalid_word limit ? ";
		return this.jdbcTemplate.query(sql, rowMapper, word + "%", word + "%", limit);
	}

	@Override
	public MongolWordCorrection getById(long id) {
		String sql = "SELECT * FROM mongol_word_correction WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public MongolWordCorrection getByInvalidWord(String InvalidWord) {
		String sql = "SELECT * FROM mongol_word_correction WHERE invalid_word= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, InvalidWord);
	}

	@Override
	public void updateWithInsert(MongolWordCorrection entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE mongol_word_correction SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " invalid_word = ?, "
					+ " valid_word = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getInvalidWord(),
					entity.getValidWord(),
					entity.getId()
					);
		} else {
			if( entity.getId() <= 0 ) {
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('mongol_word_correction_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO mongol_word_correction ("
					+ " id,"
					+ " user_id,"
					+ " update_date,"
					+ " invalid_word,"
					+ " valid_word"
					+ "  ) VALUES ( ?, ?, ?, ?, ? ) ";
			jdbcTemplate.update(sql, 
					entity.getId(),
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getInvalidWord(),
					entity.getValidWord()
					);
		}
	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM mongol_word_correction WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM mongol_word_correction WHERE id = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {id}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

	@Override
	public boolean exists(String wordInvalid) {
		String sql = "SELECT count(*) FROM mongol_word_correction WHERE invalid_word = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {wordInvalid}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

	@Override
	public MongolMap getAllWords() {
		MongolMap mapReturn = new MongolMap();
		String sql = "SELECT invalid_word,valid_word FROM mongol_word_correction ";
		List<Map<String, Object>> list = this.jdbcTemplate.queryForList(sql);
		if ( list != null && list.size() > 0 ) {
			for (Map<String, Object> map : list) {
				mapReturn.put((String)map.get("invalid_word"), (String)map.get("valid_word"));
			}
		}
		return mapReturn;

	}

}
