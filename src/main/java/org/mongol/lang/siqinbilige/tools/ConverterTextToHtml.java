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

public class ConverterTextToHtml {

	private final static String LINE_SEPERATOR = "\r\n";
	private final static String TITLE_MARK = "__TITLE__";
	private final static String MAIN_CONTENT_MARK = "__MAIN__CONTENT__";
	private final static String TEXT_DIRECTORY = "O:/java/workspace/mongol/fontproject/homepage/textsource";
	private static String template = "";

	private static Map<String,String> map= new HashMap<String,String>();
	private static MongolMap mapCorrection= new MongolMap();
	private static Map<String,String> mapOldNew = new HashMap<String,String>();

	/**
	 * @param args
	 * @throws Exception
	 */
	public static void main(String[] args) throws Exception {

//		loadMongolWord(map);
		loadMongolWordCorrection(mapCorrection);
		loadMongolWordOldNew(mapOldNew);

		StringBuffer sbTemplate = new StringBuffer();
		BufferedReader reader = null;
		reader = new BufferedReader(new FileReader(new File( TEXT_DIRECTORY.replaceAll( "textsource" , "htmlsource") + "/template.html" )));
		String text = null;
		while ((text = reader.readLine()) != null) {
			sbTemplate.append( text + LINE_SEPERATOR );
		}
		template = sbTemplate.toString();
		reader.close();

		generateAll( TEXT_DIRECTORY );
	}

	private static void generateAll( String path ) throws Exception {

		File folder = new File(path);
		File[] listOfFiles = folder.listFiles();
		for (int j = 0; j < listOfFiles.length; j++) {
			StringBuffer sbText = new StringBuffer();
			if (listOfFiles[j].isFile() && listOfFiles[j].getName().toUpperCase().endsWith( ".TXT" ) ) {
				String title = "";
				String author = "";
				sbText.append( "<div style=\"text-align:right\"><a href=\"http://www.mongolfont.com/mn/document/index.html\">ᠪᠤᠴᠠᠬᠤ</a></div>" + LINE_SEPERATOR );
				System.out.println("File " + listOfFiles[j].getPath());
				BufferedReader reader = null;
				reader = new BufferedReader(new FileReader(listOfFiles[j]));
				String text = null;
				boolean isFirstLine = false;
				boolean isSecondLine = false;
				while ((text = reader.readLine()) != null) {
					if ( title.length() == 0 ) {
						title = text.trim();
						isFirstLine = true;
					} else {
						if ( author.length() == 0 ) {
							isSecondLine = true;
							author = text.trim();
						} else {
							isSecondLine = false;
						}
						isFirstLine = false;
					}

					if ( text.trim().length() == 0 ) {
						text = "&nbsp;";
					} else {
						text = UtilsMongolian.correctMongolianWords(text, null, mapCorrection, null );
					}
					
					if ( isFirstLine ) {
						sbText.append( "<h1>" + text.trim() + "</h1>" );
					} else {
						if ( isSecondLine ) {
							sbText.append( "<h2>" + text.trim() + "</h2>" );
						} else {
							sbText.append( "<p>" + text.trim() + "</p>" );
						}
					}
					sbText.append( LINE_SEPERATOR );
				}
				File dir = new File( path.toLowerCase().replaceAll( "textsource" , "htmlsource") );
				if ( !dir.exists() ) {
					dir.mkdir();
				}
				sbText.append( "<div style=\"text-align:right\"><a href=\"http://www.mongolfont.com/mn/document/index.html\">ᠪᠤᠴᠠᠬᠤ</a></div>" + LINE_SEPERATOR );
				PrintWriter html = new PrintWriter(new File(path.replaceAll( "textsource" , "htmlsource") + "/" + listOfFiles[j].getName().toLowerCase().replaceAll(".txt", ".html")), "UTF-8");
				html.println( template.replaceAll(TITLE_MARK, title ).replace( MAIN_CONTENT_MARK, sbText.toString() ) );
				html.close();
				reader.close();
			} else if (listOfFiles[j].isDirectory() ) {
				generateAll( listOfFiles[j].getPath() );
			}
		}

		System.out.println("Finished !!!");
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
