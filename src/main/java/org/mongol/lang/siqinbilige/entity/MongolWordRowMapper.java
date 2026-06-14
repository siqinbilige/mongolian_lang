package org.mongol.lang.siqinbilige.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.jdbc.core.RowMapper;

public class MongolWordRowMapper implements RowMapper<MongolWord> {

	@Override
	public MongolWord mapRow(ResultSet row, int rowNum) throws SQLException {

		MongolWord entity = new MongolWord();

		entity.setId(row.getLong("id"));
		entity.setUserId(row.getLong("user_id") );
		entity.setUpdateDate(new Date(row.getTimestamp("update_date").getTime()));
		entity.setWordType(row.getInt("word_type"));
		entity.setWord(row.getString("word"));
		entity.setPronunciation(row.getString("pronunciation"));
		entity.setRootWord(row.getString("root_word"));
		entity.setSupplement(row.getString("supplement"));
		entity.setIncrease(row.getString("increase"));
		entity.setDecrease(row.getString("decrease"));
		entity.setWordAmbiguous(row.getString("word_ambiguous"));
		entity.setSpelling(UtilsMongolian.convertMongolToSpelling(entity.getWord()));

		// TODO
		entity.setDescription("");

		return entity;
	}

}
