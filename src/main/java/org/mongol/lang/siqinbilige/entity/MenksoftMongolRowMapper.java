package org.mongol.lang.siqinbilige.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.jdbc.core.RowMapper;

public class MenksoftMongolRowMapper implements RowMapper<MenksoftMongol> {

	@Override
	public MenksoftMongol mapRow(ResultSet row, int rowNum) throws SQLException {

		MenksoftMongol entity = new MenksoftMongol();

		entity.setId(row.getLong("id"));
		entity.setUserId(row.getLong("user_id"));
		entity.setUpdateDate(new Date(row.getTimestamp("update_date").getTime()));
		entity.setMenksoft(row.getString("menksoft"));
		entity.setMongol(row.getString("mongol"));
		entity.setMongolSpelling(UtilsMongolian.convertMongolToSpelling(entity.getMongol()));
		entity.setConfirmed( row.getInt("confirmed" ) );

		return entity;

	}

}
