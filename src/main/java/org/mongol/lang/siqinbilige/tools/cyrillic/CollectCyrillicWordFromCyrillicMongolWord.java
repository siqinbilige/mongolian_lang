package org.mongol.lang.siqinbilige.tools.cyrillic;

import java.io.File;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.utils.ConverterCyrillic;
import org.mongol.lang.siqinbilige.utils.DBUtils;

public class CollectCyrillicWordFromCyrillicMongolWord {

	private final static Map<String,String> map = new HashMap<String,String>();

	public static void main(String[] args) throws Exception {

		loadMapFromDB( map );

		List<String> listUpdate = new ArrayList<String>();
		List<String> listInsert = new ArrayList<String>();
		Map<String,String> newMap = new HashMap<String,String>();
		
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			System.out.println( "Start..." );

			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD );
			stmt = conn.createStatement();

			int notExists=0;

			rs = stmt.executeQuery("SELECT word, description FROM cyrillic_big_dictionary;");
			while (rs.next()) {
				String [] words = ConverterCyrillic.getCyrillicWords( rs.getString("word") );
				for (int i = 0; i < words.length; i++) {
					if( map.containsKey(words[i].toLowerCase()) ) {
						if( !newMap.containsKey(words[i].toLowerCase()) ) {
							listUpdate.add("UPDATE cyrillic_mongol SET is_correct = 1 WHERE cyrillic = '" + words[i].toLowerCase() + "';");
							newMap.put( words[i].toLowerCase(), null);
						}
					} else {
						listInsert.add("INSERT INTO cyrillic_mongol ( cyrillic, is_correct ) VALUES ( '" + words[i].toLowerCase() + "',1 ); ");
						System.out.println(words[i].toLowerCase());
						map.put(words[i].toLowerCase(), null);
						notExists++;
					}
				}
				words = ConverterCyrillic.getCyrillicWords( rs.getString("description") );
				for (int i = 0; i < words.length; i++) {
					if( map.containsKey(words[i].toLowerCase()) ) {
						if( !newMap.containsKey(words[i].toLowerCase()) ) {
							listUpdate.add("UPDATE cyrillic_mongol SET is_correct = 1 WHERE cyrillic = '" + words[i].toLowerCase() + "';");
							newMap.put( words[i].toLowerCase(), null);
						}
					} else {
						listInsert.add("INSERT INTO cyrillic_mongol ( cyrillic, is_correct ) VALUES ( '" + words[i].toLowerCase() + "',1 ); ");
						System.out.println(words[i].toLowerCase());
						map.put(words[i].toLowerCase(), null);
						notExists++;
					}
				}
			}
			rs.close();

			rs = stmt.executeQuery("SELECT cyrillic, description FROM cyrillic_dictionary;");
			while (rs.next()) {
				String [] words = ConverterCyrillic.getCyrillicWords( rs.getString("cyrillic") );
				for (int i = 0; i < words.length; i++) {
					if( map.containsKey(words[i].toLowerCase()) ) {
						if( !newMap.containsKey(words[i].toLowerCase()) ) {
							listUpdate.add("UPDATE cyrillic_mongol SET is_correct = 1 WHERE cyrillic = '" + words[i].toLowerCase() + "';");
							newMap.put( words[i].toLowerCase(), null);
						}
					} else {
						listInsert.add("INSERT INTO cyrillic_mongol ( cyrillic, is_correct ) VALUES ( '" + words[i].toLowerCase() + "',1 ); ");
						System.out.println(words[i].toLowerCase());
						map.put(words[i].toLowerCase(), null);
						notExists++;
					}
				}
				words = ConverterCyrillic.getCyrillicWords( rs.getString("description") );
				for (int i = 0; i < words.length; i++) {
					if( map.containsKey(words[i].toLowerCase()) ) {
						if( !newMap.containsKey(words[i].toLowerCase()) ) {
							listUpdate.add("UPDATE cyrillic_mongol SET is_correct = 1 WHERE cyrillic = '" + words[i].toLowerCase() + "';");
							newMap.put( words[i].toLowerCase(), null);
						}
					} else {
						listInsert.add("INSERT INTO cyrillic_mongol ( cyrillic, is_correct ) VALUES ( '" + words[i].toLowerCase() + "',1 ); ");
						System.out.println(words[i].toLowerCase());
						map.put(words[i].toLowerCase(), null);
						notExists++;
					}
				}
			}

			PrintWriter out = new PrintWriter(new File("O:/HeYanLong/UpdateIsCorrectCyrillicMongol.sql"));
			for (String text : listUpdate) {
				out.println( text );
			}
			for (String text : listInsert) {
				out.println( text );
			}
			out.close();

			System.out.println( "Not Exists = " + notExists );

		} finally {
			if (rs != null)
				rs.close();
			if (stmt != null)
				stmt.close();
			if (conn != null)
				conn.close();
		}
	}

	private static void loadMapFromDB( Map <String,String> map  ) throws Exception {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			Class.forName(DBUtils.DB_DRIVER);
			conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
			stmt = conn.createStatement();
			rs = stmt.executeQuery("SELECT cyrillic,mongol FROM cyrillic_mongol");
			while (rs.next()) {
				map.put(rs.getString("cyrillic"), rs.getString("mongol"));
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
