package org.mongol.lang.siqinbilige.tools.cyrillic;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.CharacterIterator;
import java.text.StringCharacterIterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.utils.ConverterCyrillic;
import org.mongol.lang.siqinbilige.utils.DBUtils;

public class CollectCyrillicTextFromFile {

	private final static String SOURCE_FILE_DIRECTORY = "O:/CyrillicDocuments/dictionary/";
	private final static int SQL_LINE_PER_COMMIT = 1000;
	private static Map<String,String> mapCyrillicWord = new HashMap<String,String>();
	private static Map<String,String> mapCyrillicWordCorect = new HashMap<String,String>();
	private static Map<String,String> map = new HashMap<String,String>();
	private static List<String> list = new ArrayList<String>();
	private static int countUpdate = 0;
	private static int countInsert = 0;

	/**
	 * @param args
	 * @throws Exception
	 */
	public static void main(String[] args) throws Exception {

		loadMapFromDB( mapCyrillicWord, mapCyrillicWordCorect );

		generateAll( SOURCE_FILE_DIRECTORY );

		System.out.println("Update : " + countUpdate);
		System.out.println("Insert : " + countInsert);
	}

	private static void generateAll( String path ) throws Exception {
	
		File folder = new File(path);
		File[] listOfFiles = folder.listFiles();
		for (int j = 0; j < listOfFiles.length; j++) {
			if ( listOfFiles[j].isFile() ) {
				System.out.println("File " + listOfFiles[j].getPath());

				try {
					BufferedReader input = new BufferedReader(new FileReader(listOfFiles[j]));
					try {
						String line = null;
						while ((line = input.readLine()) != null) {
							if ( line == null || line.trim().length() <= 0 ) {
								continue;
							}

							CharacterIterator it = new StringCharacterIterator(line);
							StringBuilder sb = new StringBuilder();
							for (char ch=it.first(); ch != CharacterIterator.DONE; ch=it.next()) {
								if ( ConverterCyrillic.isCyrillicMonglianCharacter( ch ) ) {
									sb.append( ch );
								} else {
									if ( sb.length() > 0 ) {
										String word = sb.toString().toLowerCase();
										if( mapCyrillicWord.containsKey(word) ) {
											if( !mapCyrillicWordCorect.containsKey(word) ) {
												list.add("UPDATE cyrillic_mongol SET is_correct=1 WHERE id=" + mapCyrillicWord.get(word) + ";");
												mapCyrillicWordCorect.put(word, null);
												countUpdate++;
											}
										} else {
											if( !map.containsKey(word) ) {
												list.add("INSERT INTO cyrillic_mongol (cyrillic,is_correct) VALUES ( '" + word + "', 1 );" );
												map.put(word, null);
												countInsert++;
											}
										}
										sb = new StringBuilder("");
									}
								}
								if( list.size() >= SQL_LINE_PER_COMMIT ) {
									String [] sqls = new String[list.size()];
									list.toArray(sqls);
									DBUtils.runSQL(sqls);
									list = new ArrayList<String>();
								}
							}
							if ( sb.length() > 0 ) {
								String word = sb.toString().toLowerCase();
								if( mapCyrillicWord.containsKey(word) ) {
									if( !mapCyrillicWordCorect.containsKey(word) ) {
										list.add("UPDATE cyrillic_mongol SET is_correct=1 WHERE id=" + mapCyrillicWord.get(word) + ";");
										mapCyrillicWordCorect.put(word, null);
										countUpdate++;
									}
								} else {
									if( !map.containsKey(word) ) {
										list.add("INSERT INTO cyrillic_mongol (cyrillic,is_correct) VALUES ( '" + word + "', 1 );" );
										map.put(word, null);
										countInsert++;
									}
								}
								sb = new StringBuilder("");
							}
							if( list.size() > 0 ) {
								String [] sqls = new String[list.size()];
								list.toArray(sqls);
								DBUtils.runSQL(sqls);
								list = new ArrayList<String>();
							}
						}
					} finally {
						input.close();
					}
				} catch (IOException ex) {
					ex.printStackTrace();
				}

			} else if (listOfFiles[j].isDirectory() ) {
				generateAll( listOfFiles[j].getPath() );
			}
		}
	}

	private static void loadMapFromDB( Map <String,String> map, Map <String,String> map2 ) throws Exception {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			Class.forName(DBUtils.DB_DRIVER);
			conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
			stmt = conn.createStatement();
			rs = stmt.executeQuery("SELECT cyrillic,id,is_correct FROM cyrillic_mongol ");
			while (rs.next()) {
				map.put(rs.getString("cyrillic"), rs.getString("id"));
				String isCorrect = rs.getString("is_correct");
				if( "1".equals(isCorrect) ) {
					map2.put(rs.getString("cyrillic"), null);
				}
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
