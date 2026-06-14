package org.mongol.lang.siqinbilige.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.springframework.jdbc.core.RowMapper;

public class MenuRowMapper implements RowMapper<Menu> {

	@Override
	public Menu mapRow(ResultSet row, int rowNum) throws SQLException {

		Menu entity = new Menu();

		entity.setId(row.getLong("id"));
		entity.setUserId(row.getLong("user_id") );
		entity.setUpdateDate(new Date(row.getTimestamp("update_date").getTime()));
		entity.setMenuName(row.getString("menu_name"));
		entity.setMenuUrl(row.getString("menu_url"));
		entity.setAuthority(row.getString("authority"));
		entity.setMenuOrder(row.getInt("menu_order"));
		entity.setActive(row.getInt("active"));

		return entity;
	}

}
