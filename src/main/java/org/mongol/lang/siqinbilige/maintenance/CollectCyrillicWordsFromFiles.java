package org.mongol.lang.siqinbilige.maintenance;


import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.CharacterIterator;
import java.text.StringCharacterIterator;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

import org.mongol.lang.siqinbilige.utils.ConverterCyrillic;
import org.mongol.lang.siqinbilige.utils.DBUtils;

public class CollectCyrillicWordsFromFiles {

	private final static String WORD_FILE_NAME = "O:/download/CyrillicWord.txt";
	private final static String PHRASE_FILE_NAME = "O:/download/CyrillicPhrase.txt";

	private final static Map<String,Integer> mapWord = new TreeMap<String,Integer>();
	private final static Map<String,Integer> mapPhrase = new TreeMap<String,Integer>();

	private static String wordPrev = "";

	/**
	 * @param args
	 * @throws Exception 
	 */
	public static void main(String[] args) throws Exception {
		System.out.println( "Start..." );

//		readUnicodeAll("O:/CyrillicDocuments");
//		readUnicodeAll("O:/CyrillicDocuments/zztext");
		readUnicodeAll("O:/CyrillicDocuments/dictionary");

		PrintWriter out = new PrintWriter(new File(WORD_FILE_NAME), "UTF-8");
		Iterator<?> it = mapWord.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("rawtypes")
			Map.Entry pairs = (Map.Entry) it.next();
			out.write( pairs.getKey().toString() + "|" + pairs.getValue().toString() );
			out.write(System.getProperty("line.separator"));
		}
		out.close();
		System.out.println( "Words : " + mapWord.size() );

		out = new PrintWriter(new File(PHRASE_FILE_NAME), "UTF-8");
		it = mapPhrase.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("rawtypes")
			Map.Entry pairs = (Map.Entry) it.next();
			String key = pairs.getKey().toString();
			String value = pairs.getValue().toString();
			out.write( key + "|" + value );
			out.write(System.getProperty("line.separator"));
		}
		out.close();
		System.out.println( "Phrases : " + mapPhrase.size() );
	}

	private static void readUnicodeAll( String path ) throws Exception {

		File folder = new File(path);
		File[] listOfFiles = folder.listFiles();
		for (int j = 0; j < listOfFiles.length; j++) {
			if ( listOfFiles[j].isFile() ) {
				System.out.println(listOfFiles[j].getAbsolutePath());
				String line = null;
				BufferedReader reader = new BufferedReader(new FileReader(listOfFiles[j]));
				while ((line = reader.readLine()) != null) {
					CharacterIterator it = new StringCharacterIterator(line);
					StringBuilder sb = new StringBuilder();
					for (char ch=it.first(); ch != CharacterIterator.DONE; ch=it.next()) {
						if ( ConverterCyrillic.isCyrillicMonglianCharacter( ch ) ) {
							sb.append( ch );
						} else if ( 'Ї' == ch ) {
							sb.append('Ү');
						} else if ( 'Y' == ch ) {
							sb.append('Ү');
						} else if ( 'V' == ch ) {
							sb.append('Ү');
						} else if ( 'v' == ch) {
							sb.append('ү');
						} else if ( 'ї' == ch ) {
							sb.append('Ү');
						} else if ( 'є' == ch ) {
							sb.append('ө');
						} else if ( 'Є' == ch ) {
							sb.append('Ө');
						} else if ( 'Ѳ' == ch ) {
							sb.append('Ө');
						} else if ( 'ѳ' == ch ) {
							sb.append('ө');
						} else if ( 'X' == ch ) {
							sb.append('Х');
						} else if ( 'x' == ch ) {
							sb.append('х');
						} else if ( 'T' == ch ) {
							sb.append('Т');
						} else if ( 'M' == ch ) {
							sb.append('М');
						} else if ( 'm' == ch ) {
							sb.append('м');
						} else {
							if ( sb.length() > 0 ) {
								String word = sb.toString().toLowerCase();
								if( word.length() >= 2 ) {
									if( mapWord.containsKey(word) ) {
										mapWord.put(word, mapWord.get(word)+1);
									} else {
										mapWord.put(word, 1);
									}

									if( wordPrev != null && wordPrev.length() > 0 )
									{
										String phrase = wordPrev + "_" + word;
										if( mapPhrase.containsKey(phrase) )
										{
											mapPhrase.put(phrase, mapPhrase.get(phrase) + 1);
										} else {
											mapPhrase.put(phrase, 1);
										}
									}
								
									wordPrev = word;
								}
								sb = new StringBuilder("");
							}
							if( ch != 0x0020 )
							{
								wordPrev = "";
							}
						}
					}
					if ( sb.length() > 0 ) {
						String word = sb.toString().toLowerCase();
						if( word.length() >= 2 ) {
							if( mapWord.containsKey(word) ) {
								mapWord.put(word, mapWord.get(word)+1);
							} else {
								mapWord.put(word, 1);
							}

							if( wordPrev != null && wordPrev.length() > 0 )
							{
								String phrase = wordPrev + "_" + word;
								if( mapPhrase.containsKey(phrase) )
								{
									mapPhrase.put(phrase, mapPhrase.get(phrase) + 1);
								} else {
									mapPhrase.put(phrase, 1);
								}
							}
						}
						sb = new StringBuilder("");
					}
				}
				reader.close();
			} else if (listOfFiles[j].isDirectory() ) {
				readUnicodeAll( listOfFiles[j].getPath() );
			}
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
