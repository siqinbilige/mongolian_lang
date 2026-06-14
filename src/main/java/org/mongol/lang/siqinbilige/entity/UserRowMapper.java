package org.mongol.lang.siqinbilige.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.springframework.jdbc.core.RowMapper;

public class UserRowMapper implements RowMapper<User> {

	@Override
	public User mapRow(ResultSet row, int rowNum) throws SQLException {

		User entity = new User();

		entity.setId(row.getLong("id"));
		entity.setUserId(row.getLong("user_id") );
		entity.setUpdateDate(new Date(row.getTimestamp("update_date").getTime()));
		entity.setUsername(row.getString("username"));
		// entity.setPassword(row.getString("password"));
		entity.setEnabled(row.getInt("enabled"));

		return entity;
	}

}
