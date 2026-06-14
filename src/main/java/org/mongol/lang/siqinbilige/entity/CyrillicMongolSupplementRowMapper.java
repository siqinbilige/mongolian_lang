package org.mongol.lang.siqinbilige.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.jdbc.core.RowMapper;

public class CyrillicMongolSupplementRowMapper implements RowMapper<CyrillicMongolSupplement> {

	@Override
	public CyrillicMongolSupplement mapRow(ResultSet row, int rowNum) throws SQLException {

		CyrillicMongolSupplement entity = new CyrillicMongolSupplement();

		entity.setId(row.getLong("id"));
		entity.setUserId(row.getLong("user_id"));
		entity.setUpdateDate(new Date(row.getTimestamp("update_date").getTime()));
		entity.setCyrillic(row.getString("cyrillic"));
		entity.setMongol(row.getString("mongol"));
		entity.setMongolSpelling(UtilsMongolian.convertMongolToSpelling(entity.getMongol()));

		return entity;

	}

}
