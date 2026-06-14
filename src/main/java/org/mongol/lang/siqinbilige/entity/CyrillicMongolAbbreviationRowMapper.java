package org.mongol.lang.siqinbilige.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.jdbc.core.RowMapper;

public class CyrillicMongolAbbreviationRowMapper implements RowMapper<CyrillicMongolAbbreviation> {

	@Override
	public CyrillicMongolAbbreviation mapRow(ResultSet row, int rowNum) throws SQLException {

		CyrillicMongolAbbreviation entity = new CyrillicMongolAbbreviation();

		entity.setId(row.getLong("id"));
		entity.setUserId(row.getLong("user_id"));
		entity.setUpdateDate(new Date(row.getTimestamp("update_date").getTime()));
		entity.setCyrillicShort(row.getString("cyrillic_short"));
		entity.setCyrillic(row.getString("cyrillic"));
		entity.setMongol(row.getString("mongol"));
		entity.setMongolSpelling(UtilsMongolian.convertMongolToSpelling(entity.getMongol()));

		return entity;

	}

}
