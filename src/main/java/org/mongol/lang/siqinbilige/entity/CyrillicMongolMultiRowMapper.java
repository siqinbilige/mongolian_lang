package org.mongol.lang.siqinbilige.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.springframework.jdbc.core.RowMapper;

public class CyrillicMongolMultiRowMapper implements RowMapper<CyrillicMongolMulti> {

	@Override
	public CyrillicMongolMulti mapRow(ResultSet row, int rowNum) throws SQLException {

		CyrillicMongolMulti entity = new CyrillicMongolMulti();

		entity.setId(row.getLong("id"));
		entity.setUserId(row.getLong("user_id"));
		entity.setUpdateDate(new Date(row.getTimestamp("update_date").getTime()));
		entity.setCyrillic(row.getString("cyrillic"));

		return entity;

	}

}
