package org.mongol.lang.siqinbilige.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.springframework.jdbc.core.RowMapper;

public class MongolDictionaryPhraseRowMapper implements RowMapper<MongolDictionaryPhrase> {

	@Override
	public MongolDictionaryPhrase mapRow(ResultSet row, int rowNum) throws SQLException {

		MongolDictionaryPhrase entity = new MongolDictionaryPhrase();

		entity.setId(row.getLong("id"));
		entity.setUserId(row.getLong("user_id") );
		entity.setUpdateDate(new Date(row.getTimestamp("update_date").getTime()));
		entity.setWordId(row.getLong("word_id") );
		entity.setPhrase(row.getString("phrase"));
		entity.setDescription(row.getString("description"));

		return entity;
	}

}
