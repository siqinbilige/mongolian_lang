package org.mongol.lang.siqinbilige.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.jdbc.core.RowMapper;

public class MongolWordCorrectionRowMapper implements RowMapper<MongolWordCorrection> {

	@Override
	public MongolWordCorrection mapRow(ResultSet row, int rowNum) throws SQLException {

		MongolWordCorrection entity = new MongolWordCorrection();

		entity.setId(row.getLong("id"));
		entity.setUserId(row.getLong("user_id") );
		entity.setUpdateDate(new Date(row.getTimestamp("update_date").getTime()));
		entity.setInvalidWord(row.getString("invalid_word"));
		entity.setInvalidWordSpelling(UtilsMongolian.convertMongolToSpelling(entity.getInvalidWord()));
		entity.setValidWord(row.getString("valid_word"));
		entity.setValidWordSpelling(UtilsMongolian.convertMongolToSpelling(entity.getValidWord()));

		return entity;
	}

}
