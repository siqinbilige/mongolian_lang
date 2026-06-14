package org.mongol.lang.siqinbilige.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.jdbc.core.RowMapper;

public class SainbiligMongolRowMapper implements RowMapper<SainbiligMongol> {

	@Override
	public SainbiligMongol mapRow(ResultSet row, int rowNum) throws SQLException {

		SainbiligMongol entity = new SainbiligMongol();

		entity.setId(row.getLong("id"));
		entity.setUserId(row.getLong("user_id"));
		entity.setUpdateDate(new Date(row.getTimestamp("update_date").getTime()));
		entity.setSainbilig(row.getString("sainbilig"));
		entity.setMongol(row.getString("mongol"));
		entity.setMongolSpelling(UtilsMongolian.convertMongolToSpelling(entity.getMongol()));
		entity.setConfirmed( row.getInt("confirmed" ) );

		return entity;

	}

}
