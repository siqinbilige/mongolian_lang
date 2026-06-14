package org.mongol.lang.siqinbilige.tools;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import org.mongol.lang.siqinbilige.utils.DBUtils;
import org.mongol.lang.siqinbilige.utils.MongolMap;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;

public class CorrectCyrillicMongol {

	public static void main(String[] args) throws Exception {

		Connection conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
		conn.setAutoCommit(false);

		MongolMap map = new MongolMap();
		loadMongolWord(map);

		MongolMap mapCorrection = new MongolMap();
		loadMongolWordCorrection(mapCorrection);

		Statement stmt = conn.createStatement();
		ResultSet rs = null;

		int all = 0;
		int count = 0;
		PreparedStatement pstmtUPDATE = conn.prepareStatement("UPDATE cyrillic_mongol SET mongol=? WHERE id=? ", Statement.RETURN_GENERATED_KEYS);
		rs = stmt.executeQuery("SELECT id, mongol FROM cyrillic_mongol WHERE mongol IS NOT NULL ORDER BY cyrillic ");
		while (rs.next()) {
			int id = rs.getInt("id");
			String mongol = rs.getString("mongol").trim();
			if( mongol ==null || mongol.length() <= 0 ) {
				continue;
			}

			if( !map.containsKey(mongol) ) {
				mongol = UtilsMongolian.correctMongolianWords( mongol, map, mapCorrection, null );
				pstmtUPDATE.setString(1, mongol);
				pstmtUPDATE.setInt(2, id);
				pstmtUPDATE.executeUpdate();
			}
			all++;
			count++;
			if( count > 1000 ) {
				conn.commit();
				count=0;
				System.out.println(all);
			}
		}
		conn.commit();
		rs.close();
		pstmtUPDATE.close();
		stmt.close();
		System.out.println(all);
		
		conn.close();
	}

	public static void loadMongolWord( MongolMap map ) throws Exception {
		Connection conn = null;
		conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
		Statement stmt = conn.createStatement();
		ResultSet rs = stmt.executeQuery("SELECT word FROM mongol_word ORDER BY word ");
		while (rs.next()) {
			String word = rs.getString("word");
			map.put(word, null);
		}
	}

	public static void loadMongolWordCorrection( MongolMap map ) throws Exception {
		Connection conn = null;
		conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
		Statement stmt = conn.createStatement();
		ResultSet rs = stmt.executeQuery("SELECT invalid_word,valid_word FROM mongol_word_correction ORDER BY invalid_word ");
		while (rs.next()) {
			map.put(rs.getString("invalid_word"), rs.getString("valid_word"));
		}
	}

}
