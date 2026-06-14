package org.mongol.lang.siqinbilige.tools;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import org.mongol.lang.siqinbilige.utils.DBUtils;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;

public class MongolWordUpdateAmbiguous {

	public static void main(String[] args) throws Exception {

		Class.forName(DBUtils.DB_DRIVER);
		Connection conn = DriverManager.getConnection(DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
		conn.setAutoCommit(false);
		PreparedStatement pstmtUPDATE = conn.prepareStatement("UPDATE mongol_word SET word_ambiguous=? WHERE id=? ", Statement.NO_GENERATED_KEYS);

		int count = 0;
		Statement stmt = conn.createStatement();
		ResultSet rs = stmt.executeQuery("SELECT id, word FROM mongol_word ORDER BY word ");
		while (rs.next()) {
			int id = rs.getInt("id");
			String word = rs.getString("word").trim();
			if (word.length() <= 0) {
				continue;
			}
			pstmtUPDATE.setString(1, UtilsMongolian.getLatin(word,false));
			pstmtUPDATE.setInt(2, id);
			pstmtUPDATE.executeUpdate();
			count++;
			if (count > 1000) {
				conn.commit();
				count = 0;
			}
		}
		conn.commit();
		rs.close();
		stmt.close();
		pstmtUPDATE.close();

		conn.close();
	}

}
