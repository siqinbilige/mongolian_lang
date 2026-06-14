package org.mongol.lang.siqinbilige.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.jdbc.core.RowMapper;

public class CyrillicDictionaryRowMapper implements RowMapper<CyrillicDictionary> {

	@Override
	public CyrillicDictionary mapRow(ResultSet row, int rowNum) throws SQLException {

		CyrillicDictionary entity = new CyrillicDictionary();

		entity.setId(row.getLong("id"));
		entity.setUserId(row.getLong("user_id"));
		entity.setUpdateDate(new Date(row.getTimestamp("update_date").getTime()));
		entity.setDicType(row.getInt("dic_type"));
		entity.setCyrillic(row.getString("cyrillic"));
		entity.setMongol(row.getString("mongol"));
		entity.setMongolSpelling(UtilsMongolian.convertMongolToSpelling(entity.getMongol()));
		entity.setDescription(row.getString("description"));

		return entity;

	}

}
