package org.mongol.lang.siqinbilige.sqlite;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import org.mongol.lang.siqinbilige.utils.DBUtils;
import org.mongol.lang.siqinbilige.utils.MongolMap;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.mongol.lang.siqinbilige.utils.UtilsMongolianOldToNew;

public class CreateDelehiCheckDB {

	@SuppressWarnings("rawtypes")
	public static void main(String[] args) throws Exception {

		Map<String,String> mapWord = new HashMap<String,String>();
		loadMongolWord(mapWord);

		MongolMap mapWordCorrection = new MongolMap();
		loadMongolWordCorrection(mapWordCorrection);

		Map<String,String> mapWordCorrection2 = new HashMap<String,String>();
		loadMongolWordCorrection(mapWordCorrection2);

		Connection conn1 = DriverManager.getConnection("jdbc:sqlite:O:/Delehi/CheckSrc2/delehicheck.db");
		Statement stmt1 = conn1.createStatement();

		Connection conn2 = DriverManager.getConnection("jdbc:sqlite:O:/Delehi/CheckSrc2/mongoliancheck.db");
		Statement stmt2 = conn2.createStatement();

		// drop and create table
		// word
		StringBuffer sb = new StringBuffer();
		sb.append( "DROP TABLE IF EXISTS words; " );
		stmt2.execute(sb.toString());

		sb = new StringBuffer();
		sb.append( "CREATE TABLE words (" );
		sb.append( "	word	TEXT(64) NOT NULL," );
		sb.append( "	PRIMARY KEY(word)" );
		sb.append( ");" );
		stmt2.execute(sb.toString());

		// words_correction
		sb = new StringBuffer();
		sb.append( "DROP TABLE IF EXISTS words_correction; " );
		stmt2.execute(sb.toString());

		sb = new StringBuffer();
		sb.append( "CREATE TABLE words_correction (" );
		sb.append( "	word_invalid	TEXT(64) NOT NULL," );
		sb.append( "	word_valid		TEXT(64) NOT NULL," );
		sb.append( "	PRIMARY KEY(word_invalid)" );
		sb.append( ");" );
		stmt2.execute(sb.toString());

		conn2.setAutoCommit(false);

		Map<String,String> map = new HashMap<String,String>();
		String[] tableNames = { "E", "a", "b", "c", "cc", "ff", "h", "hh", "j", "kk", "l", "ll", "m", "n", "p", "qq", "r", "rr", "s", "t", "y", "zz" };
		ResultSet rs1 = null;
        String sql1 = "INSERT INTO words(word) VALUES(?)";
		PreparedStatement ps21 = conn2.prepareStatement(sql1);
        String sql2 = "INSERT INTO words_correction(word_invalid, word_valid) VALUES(?,?)";
		PreparedStatement ps22 = conn2.prepareStatement(sql2);
		for (int i = 0; i < tableNames.length; i++) {
			rs1 = stmt1.executeQuery("SELECT word_char FROM " + tableNames[i] );
			while (rs1.next()) {
				String word = UtilsMongolianOldToNew.convert( rs1.getString("word_char") );
				word = UtilsMongolian.correctMongolianWords(word, null, mapWordCorrection, null );
				if ( word != null && word.trim().length() > 0 && mapWord.containsKey(word) && !map.containsKey(word)) {
					char firstChar = word.charAt(0);
					if( firstChar >= 0x1820 && firstChar <= 0x1842 ) {
	            		ps21.setString(1,word);
	            		ps21.executeUpdate();
		                map.put(word,null);
					}
                }
			}
            conn2.commit();
			rs1.close();
		}
		ps21.close();

//		Iterator<?> it = mapWordCorrection2.entrySet().iterator();
//		while (it.hasNext()) {
//			Map.Entry pairs = (Map.Entry) it.next();
//			String key = pairs.getKey().toString();
//			String value = pairs.getValue().toString();
//			if( map.containsKey(value) ) {
//        		ps22.setString(1,key);
//        		ps22.setString(2,value);
//                ps22.executeUpdate();
//			}
//		}
//		conn2.commit();
//		ps22.close();

		stmt2.close();
		conn2.close();
		stmt1.close();
		conn1.close();
	}

	public static void loadMongolWord( Map<String,String> map ) throws Exception {
		Connection conn = null;
		conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
		Statement stmt = conn.createStatement();
		ResultSet rs = stmt.executeQuery("SELECT word FROM mongol_word ORDER BY word ");
		while (rs.next()) {
			String word = rs.getString("word");
			map.put(word, null);
		}
		stmt.close();
		conn.close();
	}

	public static void loadMongolWordCorrection( MongolMap map ) throws Exception {
		Connection conn = null;
		conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
		Statement stmt = conn.createStatement();
		ResultSet rs = stmt.executeQuery("SELECT invalid_word,valid_word FROM mongol_word_correction ORDER BY invalid_word ");
		while (rs.next()) {
			map.put(rs.getString("invalid_word"), rs.getString("valid_word"));
		}
		stmt.close();
		conn.close();
	}

	public static void loadMongolWordCorrection( Map<String,String> map ) throws Exception {
		Connection conn = null;
		conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
		Statement stmt = conn.createStatement();
		ResultSet rs = stmt.executeQuery("SELECT invalid_word,valid_word FROM mongol_word_correction ORDER BY invalid_word ");
		while (rs.next()) {
			map.put(rs.getString("invalid_word"), rs.getString("valid_word"));
		}
		stmt.close();
		conn.close();
	}

}
