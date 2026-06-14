package org.mongol.lang.siqinbilige.maintenance;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.CharacterIterator;
import java.text.StringCharacterIterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.Relation;
import org.mongol.lang.siqinbilige.utils.ConverterCyrillic;
import org.mongol.lang.siqinbilige.utils.CyrillicMap;
import org.mongol.lang.siqinbilige.utils.CyrillicMongolMap;
import org.mongol.lang.siqinbilige.utils.DBUtils;
import org.mongol.lang.siqinbilige.utils.MongolMap;
import org.mongol.lang.siqinbilige.utils.MongolWordMap;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;
import org.mongol.lang.siqinbilige.utils.UtilsMongolianDagabvri;

public class CollectMongolWordAssociation {

	private final static String SQL_FILE_NAME = "T:/download/InserMongolWordAssociation.sql";

	private final static MongolMap mMap = new MongolMap();
	private final static MongolMap mCorrectionMap = new MongolMap();

	private final static  CyrillicMap cMap = new CyrillicMap();
	private final static  Map<String,String> cMapOther = new HashMap<String,String>();
	private final static  Map<String,String> cMapAbbreviation = new HashMap<String,String>();
	private final static  Map<String,String> cMapSupplement = new HashMap<String,String>();
	private final static  Map<String,String> cMapSpecial = new HashMap<String,String>();
	private final static  Map<String,Relation> cMapRelation = new HashMap<String,Relation>();

	private final static Map<String,String> dMap = UtilsMongolianDagabvri.getDagabvriMap();
	private final static Map<String,Integer> pMap = new HashMap<String,Integer>();

	private final static MongolWordMap mongolWordMap = new MongolWordMap();
	private final static CyrillicMongolMap cyrillicMongolMap = new CyrillicMongolMap();

	private final static List<String> list = new ArrayList< String>();
	private static boolean isCyrillic =false;

	/**
	 * @param args
	 * @throws Exception
	 */
	public static void main(String[] args) throws Exception {

//		isCyrillic = true;
		isCyrillic = false;

		loadMMapFromDB( mMap );
		mongolWordMap.map = mMap;

		loadMCMapFromDB( mCorrectionMap );
		mongolWordMap.mapCorrection = mCorrectionMap;
		
		if( isCyrillic ) {
			loadCMapFromDB( cMap );
			cyrillicMongolMap.map = cMap;

			loadCMapOtherFromDB( cMapOther );
			cyrillicMongolMap.mapOther = cMapOther;

			loadCAbbreviationFromDB( cMapAbbreviation );
			cyrillicMongolMap.mapAbbreviation = cMapAbbreviation;

			loadCSupplementFromDB( cMapSupplement );
			cyrillicMongolMap.mapSupplement = cMapSupplement;

			loadCSpecialMapFromDB( cMapSpecial );
			cyrillicMongolMap.mapSpecial = cMapSpecial;

			loadCRelationMapFromDB( cMapRelation );
			cyrillicMongolMap.mapRelation = cMapRelation;
			
			generateAll( "T:/download/CyrillicText/zzztxt/" );
		}
		generateAll( "T:/download/MongolText/" );
		generateAll( "T:/download/MongolText2/" );
		generateAll( "T:/download/MenkSoftText" );

		Class.forName(DBUtils.DB_DRIVER);
		Connection conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
		conn.setAutoCommit(false);
		PreparedStatement pStmt	= conn.prepareStatement("INSERT INTO mongol_word_association ( word,wordnext,frequency ) VALUES ( ?, ?, ? )");
		DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD).createStatement().execute("DELETE FROM mongol_word_association;");

		int commitCount = 0;
		Iterator<?> it = pMap.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry pairs = (Map.Entry) it.next();
			String key = pairs.getKey().toString();
			String [] items = key.split("_");
			String value = pairs.getValue().toString();
			if( pMap.get(key) > 2 ) {
				list.add("INSERT INTO mongol_word_association ( word,wordnext,frequency ) VALUES ( '" + items[0] + "','" + items[1] + "', " +value + " );");
				pStmt.setString(1, items[0]);
				pStmt.setString(2, items[1]);
				pStmt.setInt(3, Integer.valueOf(value));
				pStmt.execute();
				if( commitCount > 10000 ) {
					conn.commit();
					commitCount = 0;
				} else {
					commitCount++;
				}
			}
		}

		conn.commit();

		PrintWriter out = new PrintWriter(new File(SQL_FILE_NAME));
		Collections.sort(list);
		for (String text : list) {
			out.println( text );
		}
		out.close();

		System.out.println("Finished !!!  " + list.size() );
	}

	private static void generateAll( String path ) throws Exception {

		File folder = new File(path);
		File[] listOfFiles = folder.listFiles();
		for (int j = 0; j < listOfFiles.length; j++) {
			if ( listOfFiles[j].isFile() ) {
				System.out.println("File " + listOfFiles[j].getPath());
				BufferedReader reader = new BufferedReader(new FileReader(listOfFiles[j]));
				String text = null;
				while ((text = reader.readLine()) != null) {
					if( isCyrillic ) {
						collectMongolPhrase(ConverterCyrillic.convertToMongol(text, mongolWordMap, cyrillicMongolMap, null));
					} else {
						collectMongolPhrase(UtilsMongolian.correctMongolianWords(text, mMap, mCorrectionMap, null));
					}
				}
				reader.close();
			} else if (listOfFiles[j].isDirectory() ) {
				generateAll( listOfFiles[j].getPath() );
			}
		}
	}

	private static void collectMongolPhrase( String lineOfText ) {
		String prevWord = null;
		CharacterIterator it = new StringCharacterIterator( lineOfText);
		StringBuilder sb = new StringBuilder();
		for (char ch=it.first(); ch != CharacterIterator.DONE; ch=it.next()) {
			if ( UtilsMongolian.isMonglianCharacter( ch,true ) ) {
				if( ch == UtilsMongolian.ZWJ ) {
					sb.append( UtilsMongolian.NIRVGV );
				} else if( ch == UtilsMongolian.NNBSP ) {
					sb.append( UtilsMongolian.MVS );
				} else {
					sb.append( ch );
				}
			} else {
				if ( sb.length() > 0 ) {
					String word = sb.toString();
					String [] words = UtilsMongolianDagabvri.splitWithDagabvri(word);
					if( word.charAt(0) != UtilsMongolian.MVS
							&& mMap.containsKey(words[0])
							&& words[0].length() > 2
							&& !dMap.containsKey(words[0]) ) {
						if( prevWord != null ) {
							String key = prevWord + "_" + words[0];
							if ( !pMap.containsKey( key ) ) {
								pMap.put(key, 1);
							} else {
								pMap.put(key, pMap.get(key) + 1);
							}
						}
						prevWord = word;
						if( ch != 0x0020 ) {
							prevWord = null;
						}
					} else {
						prevWord = null;
					}
					sb = new StringBuilder("");
				} else {
					if( ch != 0x0020 ) {
						prevWord = null;
					}
				}
			}
		}
		if ( sb.length() > 0 ) {
			String word = sb.toString();
			String [] words = UtilsMongolianDagabvri.splitWithDagabvri(word);
			if( word.charAt(0) != UtilsMongolian.MVS
					&& mMap.containsKey(words[0])
					&& words[0].length() > 2
					&& !dMap.containsKey(words[0]) ) {
				if( prevWord != null ) {
					String key = prevWord + "_" + words[0];
					if ( !pMap.containsKey( key ) ) {
						pMap.put(key, 1);
					} else {
						pMap.put(key, pMap.get(key) + 1);
					}
				}
			}
			sb = new StringBuilder("");
		}

	}

	private static void loadMMapFromDB( MongolMap map  ) throws Exception {

		System.out.print( "Load mongol words start..." );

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

		System.out.print( "Load correction mongol words start..." );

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

	private static void loadCMapFromDB( CyrillicMap map  ) throws Exception {

		System.out.print( "Load cyrillic words start..." );

		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			Class.forName(DBUtils.DB_DRIVER);
			conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
			stmt = conn.createStatement();
			rs = stmt.executeQuery("SELECT cyrillic, mongol FROM cyrillic_mongol_word WHERE mongol is NOT NULL AND mongol <> '' order BY cyrillic ");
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

	private static void loadCMapOtherFromDB( Map <String,String> map  ) throws Exception {

		System.out.print( "Load cyrillic other words start..." );

		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			Class.forName(DBUtils.DB_DRIVER);
			conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
			stmt = conn.createStatement();
			rs = stmt.executeQuery("SELECT cyrillic,mongol_other FROM cyrillic_mongol WHERE mongol_other IS NOT NULL ");
			while (rs.next()) {
				map.put(rs.getString("cyrillic"), rs.getString("mongol_other"));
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

	private static void loadCSpecialMapFromDB( Map <String,String> map  ) throws Exception {

		System.out.print( "Load cyrillic special words start..." );

		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			Class.forName(DBUtils.DB_DRIVER);
			conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
			stmt = conn.createStatement();
			rs = stmt.executeQuery("SELECT cyrillic, mongol FROM cyrillic_mongol_special WHERE mongol IS NOT NULL ");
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

	private static void loadCAbbreviationFromDB( Map <String,String> map  ) throws Exception {

		System.out.print( "Load cyrillic special words start..." );

		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			Class.forName(DBUtils.DB_DRIVER);
			conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
			stmt = conn.createStatement();
			rs = stmt.executeQuery("SELECT cyrillic_short, mongol FROM cyrillic_mongol_abbreviation WHERE mongol IS NOT NULL ");
			while (rs.next()) {
				map.put(rs.getString("cyrillic_short"), rs.getString("mongol"));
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
	
	private static void loadCSupplementFromDB( Map <String,String> map  ) throws Exception {

		System.out.print( "Load cyrillic special words start..." );

		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			Class.forName(DBUtils.DB_DRIVER);
			conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
			stmt = conn.createStatement();
			rs = stmt.executeQuery("SELECT cyrillic, mongol FROM cyrillic_mongol_supplement WHERE mongol IS NOT NULL ");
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

	private static void loadCRelationMapFromDB( Map <String,Relation> map  ) throws Exception {

		System.out.print( "Load cyrillic special words start..." );

		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			Class.forName(DBUtils.DB_DRIVER);
			conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
			stmt = conn.createStatement();

			rs = stmt.executeQuery("SELECT id, cyrillic FROM cyrillic_mongol_multi ");
			while (rs.next()) {
				map.put(rs.getString("cyrillic"), geWordsByParentId(rs.getLong("id")));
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
	
	private static Relation geWordsByParentId(long parentId) throws Exception {
		Relation relation = new Relation();
		System.out.print( "Load cyrillic special words start..." );

		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			Class.forName(DBUtils.DB_DRIVER);
			conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
			stmt = conn.createStatement();
			rs = stmt.executeQuery("SELECT cyrillic_prev, cyrillic_next, mongol FROM cyrillic_mongol_multi_relation WHERE parent_id = ? AND mongol IS NOT NULL AND ( cyrillic_prev IS NOT NULL OR cyrillic_next IS NOT NULL ) ");
			while (rs.next()) {
				String cyrillicPrev = rs.getString("cyrillic_prev");
				if( cyrillicPrev == null ) {
					cyrillicPrev = "";
				}
				cyrillicPrev = cyrillicPrev.trim();

				String cyrillicNext = rs.getString("cyrillic_next");
				if( cyrillicNext == null ) {
					cyrillicNext = "";
				}
				cyrillicNext = cyrillicNext.trim();

				String mongol =  rs.getString("mongol");
				if( mongol == null ) {
					mongol = "";
				}
				mongol = mongol.trim();

				if( mongol.length() > 0 && ( cyrillicPrev.length() > 0 || cyrillicNext.length() > 0 ) ) {
					if( cyrillicPrev.length() > 0 ) {
						relation.prevMap.put(cyrillicPrev, mongol);
					}
					if( cyrillicNext.length() > 0 ) {
						relation.nextMap.put(cyrillicNext, mongol);
					}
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

		return relation;

	}

}
