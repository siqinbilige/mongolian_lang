package org.mongol.lang.siqinbilige.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.MongolWordOldNew;
import org.mongol.lang.siqinbilige.entity.MongolWordOldNewRowMapper;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class MongolWordOldNewDaoImpl implements MongolWordOldNewDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private RowMapper<MongolWordOldNew> rowMapper = new MongolWordOldNewRowMapper();

	@Override
	public List<MongolWordOldNew> getAll() {
		String sql = "SELECT * FROM mongol_word_old_new";
		return this.jdbcTemplate.query(sql, rowMapper);
	}

	@Override
	public List<MongolWordOldNew> found(String word, int limit) {
		if( word == null ) {
			word = "";
		}
		String sql = "SELECT * FROM mongol_word_old_new WHERE word_old LIKE ? OR  word_new LIKE ? ORDER BY word_old limit ? ";
		return this.jdbcTemplate.query(sql, rowMapper, word + "%", UtilsMongolian.convertMongolWordToAmbiguous(word) + "%", limit);
	}

	@Override
	public MongolWordOldNew getById(long id) {
		String sql = "SELECT * FROM mongol_word_old_new WHERE id= ?";
		return this.jdbcTemplate.queryForObject(sql, rowMapper, id);
	}

	@Override
	public void updateWithInsert(MongolWordOldNew entity) {
		if( exists(entity.getId()) ) {
			String sql = "UPDATE mongol_word_old_new SET "
					+ " user_id = ?, "
					+ " update_date = ?, "
					+ " word_old = ?, "
					+ " word_new = ? "
					+ "WHERE id = ? ";
			jdbcTemplate.update(sql, 
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getWordOld(),
					entity.getWordNew(),
					entity.getId()
					);
		} else {
			if( entity.getId() <= 0 ) {
				entity.setId(jdbcTemplate.queryForObject(" SELECT nextval('mongol_word_old_new_id_seq') ", Long.class ));
			}

			String sql = "INSERT INTO mongol_word_old_new ("
					+ " id,"
					+ " user_id,"
					+ " update_date,"
					+ " word_old,"
					+ " word_new "
					+ "  ) VALUES ("
					+ " ?, ?, ?, ?, ? ) ";
			jdbcTemplate.update(sql, 
					entity.getId(),
					entity.getUserId(),
					entity.getUpdateDate(),
					entity.getWordOld(),
					entity.getWordNew()
					);
		}
	}

	@Override
	public int delete(long id) {
		String sql = "DELETE FROM mongol_word_old_new WHERE id= ?";
		return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean exists(long id) {
		String sql = "SELECT count(*) FROM mongol_word_old_new WHERE id = ?";
		long count = jdbcTemplate.queryForObject(sql, new Object[] {id}, Long.class );
		if(count == 0) {
    		return false;
		} else {
			return true;
		}
	}

	@Override
	public Map<String, String> getAllWords() {
		Map<String,String> mapReturn = new HashMap<String,String>();
		String sql = "SELECT word_old, word_new FROM mongol_word_old_new ";
		List<Map<String, Object>> list = this.jdbcTemplate.queryForList(sql);
		if ( list != null && list.size() > 0 ) {
			for (Map<String, Object> map : list) {
				mapReturn.put((String)map.get("word_old"), (String)map.get("word_new"));
			}
		}
		return mapReturn;
	}

}
