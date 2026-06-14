package org.mongol.lang.siqinbilige.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.jdbc.core.RowMapper;

public class AlmasMongolRowMapper implements RowMapper<AlmasMongol> {

	@Override
	public AlmasMongol mapRow(ResultSet row, int rowNum) throws SQLException {

		AlmasMongol entity = new AlmasMongol();

		entity.setId(row.getLong("id"));
		entity.setUserId(row.getLong("user_id"));
		entity.setUpdateDate(new Date(row.getTimestamp("update_date").getTime()));
		entity.setAlmas(row.getString("almas"));
		entity.setMongol(row.getString("mongol"));
		entity.setMongolSpelling(UtilsMongolian.convertMongolToSpelling(entity.getMongol()));
		entity.setMongol2(row.getString("mongol2"));
		entity.setMongol2Spelling(UtilsMongolian.convertMongolToSpelling(entity.getMongol2()));
		entity.setConfidence(row.getString("confidence"));

		return entity;

	}

}
