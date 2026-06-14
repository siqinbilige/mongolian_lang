package org.mongol.lang.siqinbilige.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.springframework.jdbc.core.RowMapper;

public class AuthorityRowMapper implements RowMapper<Authority> {

	@Override
	public Authority mapRow(ResultSet row, int rowNum) throws SQLException {

		Authority entity = new Authority();

		entity.setId(row.getLong("id"));
		entity.setUserId(row.getLong("user_id") );
		entity.setUpdateDate(new Date(row.getTimestamp("update_date").getTime()));
		entity.setUsername(row.getString("username"));
		entity.setAuthority(row.getString("authority"));

		return entity;
	}

}
