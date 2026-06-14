package org.mongol.lang.siqinbilige.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.jdbc.core.RowMapper;

public class MongolWordOldNewRowMapper implements RowMapper<MongolWordOldNew> {

	@Override
	public MongolWordOldNew mapRow(ResultSet row, int rowNum) throws SQLException {

		MongolWordOldNew entity = new MongolWordOldNew();

		entity.setId(row.getLong("id"));
		entity.setUserId(row.getLong("user_id") );
		entity.setUpdateDate(new Date(row.getTimestamp("update_date").getTime()));
		entity.setWordOld(row.getString("word_old"));
		entity.setWordOldSpelling(UtilsMongolian.convertMongolToSpelling(entity.getWordOld()));
		entity.setWordNew(row.getString("word_new"));
		entity.setWordNewSpelling(UtilsMongolian.convertMongolToSpelling(entity.getWordNew()));

		return entity;
	}

}
