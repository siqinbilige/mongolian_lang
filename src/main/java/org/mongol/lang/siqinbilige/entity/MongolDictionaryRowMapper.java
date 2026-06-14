package org.mongol.lang.siqinbilige.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.jdbc.core.RowMapper;

public class MongolDictionaryRowMapper implements RowMapper<MongolDictionary> {

	@Override
	public MongolDictionary mapRow(ResultSet row, int rowNum) throws SQLException {

		MongolDictionary entity = new MongolDictionary();

		entity.setId(row.getLong("id"));
		entity.setUserId(row.getLong("user_id") );
		entity.setUpdateDate(new Date(row.getTimestamp("update_date").getTime()));
		entity.setWordType(row.getInt("word_type"));
		entity.setWord(row.getString("word"));
		entity.setWordOther(row.getString("word_other"));
		entity.setPronunciation(row.getString("pronunciation"));
		entity.setDescription(row.getString("description"));
		entity.setWordAmbiguous(row.getString("word_ambiguous"));
		entity.setWordSpelling(UtilsMongolian.convertMongolToSpelling(entity.getWord()));
		entity.setWordOtherSpelling(UtilsMongolian.convertMongolToSpelling(entity.getWordOther()));

		return entity;
	}

}
