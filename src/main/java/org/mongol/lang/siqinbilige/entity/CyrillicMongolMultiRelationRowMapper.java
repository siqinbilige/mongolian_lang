package org.mongol.lang.siqinbilige.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.springframework.jdbc.core.RowMapper;

public class CyrillicMongolMultiRelationRowMapper implements RowMapper<CyrillicMongolMultiRelation> {

	@Override
	public CyrillicMongolMultiRelation mapRow(ResultSet row, int rowNum) throws SQLException {

		CyrillicMongolMultiRelation entity = new CyrillicMongolMultiRelation();

		entity.setId(row.getLong("id"));
		entity.setUserId(row.getLong("user_id"));
		entity.setUpdateDate(new Date(row.getTimestamp("update_date").getTime()));
		entity.setParentId(row.getLong("parent_id"));
		entity.setCyrillicPrev(row.getString("cyrillic_prev"));
		entity.setCyrillicNext(row.getString("cyrillic_next"));
		entity.setMongol(row.getString("mongol"));
		entity.setMongolSpelling(UtilsMongolian.convertMongolToSpelling(entity.getMongol()));

		return entity;

	}

}
