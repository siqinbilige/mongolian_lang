package org.mongol.lang.siqinbilige.tools;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import org.mongol.lang.siqinbilige.utils.DBUtils;
import org.mongol.lang.siqinbilige.utils.MongolMap;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;

public class ConverOldToNew {

	private final static String FILES_DIRECTORY = "O:/java/workspace/mongol/fontproject/homepage/release/mn";
	private final static String NEW_DIRECTORY = "2020";
	
	private static MongolMap mapCorrection= new MongolMap();
	private static Map<String,String> mapOldNew = new HashMap<String,String>();

	/**
	 * @param args
	 * @throws Exception
	 */
	public static void main(String[] args) throws Exception {

		loadMongolWordCorrection(mapCorrection);
		loadMongolWordOldNew(mapOldNew);

		generateAll( FILES_DIRECTORY );

	}

	private static void generateAll( String path ) throws Exception {

		File folder = new File(path);
		File[] listOfFiles = folder.listFiles();
		for (int j = 0; j < listOfFiles.length; j++) {
			if (listOfFiles[j].isFile() && listOfFiles[j].getName().endsWith( ".html" ) ) {
				System.out.println("File " + listOfFiles[j].getPath());

				File dir = new File( path + "/" + NEW_DIRECTORY );
				if ( !dir.exists() ) {
					dir.mkdir();
				}

				PrintWriter newFile = new PrintWriter(new File(path + "/" + NEW_DIRECTORY + "/" + listOfFiles[j].getName()), "UTF-8");

				BufferedReader reader = new BufferedReader(new FileReader(listOfFiles[j]));
				String text = null;
				while ((text = reader.readLine()) != null) {
					if ( text.trim().length() > 0 ) {
						text = UtilsMongolian.correctMongolianWords(text, null, mapCorrection, null );
					}
					newFile.println( text );
				}
				reader.close();
				newFile.close();
			} else if (listOfFiles[j].isDirectory() ) {
				if( !NEW_DIRECTORY.equals(listOfFiles[j].getName()) ) {
					generateAll( listOfFiles[j].getPath() );
				}
			} else {
				// System.out.println("Not html file " + listOfFiles[j].getPath());
			}
		}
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

	public static void loadMongolWordOldNew( Map<String,String> map ) throws Exception {
		Connection conn = null;
		conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
		Statement stmt = conn.createStatement();
		ResultSet rs = stmt.executeQuery("SELECT word_old, word_new FROM mongol_word_old_new ORDER BY word_old ");
		while (rs.next()) {
			map.put(rs.getString("word_old"), rs.getString("word_new"));
		}
	}

}
