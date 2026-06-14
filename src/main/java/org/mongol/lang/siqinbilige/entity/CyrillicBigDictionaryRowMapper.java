package org.mongol.lang.siqinbilige.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.jdbc.core.RowMapper;

public class CyrillicBigDictionaryRowMapper implements RowMapper<CyrillicBigDictionary> {

	@Override
	public CyrillicBigDictionary mapRow(ResultSet row, int rowNum) throws SQLException {

		CyrillicBigDictionary entity = new CyrillicBigDictionary();

		entity.setId(row.getLong("id"));
		entity.setUserId(row.getLong("user_id"));
		entity.setUpdateDate(new Date(row.getTimestamp("update_date").getTime()));
		entity.setParentId(row.getInt("parent_id"));
		entity.setWord(row.getString("word"));
		entity.setDescription(row.getString("description"));
		entity.setMongol(row.getString("mongol"));
		entity.setMongolSpelling(UtilsMongolian.convertMongolToSpelling(entity.getMongol()));

		return entity;

	}

}
