package org.mongol.lang.siqinbilige.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.jdbc.core.RowMapper;

public class CyrillicMongolRowMapper implements RowMapper<CyrillicMongol> {

	@Override
	public CyrillicMongol mapRow(ResultSet row, int rowNum) throws SQLException {

		CyrillicMongol entity = new CyrillicMongol();

		entity.setId(row.getLong("id"));
		entity.setUserId(row.getLong("user_id"));
		entity.setUpdateDate(new Date(row.getTimestamp("update_date").getTime()));
		entity.setCyrillic(row.getString("cyrillic"));
		entity.setMongol(row.getString("mongol"));
		entity.setMongolSpelling(UtilsMongolian.convertMongolToSpelling(entity.getMongol()));
		entity.setMongolOther(row.getString("mongol_other"));
		entity.setMongolOtherSpelling(UtilsMongolian.convertMongolToSpelling(entity.getMongolOther()));
		entity.setIsCorrect(row.getInt("is_correct") );

		return entity;

	}

}
