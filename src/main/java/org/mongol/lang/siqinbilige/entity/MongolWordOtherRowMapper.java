package org.mongol.lang.siqinbilige.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.jdbc.core.RowMapper;

public class MongolWordOtherRowMapper implements RowMapper<MongolWordOther> {

	@Override
	public MongolWordOther mapRow(ResultSet row, int rowNum) throws SQLException {

		MongolWordOther entity = new MongolWordOther();

		entity.setId(row.getLong("id"));
		entity.setUserId(row.getLong("user_id"));
		entity.setUpdateDate(new Date(row.getTimestamp("update_date").getTime()));
		entity.setWordOther(row.getString("word_other"));
		entity.setWordAuto(row.getString("word_auto"));
		entity.setWordAutoSpelling(UtilsMongolian.convertMongolToSpelling(entity.getWordAuto()));
		entity.setWord(row.getString("word"));
		entity.setWordSpelling(UtilsMongolian.convertMongolToSpelling(entity.getWord()));

		return entity;
	}

}
