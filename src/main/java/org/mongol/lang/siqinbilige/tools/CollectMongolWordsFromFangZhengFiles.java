package org.mongol.lang.siqinbilige.tools;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.mongol.lang.siqinbilige.utils.ConverterFangZheng;
import org.mongol.lang.siqinbilige.utils.DBUtils;
import org.mongol.lang.siqinbilige.utils.MongolMap;
import org.mongol.lang.siqinbilige.utils.Utils;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;

public class CollectMongolWordsFromFangZhengFiles {

	private final static String TARGET_FILE_NAME = "O:/download/InsertMongolWords.sql";

	private final static MongolMap map = new MongolMap();
	private final static MongolMap cMap = new MongolMap();

	private final static Map<String,String> nMap = new HashMap<String,String>();
	

	/**
	 * @param args
	 * @throws Exception 
	 */
	@SuppressWarnings("rawtypes")
	public static void main(String[] args) throws Exception {
		System.out.println( "Start..." );

		loadMapFromDB( map );
		loadCMapFromDB( cMap );


//		readFanzZhengAll("T:/Documents/MongolDocumentsFangZheng");
//		readUnicodeAll("T:/download/MongolText");
//		readUnicodeAll("T:/download/MongolText2");
//		readUnicodeAll("O:/java/workspace/mongol/fontproject/homepage/textsource");
//		readUnicodeAll("O:/Delehi/德力海tkcms202004201521");
//		readUnicodeAll("O:/Delehi/集团tkcms202004201134");
//		readUnicodeAll("O:/Delehi/test");
//		readUnicodeAll("O:/MongolText");
//		readUnicodeAll("O:/MongolBook");
//		readUnicodeAll("O:/download/sql");
//		readUnicodeAll("O:/MongolBook2/txt");
		readUnicodeAll("O:/download/uileuge");

		File aFile = new File(TARGET_FILE_NAME);
		PrintWriter output = new PrintWriter(aFile, "UTF-8");
		ArrayList<String> wordList = new ArrayList<String>();
		Iterator<?> it = nMap.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry pairs = (Map.Entry) it.next();
			String key = pairs.getKey().toString();
			wordList.add(key);
		}

		int count = 0;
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
			count++;
			output.write( "INSERT INTO mongol_word_other ( word_other, word_auto ) VALUES ( '" + word + "','" + nMap.get(word) + "' );" );
			output.write(System.getProperty("line.separator"));
		}
		output.close();

//		Utils.saveMap(nMap, TARGET_FILE_NAME.replace(".txt",sdf.format(Calendar.getInstance().getTime())+".txt"));

		System.out.println( "End." + count );
	}

	private static void collectNewMongolianWords( String lineOfText ) {

		if( lineOfText == null || lineOfText.trim().length() <= 0 ) {
			return;
		}

		UtilsMongolian.correctMongolianWords(lineOfText, map, cMap, nMap);
	}

	private static void readFanzZhengAll( String path ) throws Exception {

		File folder = new File(path);
		File[] listOfFiles = folder.listFiles();
		for (int j = 0; j < listOfFiles.length; j++) {
			if ( listOfFiles[j].isFile() ) {
				String text = ConverterFangZheng.convertToMongol(Utils.read(listOfFiles[j].getPath()),false);
				text = UtilsMongolian.correctMongolianWords(text, map, cMap, nMap );
			} else if (listOfFiles[j].isDirectory() ) {
				readFanzZhengAll( listOfFiles[j].getPath() );
			}
		}
	}

	private static void readUnicodeAll( String path ) throws Exception {

		File folder = new File(path);
		File[] listOfFiles = folder.listFiles();
		for (int j = 0; j < listOfFiles.length; j++) {
			// TODO if ( listOfFiles[j].isFile() && listOfFiles[j].getName().endsWith(".txt.txt") ) {
			if ( listOfFiles[j].isFile() && listOfFiles[j].getName().endsWith(".txt") ) {
				System.out.println( listOfFiles[j].getPath() );
				BufferedReader reader = new BufferedReader(new FileReader(listOfFiles[j]));
				String text = null;
				while ((text = reader.readLine()) != null) {
					collectNewMongolianWords(text);
					break;
				}
				reader.close();
			} else if (listOfFiles[j].isDirectory() ) {
				readUnicodeAll( listOfFiles[j].getPath() );
			}
		}
	}

	private static void loadMapFromDB( MongolMap map  ) throws Exception {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			Class.forName(DBUtils.DB_DRIVER);
			conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
			stmt = conn.createStatement();
			rs = stmt.executeQuery("SELECT word FROM mongol_word ");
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

	private static void loadCMapFromDB( MongolMap map  ) throws Exception {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			Class.forName(DBUtils.DB_DRIVER);
			conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
			stmt = conn.createStatement();
			rs = stmt.executeQuery("SELECT invalid_word, valid_word FROM mongol_word_correction WHERE length(trim(valid_word))>0 ");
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
