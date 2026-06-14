package org.mongol.lang.siqinbilige.maintenance;

import java.io.File;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.mongol.lang.siqinbilige.utils.DBUtils;
import org.mongol.lang.siqinbilige.utils.MongolMap;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;

public class CorrectMongolianWordInDB {

	private final static String TARGET_FILE_NAME = "O:/download/InsertMongolWords.sql";

	private final static Map<String,String> nMap = new HashMap<String,String>();

	private final static MongolMap mMap = new MongolMap();
	private final static MongolMap mCorrectionMap = new MongolMap();

	public static void main(String[] args) throws Exception {

		boolean isUpdate = true;
		
		loadMMapFromDB( mMap );
		loadMCMapFromDB( mCorrectionMap );

		Connection conn = null;
		Statement stmt = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		StringBuilder sbSQL = new StringBuilder();

		try {
			System.out.println( "Start..." );
			Class.forName(DBUtils.DB_DRIVER);
			conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
			stmt = conn.createStatement();

			int count = 0;

			count = 0;
			System.out.print( "Mongol dictionary start..." );
			pstmt = conn.prepareStatement( "UPDATE mongol_dictionary SET word_ambiguous=?, description=? WHERE id=?;" );
			sbSQL = new StringBuilder("SELECT id, word, description FROM mongol_dictionary ");
			rs = stmt.executeQuery(sbSQL.toString());
			while (rs.next()) {
				int id = rs.getInt("id");
				String word = rs.getString("word");
				String description = UtilsMongolian.correctMongolianWords(rs.getString("description"), mMap, mCorrectionMap, nMap);
				if( isUpdate ) {
					pstmt.setString(1, UtilsMongolian.convertMongolWordToAmbiguous(word));
					pstmt.setString(2, description);
					pstmt.setInt(3, id);
					pstmt.execute();
				}
				count++;
			}
			rs.close();
			System.out.println( "End." + count );

			count = 0;
			System.out.print( "Mongol dictionary phrase start..." );
			pstmt = conn.prepareStatement( "UPDATE mongol_dictionary_phrase SET phrase=?, description=? WHERE id=?;" );
			sbSQL = new StringBuilder("SELECT id, phrase, description FROM mongol_dictionary_phrase ");
			rs = stmt.executeQuery(sbSQL.toString());
			while (rs.next()) {
				int id = rs.getInt("id");
				String phrase = rs.getString("phrase");
				phrase = UtilsMongolian.correctMongolianWords(phrase, mMap, mCorrectionMap, nMap);
				String description = UtilsMongolian.correctMongolianWords(rs.getString("description"), mMap, mCorrectionMap, nMap);
				if( isUpdate ) {
					pstmt.setString(1, phrase);
					pstmt.setString(2, description);
					pstmt.setInt(3, id);
					pstmt.execute();
				}
				count++;
			}
			rs.close();
			System.out.println( "End." + count );

			count = 0;
			System.out.print( "Cyrillic mongol word start..." );
			pstmt = conn.prepareStatement( "UPDATE cyrillic_mongol SET mongol=? WHERE id=?;" );
			sbSQL = new StringBuilder("SELECT id, mongol FROM cyrillic_mongol WHERE mongol IS NOT NULL ");
			rs = stmt.executeQuery(sbSQL.toString());
			while (rs.next()) {
				int id = rs.getInt("id");
				String mongol = UtilsMongolian.correctMongolianWords(rs.getString("mongol"), mMap, mCorrectionMap, nMap);
				if( isUpdate ) {
					pstmt.setString(1, mongol);
					pstmt.setInt(2, id);
					pstmt.execute();
				}
				count++;
			}
			rs.close();
			System.out.println( "End." + count );

			count = 0;
			System.out.print( "cyrillic mongol abbreviation start..." );
			pstmt = conn.prepareStatement( "UPDATE cyrillic_mongol_abbreviation SET mongol=? WHERE id=?;" );
			sbSQL = new StringBuilder("SELECT id, mongol FROM cyrillic_mongol_abbreviation ");
			rs = stmt.executeQuery(sbSQL.toString());
			while (rs.next()) {
				int id = rs.getInt("id");
				String mongol = UtilsMongolian.correctMongolianWords(rs.getString("mongol"), mMap, mCorrectionMap, nMap);
				if( isUpdate ) {
					pstmt.setString(1, mongol);
					pstmt.setInt(2, id);
					pstmt.execute();
				}
				count++;
			}
			rs.close();
			System.out.println( "End." + count );

			System.out.print( "VACUUM start..." );
			stmt.execute( "VACUUM FULL;" );
			System.out.println( "End." );

			System.out.println( "End." );
		} finally {
			if (rs != null)
				rs.close();
			if (stmt != null)
				stmt.close();
			if (pstmt != null)
				pstmt.close();
			if (conn != null)
				conn.close();
		}

		File aFile = new File(TARGET_FILE_NAME);
		PrintWriter output = new PrintWriter(aFile, "UTF-8");
		ArrayList<String> wordList = new ArrayList<String>();
		Iterator<?> it = nMap.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry pairs = (Map.Entry) it.next();
			String key = pairs.getKey().toString();
			wordList.add(key);
		}

		Collections.sort(wordList);
		output.write( "DELETE FROM mongol_word_other;" );
		output.write(System.getProperty("line.separator"));
		for (String word : wordList) {
			if( word.startsWith("\u180A") || word.endsWith("\u180A")
					|| word.startsWith("\u1820")
					|| word.startsWith("\u1821")
					|| word.startsWith("\u1822")
					|| word.startsWith("\u1823")
					|| word.startsWith("\u1824")
					|| word.startsWith("\u1825")
					|| word.startsWith("\u1826")
					|| word.startsWith("\u1827")
					|| word.startsWith("\u1828")
					|| word.startsWith("\u1829")
					|| word.startsWith("\u182A")
					|| word.startsWith("\u1837") ) {
				continue;
			}
			if( word.indexOf(0x182B) >= 0 ||
					word.indexOf(0x1827) >= 0 ||
					word.indexOf(0x1838) >= 0 ||
					word.indexOf(0x1839) >= 0 ||
					word.indexOf(0x183A) >= 0 ||
					word.indexOf(0x183B) >= 0 ||
					word.indexOf(0x183C) >= 0 ||
					word.indexOf(0x183D) >= 0 ||
					word.indexOf(0x183E) >= 0 ||
					word.indexOf(0x183F) >= 0 ||
					word.indexOf(0x1840) >= 0 ||
					word.indexOf(0x1841) >= 0 ||
					word.indexOf(0x1842) >= 0 ) {
				continue;
			}
			output.write( "INSERT INTO mongol_word_other ( word_other, word_auto ) VALUES ( '" + word + "','" + nMap.get(word) + "' );" );
			output.write(System.getProperty("line.separator"));
		}
		output.close();
	}

	private static void loadMMapFromDB( MongolMap map  ) throws Exception {

		System.out.println( "Load mongol words start..." );

		if( map == null ) {
			map = new MongolMap();
		}
		
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			Class.forName(DBUtils.DB_DRIVER);
			conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
			stmt = conn.createStatement();
			rs = stmt.executeQuery("SELECT word FROM mongol_word WHERE word NOT LIKE '%᠊' AND word NOT LIKE '᠊%' ");
			while (rs.next()) {
				map.put(rs.getString("word"), null);
			}
		} finally {
			if (rs != null)
				rs.close();
			if (stmt != null)
				stmt.close();
			if (conn != null)
				conn.close();
		}
	}

	private static void loadMCMapFromDB( MongolMap map  ) throws Exception {

		System.out.println( "Load correction mongol words start..." );

		if( map == null ) {
			map = new MongolMap();
		}

		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			Class.forName(DBUtils.DB_DRIVER);
			conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
			stmt = conn.createStatement();
			rs = stmt.executeQuery("SELECT invalid_word, valid_word FROM mongol_word_correction ");
			while (rs.next()) {
				map.put(rs.getString("invalid_word"), rs.getString("valid_word"));
			}
		} finally {
			if (rs != null)
				rs.close();
			if (stmt != null)
				stmt.close();
			if (conn != null)
				conn.close();
		}
	}

}
