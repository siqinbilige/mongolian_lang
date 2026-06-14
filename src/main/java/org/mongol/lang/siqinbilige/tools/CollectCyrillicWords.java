package org.mongol.lang.siqinbilige.tools;

import java.io.File;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import org.mongol.lang.siqinbilige.utils.DBUtils;
import org.mongol.lang.siqinbilige.utils.Utils;

public class CollectCyrillicWords {

	private final static String TARGET_FILE_NAME = "O:/download/InsertCyrillicWords.sql";

	private final static Map<String,String> map = new HashMap<String,String>();
	private final static Map<String,String> nMap = new TreeMap<String,String>();

	public final static int FREQUENCY_LIMIT = 5;

	/**
	 * @param args
	 * @throws Exception
	 */
	public static void main(String[] args) throws Exception {

		loadMapFromDB(map);

		try {
			System.out.println( "Start." );

			PrintWriter output = new PrintWriter(new File(TARGET_FILE_NAME), "UTF-8");

			int count = 0;
			System.out.println("Cyrillic words. ");
			Map<String,String> mapWord = new HashMap<String,String>();
			Utils.loadMap(mapWord, "O:/download/CyrillicWord.txt");
			for (Map.Entry<String, String> entry : mapWord.entrySet()) {
				String word = entry.getKey();
				if( word == null || word.trim().length() <= 0 || word.indexOf(" ") >=0 ) {
					continue;
				}

				if( map.containsKey( word ) ) {
					continue;
				}

				if( nMap.containsKey( word ) ) {
					continue;
				}
				nMap.put(word, null);

				if( Integer.valueOf( entry.getValue() ) < 3 ) {
//					System.out.println(word);
					continue;
				}

				if ( 	word.indexOf( "ааа" ) >= 0 ||
						word.indexOf( "эээ" ) >= 0 ||
						word.indexOf( "ооо" ) >= 0 ||
						word.indexOf( "ууу" ) >= 0 ||
						word.indexOf( "өөө" ) >= 0 ||
						word.indexOf( "үүү" ) >= 0 ||
						word.indexOf( "ббб" ) >= 0 ||
						word.indexOf( "ввв" ) >= 0 ||
						word.indexOf( "гг" ) >= 0 ||
						word.indexOf( "дд" ) >= 0 ||
						word.indexOf( "ии" ) >= 0 ||
						word.indexOf( "йй" ) >= 0 ||
						word.indexOf( "кк" ) >= 0 ||
						word.indexOf( "лл" ) >= 0 ||
						word.indexOf( "мм" ) >= 0 ||
						word.indexOf( "нн" ) >= 0 ||
						word.indexOf( "пп" ) >= 0 ||
						word.indexOf( "рр" ) >= 0 ||
						word.indexOf( "сс" ) >= 0 ||
						word.indexOf( "тт" ) >= 0 ||
						word.indexOf( "фф" ) >= 0 ||
						word.indexOf( "хх" ) >= 0 ||
						word.indexOf( "цц" ) >= 0 ||
						word.indexOf( "чч" ) >= 0 ||
						word.indexOf( "шш" ) >= 0 ||
						word.indexOf( "щщ" ) >= 0 ||
						word.indexOf( "ъъ" ) >= 0 ||
						word.indexOf( "ыы" ) >= 0 ||
						word.indexOf( "ьь" ) >= 0 ||
						word.indexOf( "юю" ) >= 0 ||
						word.indexOf( "яаа" ) >= 0 ||
						word.indexOf( "яя" ) >= 0 ||
						word.length() > 30	) {
					continue;
				}

				output.write( "INSERT INTO public.cyrillic_mongol(cyrillic) VALUES ('" + word + "') " );
				output.write(System.getProperty("line.separator"));
				count++;
			}
			output.close();
			System.out.println( count );
		} finally {
		}
	}

	private static void loadMapFromDB( Map <String,String> map ) throws Exception {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			Class.forName(DBUtils.DB_DRIVER);
			conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
			stmt = conn.createStatement();
			rs = stmt.executeQuery("SELECT cyrillic FROM cyrillic_mongol ");
			while (rs.next()) {
				map.put(rs.getString("cyrillic"), null);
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
