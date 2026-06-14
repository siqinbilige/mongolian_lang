package org.mongol.lang.siqinbilige.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.springframework.jdbc.core.RowMapper;

public class VerticalDictionaryRowMapper implements RowMapper<VerticalDictionary> {

	@Override
	public VerticalDictionary mapRow(ResultSet row, int rowNum) throws SQLException {

		VerticalDictionary entity = new VerticalDictionary();

		entity.setId(row.getLong("id"));
		entity.setUserId(row.getLong("user_id"));
		entity.setUpdateDate(new Date(row.getTimestamp("update_date").getTime()));
		entity.setDicType(row.getInt("dic_type"));
		String word = row.getString("word");
		if(word == null ) {
			word = "";
		}
		entity.setWord(word.replaceAll("\u202F", "\u180E"));
		entity.setPronunciation(row.getString("pronunciation"));
		String description = row.getString("description");
		if(description == null ) {
			description = "";
		}
		entity.setDescription(description.replaceAll("\u202F", "\u180E"));

		return entity;

	}

}
