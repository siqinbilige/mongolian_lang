package org.mongol.lang.siqinbilige.sqlite;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import org.mongol.lang.siqinbilige.utils.DBUtils;
import org.mongol.lang.siqinbilige.utils.MongolMap;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;

public class ExportDelehiIMEDB {

	public static void main(String[] args) throws Exception {

		Connection conn = null;

		// conn = DriverManager.getConnection("jdbc:sqlite:O:/DelehiIME2016/Setup/bor.dlh");
		conn = DriverManager.getConnection("jdbc:sqlite:O:/DelehiIME2016/Setup/gong/bor-哈斯朝格图.dlh");
		
		String[] tableNames = { "a","e","i","q","o","n","b","p","h","g", "m","l","s","x","t","d","c","j","y","r","w","f","k","z" };

		String fileName = "O:/DelehiIME2016/delehi.txt";
		OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream(new File( fileName )), StandardCharsets.UTF_8);

		Map<String,String> mapFirstChar = new HashMap<String,String>();
		MongolMap mapWord = new MongolMap();
		loadMongolWord(mapWord);
		
		MongolMap mapWordCorrection = new MongolMap();
		loadMongolWordCorrection(mapWordCorrection);

//		for (Map.Entry<String, String> entry : mapWordCorrection.entrySet()) {
//			if( !mapWord.containsKey(entry.getValue()) ) {
//			    System.out.println( "DELETE FROM mongol_word_correction WHERE invalid_word ='" + entry.getKey() + "';");
//			}
//		}

		Statement stmt = conn.createStatement();
		ResultSet rs = null;
		for (int i = 0; i < tableNames.length; i++) {
			rs = stmt.executeQuery("SELECT char_word FROM " + tableNames[i] + " ORDER BY char_word ");
			while (rs.next()) {
				String word = UtilsMongolian.correctMongolianWords( rs.getString("char_word"), null, mapWord, null );
				if ( word != null && word.trim().length() > 0 ) {
					char charFirst = word.charAt(0);
					if ( charFirst >= 0x1820 && charFirst <= 0x1842) {
						if( !mapWord.containsKey(word) ) {
							if( mapWordCorrection.containsKey(word) ) {
								word = mapWordCorrection.get(word);
							}
							if( !mapWord.containsKey(word) ) {
								mapWord.put(word, null);
	
								// Write to file
								// writer.write("INSERT INTO mongol_word ( word ) VALUES ('" + word + "');");
								writer.write( word );
								writer.write(System.lineSeparator());
								// System.out.println( word );
							}

							// Include shi
//							if( word.indexOf( "\u1831\u1822") >= 0) {
//								System.out.println( word );
//							}

							// Include FVS
							// if( word.indexOf( 0x180B) >= 0 || word.indexOf( 0x180C) >= 0 || word.indexOf( 0x180D) >= 0) {
//							if( word.indexOf( 0x180D) >= 0) {
//								System.out.println( word );
//							}
						}
					} else {
						System.out.println( "" + charFirst );
					}

					//  Unique first char
					String first = String.valueOf(charFirst);
					if( !mapFirstChar.containsKey(first) ) {
						mapFirstChar.put(first, tableNames[i]);
						//System.out.println( tableNames[i] + "\t" + first );
					}
				}
			}
			rs.close();
		}

		stmt.close();
		writer.close();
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
