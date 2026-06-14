package org.mongol.lang.siqinbilige.sqlite;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.CharacterIterator;
import java.text.StringCharacterIterator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import org.mongol.lang.siqinbilige.utils.DBUtils;
import org.mongol.lang.siqinbilige.utils.MongolMap;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;

public class ExportIMEDictionaryMongol {

	public final static String DBFILE = "O:/DelehiIME2021/Setup/edu/db/D0100001.dat";

	public final static int FREQUENCY_LIMIT = 5;
	public final static int PER_GEROUP_LIMIT = 1000;

	public final static MongolMap mMap = new MongolMap();
	public final static MongolMap mCorrectionMap = new MongolMap();

	/**
	 * @param args
	 * @throws Exception
	 */
	public static void main(String[] args) throws Exception {

		Connection connSqlite = null;
		Statement stmtSqlite = null;
		PreparedStatement pStmtSqliteAssociationFirst	= null;
		PreparedStatement pStmtSqliteAssociationNext	= null;
		PreparedStatement pStmtSqliteAssociation		= null;

		try {
			System.out.println( "Start." );

			System.out.println( "Create Database." );
			createDB(DBFILE);

			Class.forName("org.sqlite.JDBC");
			connSqlite = DriverManager.getConnection("jdbc:sqlite:" + DBFILE );
			connSqlite.setAutoCommit(false);
			stmtSqlite = connSqlite.createStatement();

			pStmtSqliteAssociationFirst	= connSqlite.prepareStatement("INSERT INTO association_first ( id, word ) VALUES ( ?, ? )");
			pStmtSqliteAssociationNext	= connSqlite.prepareStatement("INSERT INTO association_next ( id, word ) VALUES ( ?, ? )");
			pStmtSqliteAssociation		= connSqlite.prepareStatement("INSERT INTO association ( first_id, next_id, freq, freq_user ) VALUES ( ?, ?, ?, ? )");

			Map<String,String> wordMap = new HashMap<String,String>();

			System.out.println("Mongolian base characters. ");
			for (Map.Entry<String, String> entry : MONGOL_CHARACTER_MAP.entrySet()) {
				if( wordMap.containsKey( entry.getKey() ) ) {
					continue;
				}
				wordMap.put(entry.getKey(), null);

				String [] values = entry.getValue().split(",");
				StringBuilder sql = new StringBuilder();
				sql.append( "INSERT INTO " +  getTableName(values[0]) + " ( " );
				sql.append( "	word, " );
				sql.append( "	key, " );
				sql.append( "	key_short, " );
				sql.append( "	len, " );
				sql.append( "	len_short,  " );
				sql.append( "	freq, " );
				sql.append( "	freq_user " );
				sql.append( ") VALUES ( " );
				sql.append( 	"'"	+ toLatin(entry.getKey()) + "', " );
				sql.append( 	"'"	+ toLowerCase(values[0]) + "', " );
				sql.append( 	"'"	+ toLowerCase(values[0]) + "', " );
				sql.append( 	"1, " );
				sql.append( 	"1, " );
				sql.append( 	values[1] + ", " );
				sql.append( 	"0" );
				sql.append( "); " );
//			    System.out.println(sql.toString());
				stmtSqlite.executeUpdate( sql.toString() );
			}
			connSqlite.commit();
			System.out.println( wordMap.size() );

			System.out.println("Mongolian base syllables except vowels. ");
			for (Map.Entry<String, String> entry : CAGAN_TQLVGAI_MAP.entrySet()) {
				if( wordMap.containsKey( entry.getKey() ) ) {
					continue;
				}
				wordMap.put(entry.getKey(), null);

				String value = toLowerCase(entry.getValue());
				StringBuilder sql = new StringBuilder();
				sql.append( "INSERT INTO " + getTableName(entry.getValue()) + " ( " );
				sql.append( "	word, " );
				sql.append( "	key, " );
				sql.append( "	key_short, " );
				sql.append( "	len, " );
				sql.append( "	len_short, " );
				sql.append( "	freq, " );
				sql.append( "	freq_user " );
				sql.append( ") VALUES ( " );
				sql.append( 	"'"	+ toLatin(entry.getKey()) + "', " );
				sql.append( 	"'"	+ value + "', " );
				sql.append( 	"'"	+ value + "', " );
				sql.append( 	"2, " );
				sql.append( 	"2, " );
				sql.append( 	"0, " );
				sql.append( 	"0" );
				sql.append( "); " );
//			    System.out.println(sql.toString());
				stmtSqlite.executeUpdate( sql.toString() );
			}
			connSqlite.commit();
			System.out.println( wordMap.size() );

			System.out.println("Chinese base pinyin. ");
			for (Map.Entry<String, String> entry : PINYIN_MAP.entrySet()) {
				if( wordMap.containsKey( entry.getKey() ) ) {
					continue;
				}
				wordMap.put(entry.getKey(), null);

				StringBuilder sql = new StringBuilder();

				String word = entry.getKey();
				String key = toKey(word);

				sql.append( "INSERT INTO " + getTableName(key) + " ( " );
				sql.append( "	word, " );
				sql.append( "	key, " );
				sql.append( "	key_short, " );
				sql.append( "	key_other, " );
				sql.append( "	len, " );
				sql.append( "	len_short, " );
				sql.append( "	freq, " );
				sql.append( "	freq_user " );
				sql.append( ") VALUES ( " );
				sql.append( 	"'"	+ toLatin(word) + "', " );
				sql.append( 	"'"	+ toLowerCase(key) + "', " );
				sql.append( 	"'"	+ toLowerCase(toKeyShort(word)) + "', " );
				sql.append( 	"'"	+ entry.getValue() + "', " );
				sql.append( 	"" + word.length() + ", " );
				sql.append( 	"" + key.length() + ", " );
				sql.append( 	"0, " );
				sql.append( 	"0 " );
				sql.append( "); " );
			    // System.out.println(sql.toString());
				stmtSqlite.executeUpdate( sql.toString() );
			}
			connSqlite.commit();
			System.out.println( wordMap.size() );

			System.out.println("Other characters. ");
			for (Map.Entry<String, String> entry : OTHER_CHARACTER_MAP.entrySet()) {
				if( wordMap.containsKey( entry.getKey() ) ) {
					continue;
				}
				wordMap.put(entry.getKey(), null);

				String key = toKey(entry.getValue());
				String keyShort = toKey(entry.getValue());
				StringBuilder sql = new StringBuilder();
				sql.append( "INSERT INTO " + getTableName(key) + " ( " );
				sql.append( "	word, " );
				sql.append( "	key, " );
				sql.append( "	key_short, " );
				sql.append( "	len, " );
				sql.append( "	len_short, " );
				sql.append( "	freq, " );
				sql.append( "	freq_user " );
				sql.append( ") VALUES ( " );
				sql.append( 	"'"	+ entry.getKey() + "', " );
				sql.append( 	"'"	+ toLowerCase(key) + "', " );
				sql.append( 	"'"	+ toLowerCase(keyShort) + "', " );
				sql.append( 	"" + key.length() + ", " );
				sql.append( 	"" + key.length() + ", " );
				sql.append( 	"0, " );
				sql.append( 	"0" );
				sql.append( "); " );
//			    System.out.println(sql.toString());
				stmtSqlite.executeUpdate( sql.toString() );
			}
			connSqlite.commit();
			System.out.println( wordMap.size() );

			System.out.println("Other mongolian words. ");
			loadMongolWord( mMap );
			Map<String,String> mmMap = new HashMap<String,String>();
			loadMongolWord2( mmMap );
			int commitCount = 0;
			for (Map.Entry<String, String> entry : mmMap.entrySet()) {
				String word = entry.getKey();
				if( word == null || word.trim().length() <= 0 || word.indexOf(" ") >=0 ) {
					continue;
				}

				char ch = word.charAt(0);
				if( ch < 0x1820 || ch > 0x1842 ) {
					continue;
				}

				if( wordMap.containsKey( word ) ) {
					continue;
				}
				wordMap.put(word, null);

				StringBuilder sql = new StringBuilder();
				String key = toKey(word);
				sql.append( "INSERT INTO " + getTableName(key) + " ( " );
				sql.append( "	word, " );
				sql.append( "	key, " );
				sql.append( "	key_short, " );
				sql.append( "	len, " );
				sql.append( "	len_short, " );
				sql.append( "	freq, " );
				sql.append( "	freq_user " );
				sql.append( ") VALUES ( " );
				sql.append( 	"'"	+ toLatin(word) + "', " );
				sql.append( 	"'"	+ toLowerCase(key) + "', " );
				sql.append( 	"'"	+ toLowerCase(toKeyShort(word)) + "', " );
				sql.append( 	"" + word.length() + ", " );
				sql.append( 	"" + key.length() + ", " );
				sql.append( 	"0, " );
				sql.append( 	"0 " );
				sql.append( "); " );
				// System.out.println(sql.toString());
				stmtSqlite.executeUpdate( sql.toString() );
				
				if( commitCount >= 1000 ) {
					connSqlite.commit();
					commitCount = 0;
					System.out.println( wordMap.size() );
				} else {
					commitCount++;
				}
			}
			connSqlite.commit();
			System.out.println( wordMap.size() );

			System.out.print( "Insert associations." );
			Map<String,Integer> aMap = new HashMap<String,Integer>();
			loadMCMapFromDB(mCorrectionMap);
			loadAMapFromDB(aMap);
			loadAMapFromDBPhrase(aMap);
			commitCount = 0;
			int firstId = 1;
			int nextId  = 1;
			Map<String,Integer> firstMap = new HashMap<String,Integer>();
			Map<String,Integer> nextMap = new HashMap<String,Integer>();
			for (Map.Entry<String, Integer> pair : aMap.entrySet()) {
				String [] words = pair.getKey().toString().trim().split("_");
				String word = words[0];
				String wordnext = words[1];
				Integer frequency = (Integer)pair.getValue();

				if( !firstMap.containsKey(word) ) {
					pStmtSqliteAssociationFirst.setInt(1, firstId);
					pStmtSqliteAssociationFirst.setString(2, toLatin(word));
					pStmtSqliteAssociationFirst.execute();
					firstMap.put(word,firstId);
					firstId++;
				}

				if( !nextMap.containsKey(wordnext) ) {
					pStmtSqliteAssociationNext.setInt(1, nextId);
					pStmtSqliteAssociationNext.setString(2, toLatin(wordnext));
					pStmtSqliteAssociationNext.execute();
					nextMap.put(wordnext,nextId);
					nextId++;
				}

				pStmtSqliteAssociation.setInt(1, firstMap.get(word));
				pStmtSqliteAssociation.setInt(2, nextMap.get(wordnext));
				pStmtSqliteAssociation.setInt(3, frequency);
				pStmtSqliteAssociation.setInt(4, 0);
				pStmtSqliteAssociation.execute();

				if( commitCount >= 1000 ) {
					connSqlite.commit();
					commitCount = 0;
					System.out.println( firstMap.size() + " : " + nextMap.size());
				} else {
					commitCount++;
				}
			}
			connSqlite.commit();
			System.out.println( "(" + aMap.size() + ")" );

		} finally {
			if (stmtSqlite != null)
				stmtSqlite.close();
			if (pStmtSqliteAssociation != null)
				pStmtSqliteAssociation.close();
			if (pStmtSqliteAssociationNext != null)
				pStmtSqliteAssociationNext.close();
			if (pStmtSqliteAssociationFirst != null)
				pStmtSqliteAssociationFirst.close();
			if (connSqlite != null)
				connSqlite.close();
		}
	}

	private static void loadAMapFromDB( Map <String,Integer> map  ) throws Exception {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			Class.forName(DBUtils.DB_DRIVER);
			conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
			stmt = conn.createStatement();
			rs = stmt.executeQuery("SELECT * FROM ( SELECT ROW_NUMBER() OVER (PARTITION BY word ORDER BY frequency desc) AS r, t.* FROM mongol_word_association t WHERE frequency >= " + FREQUENCY_LIMIT + " ) x WHERE x.r <= " + PER_GEROUP_LIMIT);
			while (rs.next()) {
				map.put(rs.getString("word").trim()+ "_" + rs.getString("wordnext").trim(),rs.getInt("frequency"));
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

	private static void loadAMapFromDBPhrase( Map <String,Integer> map  ) throws Exception {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			Class.forName(DBUtils.DB_DRIVER);
			String DB_URL		= "jdbc:postgresql://localhost:5432/mongolian_dictionary";
			String DB_USER		= "dicuser";
			String DB_PASSWORD	= "mongolian1234567890";
			conn = DriverManager.getConnection( DB_URL, DB_USER, DB_PASSWORD);
			stmt = conn.createStatement();
			rs = stmt.executeQuery("SELECT phrase FROM mongol_phrase ORDER BY phrase ");
			while (rs.next()) {
				String phrase = UtilsMongolian.correctMongolianWords(rs.getString("phrase").trim(), mMap, mCorrectionMap, null);
				int index = phrase.indexOf( ' ' );
				if( index > 0 ) {
					map.put(phrase.substring(0, index) + "_" + phrase.substring(index+1),100);
					System.out.println(phrase);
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

	public static void loadMongolWord2( Map<String,String> map ) throws Exception {
		Connection conn = null;
		conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
		Statement stmt = conn.createStatement();
		ResultSet rs = stmt.executeQuery("SELECT word FROM mongol_word ORDER BY word ");
		while (rs.next()) {
			String word = rs.getString("word");
			map.put(word, null);
		}
		rs.close();
		stmt.close();
		conn.close();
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
		rs.close();
		stmt.close();
		conn.close();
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


	private static String toLatin( String word ) {
		CharacterIterator it = new StringCharacterIterator(word);
		StringBuilder sb = new StringBuilder();
		for (char ch=it.first(); ch != CharacterIterator.DONE; ch=it.next()) {
			if( ch == 0x200D ) {	sb.append( "#" );
			} else if( ch == 0x180A ) {	sb.append( "#" );
			} else if( ch == 0x180B ) {	sb.append( "+" );
			} else if( ch == 0x180C ) {	sb.append( "," );
			} else if( ch == 0x180D ) {	sb.append( "-" );
			} else if( ch == 0x180E ) {	sb.append( "." );
			} else if( ch == 0x202F ) {	sb.append( "." );
			} else if( ch == 0x180F ) {	sb.append( "0" );

			} else if( ch == 0x1820 ) {	sb.append( "1" );
			} else if( ch == 0x1821 ) {	sb.append( "2" );
			} else if( ch == 0x1822 ) {	sb.append( "3" );
			} else if( ch == 0x1823 ) {	sb.append( "4" );
			} else if( ch == 0x1824 ) {	sb.append( "5" );
			} else if( ch == 0x1825 ) {	sb.append( "6" );
			} else if( ch == 0x1826 ) {	sb.append( "7" );
			} else if( ch == 0x1827 ) {	sb.append( "8" );

			} else if( ch == 0x1828 ) {	sb.append( "9" );
			} else if( ch == 0x1829 ) {	sb.append( "a" );
			} else if( ch == 0x182A ) {	sb.append( "b" );
			} else if( ch == 0x182B ) {	sb.append( "c" );
			} else if( ch == 0x182C ) {	sb.append( "d" );
			} else if( ch == 0x182D ) {	sb.append( "e" );
			} else if( ch == 0x182E ) {	sb.append( "f" );
			} else if( ch == 0x182F ) {	sb.append( "g" );
			} else if( ch == 0x1830 ) {	sb.append( "h" );
			} else if( ch == 0x1831 ) {	sb.append( "i" );
			} else if( ch == 0x1832 ) {	sb.append( "j" );
			} else if( ch == 0x1833 ) {	sb.append( "k" );
			} else if( ch == 0x1834 ) {	sb.append( "l" );
			} else if( ch == 0x1835 ) {	sb.append( "m" );
			} else if( ch == 0x1836 ) {	sb.append( "n" );
			} else if( ch == 0x1837 ) {	sb.append( "o" );
			} else if( ch == 0x1838 ) {	sb.append( "p" );

			} else if( ch == 0x1839 ) {	sb.append( "q" );
			} else if( ch == 0x183A ) {	sb.append( "r" );
			} else if( ch == 0x183B ) {	sb.append( "s" );
			} else if( ch == 0x183C ) {	sb.append( "t" );
			} else if( ch == 0x183D ) {	sb.append( "u" );
			} else if( ch == 0x183E ) {	sb.append( "v" );
			} else if( ch == 0x183F ) {	sb.append( "w" );
			} else if( ch == 0x1840 ) {	sb.append( "x" );
			} else if( ch == 0x1841 ) {	sb.append( "y" );
			} else if( ch == 0x1842 ) {	sb.append( "z" );
		    } else {
		    	sb.append(ch);
		    }
		}

		return sb.toString();
	}

	private static String toKey( String word ) {
		CharacterIterator it = new StringCharacterIterator(word);
		StringBuilder sb = new StringBuilder();
		for (char ch=it.first(); ch != CharacterIterator.DONE; ch=it.next()) {
			if( ch == 0x0020 ) {		sb.append( " " );
			} else if( ch == 0x1820 ) {	sb.append( "a" );
			} else if( ch == 0x1821 ) {	sb.append( "e" );
			} else if( ch == 0x1822 ) {	sb.append( "i" );
		    } else if( ch == 0x1823 ) {	sb.append( "q" );
		    } else if( ch == 0x1824 ) {	sb.append( "v" );
		    } else if( ch == 0x1825 ) {	sb.append( "o" );
		    } else if( ch == 0x1826 ) {	sb.append( "u" );
		    } else if( ch == 0x1827 ) {	sb.append( "E" );
		    } else if( ch == 0x1828 ) {	sb.append( "n" );
		    } else if( ch == 0x1829 ) {	sb.append( "N" );
		    } else if( ch == 0x182A ) {	sb.append( "b" );
		    } else if( ch == 0x182B ) {	sb.append( "p" );
		    } else if( ch == 0x182C ) {	sb.append( "h" );
		    } else if( ch == 0x182D ) {	sb.append( "g" );
		    } else if( ch == 0x182E ) {	sb.append( "m" );
		    } else if( ch == 0x182F ) {	sb.append( "l" );
		    } else if( ch == 0x1830 ) {	sb.append( "s" );
		    } else if( ch == 0x1831 ) {	sb.append( "x" );
		    } else if( ch == 0x1832 ) {	sb.append( "t" );
		    } else if( ch == 0x1833 ) {	sb.append( "d" );
		    } else if( ch == 0x1834 ) {	sb.append( "c" );
		    } else if( ch == 0x1835 ) {	sb.append( "j" );
		    } else if( ch == 0x1836 ) {	sb.append( "y" );
		    } else if( ch == 0x1837 ) {	sb.append( "r" );
		    } else if( ch == 0x1838 ) {	sb.append( "w" );
		    } else if( ch == 0x1839 ) {	sb.append( "f" );
		    } else if( ch == 0x183A ) {	sb.append( "k" );
		    } else if( ch == 0x183B ) {	sb.append( "K" );
		    } else if( ch == 0x183C ) {	sb.append( "C" );
		    } else if( ch == 0x183D ) {	sb.append( "z" );
		    } else if( ch == 0x183E ) {	sb.append( "H" );
		    } else if( ch == 0x183F ) {	sb.append( "R" );
		    } else if( ch == 0x1840 ) {	sb.append( "L" );
		    } else if( ch == 0x1841 ) {	sb.append( "Z" );
		    } else if( ch == 0x1842 ) {	sb.append( "Q" );
		    }
		}

		return sb.toString();
	}

	private static String toKeyShort( String word ) {
		CharacterIterator it = new StringCharacterIterator(word);
		StringBuilder sb = new StringBuilder();
		int i = 0;
		for (char ch=it.first(); ch != CharacterIterator.DONE; ch=it.next()) {
			if( ch == 0x0020 ) {		sb.append( " " );
			} else if( ch == 0x1820 ) {	if( i == 0 ) { sb.append( "a" ); }
			} else if( ch == 0x1821 ) {	if( i == 0 ) { sb.append( "e" ); }
			} else if( ch == 0x1822 ) {	if( i == 0 ) { sb.append( "i" ); }
		    } else if( ch == 0x1823 ) {	if( i == 0 ) { sb.append( "q" ); }
		    } else if( ch == 0x1824 ) {	if( i == 0 ) { sb.append( "v" ); }
		    } else if( ch == 0x1825 ) {	if( i == 0 ) { sb.append( "o" ); }
		    } else if( ch == 0x1826 ) {	if( i == 0 ) { sb.append( "u" ); }
		    } else if( ch == 0x1827 ) {	if( i == 0 ) { sb.append( "E" ); }
		    } else if( ch == 0x1828 ) {	sb.append( "n" );
		    } else if( ch == 0x1829 ) {	sb.append( "N" );
		    } else if( ch == 0x182A ) {	sb.append( "b" );
		    } else if( ch == 0x182B ) {	sb.append( "p" );
		    } else if( ch == 0x182C ) {	sb.append( "h" );
		    } else if( ch == 0x182D ) {	sb.append( "g" );
		    } else if( ch == 0x182E ) {	sb.append( "m" );
		    } else if( ch == 0x182F ) {	sb.append( "l" );
		    } else if( ch == 0x1830 ) {	sb.append( "s" );
		    } else if( ch == 0x1831 ) {	sb.append( "x" );
		    } else if( ch == 0x1832 ) {	sb.append( "t" );
		    } else if( ch == 0x1833 ) {	sb.append( "d" );
		    } else if( ch == 0x1834 ) {	sb.append( "c" );
		    } else if( ch == 0x1835 ) {	sb.append( "j" );
		    } else if( ch == 0x1836 ) {	sb.append( "y" );
		    } else if( ch == 0x1837 ) {	sb.append( "r" );
		    } else if( ch == 0x1838 ) {	sb.append( "w" );
		    } else if( ch == 0x1839 ) {	sb.append( "f" );
		    } else if( ch == 0x183A ) {	sb.append( "k" );
		    } else if( ch == 0x183B ) {	sb.append( "K" );
		    } else if( ch == 0x183C ) {	sb.append( "C" );
		    } else if( ch == 0x183D ) {	sb.append( "z" );
		    } else if( ch == 0x183E ) {	sb.append( "H" );
		    } else if( ch == 0x183F ) {	sb.append( "R" );
		    } else if( ch == 0x1840 ) {	sb.append( "L" );
		    } else if( ch == 0x1841 ) {	sb.append( "Z" );
		    } else if( ch == 0x1842 ) {	sb.append( "Q" );
		    }
			i++;
		}

		return sb.toString();
	}

	private static String toLowerCase( String word ) {
		CharacterIterator it = new StringCharacterIterator(word);
		StringBuilder sb = new StringBuilder();
		for (char ch=it.first(); ch != CharacterIterator.DONE; ch=it.next()) {
			if( 	   ch == 'N' ) { sb.append( "ng" );
		    } else if( ch == 'E' ) { sb.append( "e" );
		    } else if( ch == 'K' ) { sb.append( "k" );
		    } else if( ch == 'C' ) { sb.append( "c" );
		    } else if( ch == 'H' ) { sb.append( "h" );
		    } else if( ch == 'R' ) { sb.append( "r" );
		    } else if( ch == 'L' ) { sb.append( "l" );
		    } else if( ch == 'Z' ) { sb.append( "z" );
		    } else if( ch == 'Q' ) { sb.append( "q" );
		    } else {
		    	sb.append( ch );
		    }
		}

		return sb.toString();
	}

	private static String getTableName( String word ) {
		String tableName = "";

		if( word == null || word.trim().length() <= 0 ) {
			return tableName;
		}

		if( word.charAt(0) == 'a' ) {
			tableName = TABLE_NAME_A;
		} else if( word.charAt(0) == 'e' ) {
			tableName = TABLE_NAME_E;
		} else if( word.charAt(0) == 'i' ) {
			tableName = TABLE_NAME_I;
		} else if( word.charAt(0) == 'q' || word.charAt(0) == 'v' ) {
			tableName = TABLE_NAME_V;
		} else if( word.charAt(0) == 'o' || word.charAt(0) == 'u' ) {
			tableName = TABLE_NAME_U;
		} else if( word.charAt(0) == 'n' ) {
			tableName = TABLE_NAME_N;
		} else if( word.charAt(0) == 'b' ) {
			tableName = TABLE_NAME_B;
		} else if( word.charAt(0) == 'h' || word.charAt(0) == 'g' ) {
			tableName = TABLE_NAME_G;
		} else if( word.charAt(0) == 'm' ) {
			tableName = TABLE_NAME_M;
		} else if( word.charAt(0) == 'l' ) {
			tableName = TABLE_NAME_L;
		} else if( word.charAt(0) == 's' || word.charAt(0) == 'x' ) {
			tableName = TABLE_NAME_S;
		} else if( word.charAt(0) == 't' || word.charAt(0) == 'd' ) {
			tableName = TABLE_NAME_D;
		} else if( word.charAt(0) == 'c' || word.charAt(0) == 'j' ) {
			tableName = TABLE_NAME_J;
		} else if( word.charAt(0) == 'y' ) {
			tableName = TABLE_NAME_Y;
		} else {
			tableName = TABLE_NAME_Z;
		}

		return tableName;
	}

	public static void createDB( String dbName ) throws Exception {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		Connection connSqlite = null;
		Statement stmtSqlite = null;
		PreparedStatement pStmtSqlite = null;

		try {
			System.out.println();
			System.out.println( "Create Database." );
			System.out.println( "========================================" );

			File dbFile = new File(dbName);
			if( dbFile.exists() ) {
				dbFile.delete();
			}
			dbFile = null;

			Class.forName("org.sqlite.JDBC");
			connSqlite = DriverManager.getConnection("jdbc:sqlite:" + dbName);
			stmtSqlite = connSqlite.createStatement();

			StringBuilder sbDdl = new StringBuilder();
			System.out.println( "Create table word tables." );
			for (String tableName: TALBE_NAMES) {           
				sbDdl = new StringBuilder();
				System.out.println( tableName );
				sbDdl.append("CREATE TABLE " + tableName + " ( ");
				sbDdl.append("	id			INTEGER PRIMARY KEY,	");
				sbDdl.append("	word		TEXT NOT NULL,			");
				sbDdl.append("	key			TEXT NOT NULL,			");
				sbDdl.append("	key_short	TEXT,					");
				sbDdl.append("	key_other	TEXT,					");
				sbDdl.append("	len			INTEGER NOT NULL,		");
				sbDdl.append("	len_short	INTEGER NOT NULL,		");
				sbDdl.append("	freq		INTEGER NOT NULL,		");
				sbDdl.append("	freq_user	INTEGER NOT NULL		");
				sbDdl.append(") ");
				stmtSqlite.executeUpdate(sbDdl.toString());
//				sbDdl = new StringBuilder();
//				sbDdl.append("CREATE INDEX " + tableName + "_word ON " + tableName + "(word) ");
//				stmtSqlite.executeUpdate(sbDdl.toString());
//				sbDdl = new StringBuilder();
//				sbDdl.append("CREATE INDEX " + tableName + "_key ON " + tableName + "(key) ");
//				stmtSqlite.executeUpdate(sbDdl.toString());
//				sbDdl = new StringBuilder();
//				sbDdl.append("CREATE INDEX " + tableName + "_key_short ON " + tableName + "(key_short) ");
//				stmtSqlite.executeUpdate(sbDdl.toString());
			}

			System.out.println( "Create table association." );
			sbDdl = new StringBuilder();
			sbDdl.append("CREATE TABLE association_first ( ");
			sbDdl.append("	id		INTEGER primary key NOT NULL, ");
			sbDdl.append("	word	TEXT NOT NULL ");
			sbDdl.append(") ");
			stmtSqlite.executeUpdate(sbDdl.toString());

			sbDdl = new StringBuilder();
			sbDdl.append("CREATE TABLE association_next ( ");
			sbDdl.append("	id		INTEGER primary key NOT NULL, ");
			sbDdl.append("	word	TEXT NOT NULL ");
			sbDdl.append(") ");
			stmtSqlite.executeUpdate(sbDdl.toString());

			sbDdl = new StringBuilder();
			sbDdl.append("CREATE TABLE association ( ");
			sbDdl.append("	first_id	INTEGER NOT NULL, ");
			sbDdl.append("	next_id		INTEGER NOT NULL, ");
			sbDdl.append("	freq		INTEGER NOT NULL, ");
			sbDdl.append("	freq_user	INTEGER NOT NULL, ");
			sbDdl.append("	PRIMARY KEY (first_id, next_id) ");
			sbDdl.append(") ");
			stmtSqlite.executeUpdate(sbDdl.toString());

			sbDdl = new StringBuilder();
			sbDdl.append("CREATE INDEX association_first_word ON association_first(word) ");
			stmtSqlite.executeUpdate(sbDdl.toString());
			sbDdl = new StringBuilder();
			sbDdl.append("CREATE INDEX association_next_word ON association_next(word) ");
			stmtSqlite.executeUpdate(sbDdl.toString());

			stmtSqlite.executeUpdate("VACUUM;");
		} finally {
			if (rs != null)
				rs.close();
			if (stmt != null)
				stmt.close();
			if (conn != null)
				conn.close();
			if (stmtSqlite != null)
				stmtSqlite.close();
			if (pStmtSqlite != null)
				pStmtSqlite.close();
			if (connSqlite != null)
				connSqlite.close();
		}
	}

	public final static String TABLE_NAME_A = "word_a";
	public final static String TABLE_NAME_E = "word_e";
	public final static String TABLE_NAME_I = "word_i";
	public final static String TABLE_NAME_V = "word_v";
	public final static String TABLE_NAME_U = "word_u";
	public final static String TABLE_NAME_N = "word_n";
	public final static String TABLE_NAME_B = "word_b";
	public final static String TABLE_NAME_G = "word_g";
	public final static String TABLE_NAME_M = "word_m";
	public final static String TABLE_NAME_L = "word_l";
	public final static String TABLE_NAME_S = "word_s";
	public final static String TABLE_NAME_D = "word_d";
	public final static String TABLE_NAME_J = "word_j";
	public final static String TABLE_NAME_Y = "word_y";
	public final static String TABLE_NAME_Z = "word_z";

	public final static String[] TALBE_NAMES = {
		TABLE_NAME_A,
		TABLE_NAME_E,
		TABLE_NAME_I,
		TABLE_NAME_V,
		TABLE_NAME_U,
		TABLE_NAME_N,
		TABLE_NAME_B,
		TABLE_NAME_G,
		TABLE_NAME_M,
		TABLE_NAME_L,
		TABLE_NAME_S,
		TABLE_NAME_D,
		TABLE_NAME_J,
		TABLE_NAME_Y,
		TABLE_NAME_Z
	};

	@SuppressWarnings("serial")
	public static final Map<String , String> MONGOL_CHARACTER_MAP = new LinkedHashMap<String , String>() {{

		// a
	    // isol
	    put( "\u1820",						"a,1" );
	    put( "\u1820\u180B",				"a,2" );
	    put( "\u1820\u180C",				"a,3" );
	    // init
	    put( "\u1820\u180A",				"a,4" );
	    put( "\u1820\u180B\u180A",			"a,5" );
	    // medi
	    put( "\u180A\u1820\u180A",			"a,6" );
	    put( "\u180A\u1820\u180B\u180A",	"a,7" );
	    // fina
	    put( "\u180A\u1820",				"a,8" );
	    put( "\u180A\u1820\u180B",			"a,9" );

	    // e
		// isol
	    put( "\u1821",						"e,1" );
	    put( "\u1821\u180B",				"e,2" );
	    // init
	    put( "\u1821\u180A",				"e,3" );
	    put( "\u1821\u180B\u180A",			"e,4" );
	    // medi
	    put( "\u180A\u1821\u180A",			"e,5" );
	    // fina
	    put( "\u180A\u1821",				"e,6" );
	    put( "\u180A\u1821\u180B",			"e,7" );

		// i
		// isol
	    put( "\u1822",						"i,1" );
	    put( "\u1822\u180B",				"i,2" );
	    put( "\u1822\u180C",				"i,3" );
	    // init
	    put( "\u1822\u180A",				"i,4" );
	    put( "\u1822\u180B\u180A",			"i,5" );
	    // medi
	    put( "\u180A\u1822\u180A",			"i,6" );
	    put( "\u180A\u1822\u180B\u180A",	"i,7" );
	    put( "\u180A\u1822\u180C\u180A",	"i,8" );
	    put( "\u180A\u1822\u180D\u180A",	"i,9" );
	    // fina
	    put( "\u180A\u1822",				"i,10" );

		// q
		// isol
	    put( "\u1823",						"q,1" );
	    // init
	    put( "\u1823\u180A",				"q,2" );
	    put( "\u1823\u180B\u180A",			"q,3" );
	    // medi
	    put( "\u180A\u1823\u180A",			"q,4" );
	    put( "\u180A\u1823\u180B\u180A",	"q,5" );
	    // fina
	    put( "\u180A\u1823",				"q,6" );
	    put( "\u180A\u1823\u180B",			"q,7" );

		// v
		// isol
	    put( "\u1824",						"v,1" );
	    put( "\u1824\u180B",				"v,2" );
	    put( "\u1824\u180C",				"v,3" );
	    // init
	    put( "\u1824\u180A",				"v,4" );
	    put( "\u1824\u180B\u180A",			"v,5" );
	    // medi
	    put( "\u180A\u1824\u180A",			"v,6" );
	    put( "\u180A\u1824\u180B\u180A",	"v,7" );
	    // fina
	    put( "\u180A\u1824",				"v,8" );
	    put( "\u180A\u1824\u180B",			"v,9" );

		// o
		// isol
	    put( "\u1825",						"o,1" );
	    put( "\u1825\u180B",				"o,2" );
	    put( "\u1825\u180D",				"o,3" );
	    // init
	    put( "\u1825\u180A",				"o,4" );
	    put( "\u1825\u180B\u180A",			"o,5" );
	    // medi
	    put( "\u180A\u1825\u180A",			"o,6" );
	    put( "\u180A\u1825\u180B\u180A",	"o,7" );
	    put( "\u180A\u1825\u180C\u180A",	"o,8" );
	    // fina
	    put( "\u180A\u1825",				"o,9" );
	    put( "\u180A\u1825\u180B",			"o,10" );
	    put( "\u180A\u1825\u180C",			"o,11" );

		// u
		// isol
	    put( "\u1826",						"u,1" );
	    put( "\u1826\u180B",				"u,2" );
	    put( "\u1826\u180C",				"u,3" );
	    put( "\u1826\u180D",				"u,4" );
	    // init
	    put( "\u1826\u180A",				"u,5" );
	    put( "\u1826\u180B\u180A",			"u,6" );
	    // medi
	    put( "\u180A\u1826\u180A",			"u,7" );
	    put( "\u180A\u1826\u180B\u180A",	"u,8" );
	    put( "\u180A\u1826\u180C\u180A",	"u,9" );
	    // fina
	    put( "\u180A\u1826",				"u,10" );
	    put( "\u180A\u1826\u180B",			"u,11" );
	    put( "\u180A\u1826\u180C",			"u,12" );

		// E
		// isol
	    put( "\u1827",						"E,1" );
	    // init
	    put( "\u1827\u180A",				"E,2" );
	    // medi
	    put( "\u180A\u1827\u180A",			"E,3" );
	    // fina
	    put( "\u180A\u1827",				"E,4" );

		// n
		// isol
	    put( "\u1828",						"n,1" );
	    put( "\u1828\u180B",				"n,2" );
	    put( "\u1828\u180D",				"n,3" );
	    // init
	    put( "\u1828\u180A",				"n,4" );
	    put( "\u1828\u180B\u180A",			"n,5" );
	    // medi
	    put( "\u180A\u1828\u180A",			"n,6" );
	    put( "\u180A\u1828\u180B\u180A",	"n,7" );
	    // fina
	    put( "\u180A\u1828",				"n,8" );
	    put( "\u180A\u1828\u180B",			"n,9" );

		// N
		// isol
	    put( "\u1829",						"N,1" );
	    // init
	    put( "\u1829\u180A",				"N,2" );
	    // medi
	    put( "\u180A\u1829\u180A",			"N,3" );
	    // fina
	    put( "\u180A\u1829",				"N,3" );

		// b
		// isol
	    put( "\u182A",						"b,1" );
	    // init
	    put( "\u182A\u180A",				"b,2" );
	    // medi
	    put( "\u180A\u182A\u180A",			"b,3" );
	    // fina
	    put( "\u180A\u182A",				"b,4" );
	    put( "\u180A\u182A\u180B",			"b,5" );

		// p
		// isol
	    put( "\u182B",						"p,1" );
	    // init
	    put( "\u182B\u180A",				"p,2" );
	    // medi
	    put( "\u180A\u182B\u180A",			"p,3" );
	    // fina
	    put( "\u180A\u182B",				"p,4" );

		// h
		// isol
	    put( "\u182C",						"h,1" );
	    put( "\u182C\u180B",				"h,2" );
	    put( "\u182C\u180C",				"h,3" );
	    put( "\u182C\u180D",				"h,4" );
	    put( "\u182C\u180B\u180B",			"h,5" );
	    // init
	    put( "\u182C\u180A",				"h,6" );
	    put( "\u182C\u180B\u180A",			"h,7" );
	    put( "\u182C\u180C\u180A",			"h,8" );
	    put( "\u182C\u180D\u180A",			"h,9" );
	    put( "\u182C\u180B\u180B\u180A",	"h,10" );
	    // medi
	    put( "\u180A\u182C\u180A",				"h,11" );
	    put( "\u180A\u182C\u180B\u180A",		"h,12" );
	    put( "\u180A\u182C\u180C\u180A",		"h,13" );
	    put( "\u180A\u182C\u180D\u180A",		"h,14" );
	    put( "\u180A\u182C\u180B\u180B\u180A",	"h,15" );
	    // fina
	    put( "\u180A\u182C",				"h,16" );
	    put( "\u180A\u182C\u180B",			"h,17" );
	    put( "\u180A\u182C\u180C",			"h,18" );

		// g
		// isol
	    put( "\u182D",						"g,1" );
	    put( "\u182D\u180B",				"g,2" );
	    put( "\u182D\u180C",				"g,3" );
	    put( "\u182D\u180D",				"g,4" );
	    put( "\u182D\u180B\u180B",			"g,5" );
	    // init
	    put( "\u182D\u180A",				"g,6" );
	    put( "\u182D\u180B\u180A",			"g,7" );
	    put( "\u182D\u180C\u180A",			"g,8" );
	    put( "\u182D\u180D\u180A",			"g,9" );
	    put( "\u182D\u180D\u180A",			"g,10" );
	    // medi
	    put( "\u180A\u182D\u180A",				"g,11" );
	    put( "\u180A\u182D\u180B\u180A",		"g,12" );
	    put( "\u180A\u182D\u180C\u180A",		"g,13" );
	    put( "\u180A\u182D\u180D\u180A",		"g,14" );
	    put( "\u180A\u182D\u180B\u180B\u180A",	"g,15" );
	    // fina
	    put( "\u180A\u182D",				"g,16" );
	    put( "\u180A\u182D\u180B",			"g,17" );
	    put( "\u180A\u182D\u180C",			"g,18" );
	    put( "\u180A\u182D\u180D",			"g,19" );

		// m
		// isol
	    put( "\u182E",						"m,1" );
	    put( "\u182E\u180D",				"m,2" );
	    // init
	    put( "\u182E\u180A",				"m,3" );
	    // medi
	    put( "\u180A\u182E\u180A",			"m,4" );
	    // fina
	    put( "\u180A\u182E",				"m,5" );

		// l
		// isol
	    put( "\u182F",						"l,1" );
	    put( "\u182F\u180D",				"l,2" );
	    // init
	    put( "\u182F\u180A",				"l,3" );
	    // medi
	    put( "\u180A\u182F\u180A",			"l,4" );
	    // fina
	    put( "\u180A\u182F",				"l,5" );

		// s
		// isol
	    put( "\u1830",						"s,1" );
	    // init
	    put( "\u1830\u180A",				"s,2" );
	    // medi
	    put( "\u180A\u1830\u180A",			"s,3" );
	    // fina
	    put( "\u180A\u1830",				"s,4" );
	    put( "\u180A\u1830\u180B",			"s,5" );
//	    put( "\u180A\u1830\u180C",			"s,6" );

		// x
		// isol
	    put( "\u1831",						"x,1" );
	    put( "\u1831\u180B",				"x,2" );
	    put( "\u1831\u180D",				"x,3" );
	    // init
	    put( "\u1831\u180A",				"x,4" );
	    put( "\u1831\u180B\u180A",			"x,5" );
	    // medi
	    put( "\u180A\u1831\u180A",			"x,6" );
	    put( "\u180A\u1831\u180B\u180A",	"x,7" );
	    // fina
	    put( "\u180A\u1831",				"x,8" );

		// t
		// isol
	    put( "\u1832",						"t,1" );
	    put( "\u1832\u180B",				"t,2" );
	    // init
	    put( "\u1832\u180A",				"t,3" );
	    // medi
	    put( "\u180A\u1832\u180A",			"t,4" );
	    put( "\u180A\u1832\u180B\u180A",	"t,5" );
	    // fina
	    put( "\u180A\u1832",				"t,6" );

		// d
		// isol
	    put( "\u1833",						"d,1" );
	    put( "\u1833\u180B",				"d,2" );
	    // init
	    put( "\u1833\u180A",				"d,3" );
	    put( "\u1833\u180B\u180A",			"d,4" );
	    // medi
	    put( "\u180A\u1833\u180A",			"d,5" );
	    put( "\u180A\u1833\u180B\u180A",	"d,6" );
	    // fina
	    put( "\u180A\u1833",				"d,7" );
	    put( "\u180A\u1833\u180B",			"d,8" );

		// c
		// isol
	    put( "\u1834",						"c,1" );
	    // init
	    put( "\u1834\u180A",				"c,2" );
	    // medi
	    put( "\u180A\u1834\u180A",			"c,3" );
	    // fina
	    put( "\u180A\u1834",				"c,4" );

		// j
		// isol
	    put( "\u1835",						"j,1" );
	    put( "\u1835\u180B",				"j,2" );
	    // init
	    put( "\u1835\u180A",				"j,3" );
	    // medi
	    put( "\u180A\u1835\u180A",			"j,4" );
	    // fina
	    put( "\u180A\u1835",				"j,5" );
	    put( "\u180A\u1835\u180B",			"j,6" );

		// y
		// isol
	    put( "\u1836",						"y,1" );
	    put( "\u1836\u180B",				"y,2" );
	    // init
	    put( "\u1836\u180A",				"y,3" );
	    put( "\u1836\u180B\u180A",			"y,4" );
	    // medi
	    put( "\u180A\u1836\u180A",			"y,5" );
	    put( "\u180A\u1836\u180B\u180A",	"y,6" );
	    put( "\u180A\u1836\u180C\u180A",	"y,7" );
	    // fina
	    put( "\u180A\u1836",				"y,8" );

		// r
		// isol
	    put( "\u1837",						"r,1" );
	    // init
	    put( "\u1837\u180A",				"r,2" );
	    // medi
	    put( "\u180A\u1837\u180A",			"r,3" );
	    // fina
	    put( "\u180A\u1837",				"r,4" );

		// w
		// isol
	    put( "\u1838",						"w,1" );
	    // init
	    put( "\u1838\u180A",				"w,2" );
	    // medi
	    put( "\u180A\u1838\u180A",			"w,3" );
	    put( "\u180A\u1838\u180B\u180A",	"w,4" );
	    // fina
	    put( "\u180A\u1838",				"w,5" );
	    put( "\u180A\u1838\u180B",			"w,6" );

		// f
		// isol
	    put( "\u1839",						"f,1" );
	    // init
	    put( "\u1839\u180A",				"f,2" );
	    // medi
	    put( "\u180A\u1839\u180A",			"f,3" );
	    // fina
	    put( "\u180A\u1839",				"f,4" );

		// k
		// isol
	    put( "\u183A",						"k,1" );
	    // init
	    put( "\u183A\u180A",				"k,2" );
	    // medi
	    put( "\u180A\u183A\u180A",			"k,3" );
	    // fina
	    put( "\u180A\u183A",				"k,4" );

		// K
		// isol
	    put( "\u183B",						"K,1" );
	    // init
	    put( "\u183B\u180A",				"K,2" );
	    // medi
	    put( "\u180A\u183B\u180A",			"K,3" );
	    // fina
	    put( "\u180A\u183B",				"K,4" );

		// C
		// isol
	    put( "\u183C",						"C,1" );
	    put( "\u183C\u180D",				"C,2" );
	    // init
	    put( "\u183C\u180A",				"C,3" );
	    // medi
	    put( "\u180A\u183C\u180A",			"C,4" );
	    // fina
	    put( "\u180A\u183C",				"C,5" );

		// z
		// isol
	    put( "\u183D",						"z,1" );
	    put( "\u183D\u180D",				"z,2" );
	    // init
	    put( "\u183D\u180A",				"z,3" );
	    // medi
	    put( "\u180A\u183D\u180A",			"z,4" );
	    // fina
	    put( "\u180A\u183D",				"z,5" );

		// H
		// isol
	    put( "\u183E",						"H,1" );
	    // init
	    put( "\u183E\u180A",				"H,2" );
	    // medi
	    put( "\u180A\u183E\u180A",			"H,3" );
	    // fina
	    put( "\u180A\u183E",				"H,4" );

		// R
		// isol
	    put( "\u183F",						"R,1" );
	    put( "\u183F\u180D",				"R,2" );
	    // init
	    put( "\u183F\u180A",				"R,3" );
	    // medi
	    put( "\u180A\u183F\u180A",			"R,4" );
	    // fina
	    put( "\u180A\u183F",				"R,5" );

		// L
		// isol
	    put( "\u1840",						"L,1" );
	    // init
	    put( "\u1840\u180A",				"L,2" );
	    // medi
	    put( "\u180A\u1840\u180A",			"L,3" );
	    // fina
	    put( "\u180A\u1840",				"L,4" );

		// Z
		// isol
	    put( "\u1841",						"Z,1" );
	    // init
	    put( "\u1841\u180A",				"Z,2" );
//	    // medi
//	    put( "\u180A\u1841\u180A",			"Z,3" );
//	    // fina
//	    put( "\u180A\u1841",				"Z,4" );

		// Q
		// isol
	    put( "\u1842",						"Q,1" );
	    // init
	    put( "\u1842\u180A",				"Q,2" );
//	    // medi
//	    put( "\u180A\u1842\u180A",			"Q,3" );
//	    // fina
//	    put( "\u180A\u1842",				"Q,4" );

	}};

	@SuppressWarnings("serial")
	public static final Map<String , String> CAGAN_TQLVGAI_MAP = new LinkedHashMap<String , String>() {{
	    // n
		// na
	    put( "ᠨᠠ",	"na" );
	    put( "ᠨᠡ",	"ne" );
	    put( "ᠨᠢ",	"ni" );
	    put( "ᠨᠣ",	"nq" );
	    put( "ᠨᠣ᠌",	"nq" );
	    put( "ᠨᠤ",	"nv" );
	    put( "ᠨᠤ᠌",	"nv" );
	    put( "ᠨᠥ",	"no" );
	    put( "ᠨᠦ᠌",	"no" );
	    put( "ᠨᠦ᠍",	"no" );
	    put( "ᠨᠦ",	"nu" );
	    put( "ᠨᠦ᠌",	"nu" );
	    put( "ᠨᠦ᠍",	"nu" );
	    put( "ᠨᠧ",	"nE" );

	    // b
	    put( "ᠪᠠ",	"ba" );
	    put( "ᠪᠡ",	"be" );
	    put( "ᠪᠢ",	"bi" );
	    put( "ᠪᠣ",	"bq" );
	    put( "ᠪᠤ",	"bv" );
	    put( "ᠪᠥ",	"bo" );
	    put( "ᠪᠦ᠌",	"bo" );
	    put( "ᠪᠦ",	"bu" );
	    put( "ᠪᠦ᠌",	"bu" );
	    put( "ᠪᠧ",	"bE" );

	    // p
	    put( "ᠫᠠ",	"pa" );
	    put( "ᠫᠡ",	"pe" );
	    put( "ᠫᠢ",	"pi" );
	    put( "ᠫᠣ",	"pq" );
	    put( "ᠫᠤ",	"pv" );
	    put( "ᠫᠥ",	"po" );
	    put( "ᠫᠥ᠌",	"po" );
	    put( "ᠫᠦ",	"pu" );
	    put( "ᠫᠦ᠌",	"pu" );
	    put( "ᠫᠧ",	"pE" );

	    // h
	    put( "ᠬᠠ",	"ha" );
	    put( "ᠬᠡ",	"he" );
	    put( "ᠬᠢ",	"hi" );
	    put( "ᠬᠣ",	"hq" );
	    put( "ᠬᠣ᠌",	"hq" );
	    put( "ᠬᠤ",	"hv" );
	    put( "ᠬᠤ᠌",	"hv" );
	    put( "ᠬᠥ",	"ho" );
	    put( "ᠬᠦ᠌",	"ho" );
	    put( "ᠬᠦ",	"hu" );
	    put( "ᠬᠦ᠌",	"hu" );
	    put( "ᠬᠧ",	"hE" );

	    // g
	    put( "ᠭᠠ",	"ga" );
	    put( "ᠭᠡ",	"ge" );
	    put( "ᠭᠢ",	"gi" );
	    put( "ᠭᠣ",	"gq" );
	    put( "ᠭᠣ᠌",	"gq" );
	    put( "ᠭᠤ",	"gv" );
	    put( "ᠭᠤ᠌",	"gv" );
	    put( "ᠭᠥ",	"go" );
	    put( "ᠭᠦ᠌",	"go" );
	    put( "ᠭᠦ",	"gu" );
	    put( "ᠭᠦ᠌",	"gu" );
	    put( "ᠭᠧ",	"gE" );

	    // m
	    put( "ᠮᠠ",	"ma" );
	    put( "ᠮᠡ",	"me" );
	    put( "ᠮᠢ",	"mi" );
	    put( "ᠮᠣ",	"mq" );
	    put( "ᠮᠣ᠌",	"mq" );
	    put( "ᠮᠤ",	"mv" );
	    put( "ᠮᠤ᠌",	"mv" );
	    put( "ᠮᠥ",	"mo" );
	    put( "ᠮᠦ᠌",	"mo" );
	    put( "ᠮᠦ᠍",	"mo" );
	    put( "ᠮᠦ",	"mu" );
	    put( "ᠮᠦ᠌",	"mu" );
	    put( "ᠮᠦ᠍",	"mu" );
	    put( "ᠮᠧ",	"mE" );

	    // l
	    put( "ᠯᠠ",	"la" );
	    put( "ᠯᠡ",	"le" );
	    put( "ᠯᠢ",	"li" );
	    put( "ᠯᠣ",	"lq" );
	    put( "ᠯᠣ᠌",	"lq" );
	    put( "ᠯᠤ",	"lv" );
	    put( "ᠯᠤ᠌",	"lv" );
	    put( "ᠯᠥ",	"lo" );
	    put( "ᠯᠦ᠌",	"lo" );
	    put( "ᠯᠦ᠍",	"lo" );
	    put( "ᠯᠦ",	"lu" );
	    put( "ᠯᠦ᠌",	"lu" );
	    put( "ᠯᠦ᠍",	"lu" );
	    put( "ᠯᠧ",	"lE" );

	    // s
	    put( "ᠰᠠ",	"sa" );
	    put( "ᠰᠡ",	"se" );
	    put( "ᠰᠢ",	"si" );
	    put( "ᠰᠣ",	"sq" );
	    put( "ᠰᠣ᠌",	"sq" );
	    put( "ᠰᠤ",	"sv" );
	    put( "ᠰᠤ᠌",	"sv" );
	    put( "ᠰᠥ",	"so" );
	    put( "ᠰᠦ᠌",	"so" );
	    put( "ᠰᠦ᠍",	"so" );
	    put( "ᠰᠦ",	"su" );
	    put( "ᠰᠦ᠌",	"su" );
	    put( "ᠰᠦ᠍",	"su" );
	    put( "ᠰᠧ",	"sE" );

	    // sh
	    put( "ᠱᠠ",	"xa" );
	    put( "ᠱᠡ",	"xe" );
	    put( "ᠱᠢ",	"xi" );
	    put( "ᠱᠣ",	"xq" );
	    put( "ᠱᠣ᠌",	"xq" );
	    put( "ᠱᠤ",	"xv" );
	    put( "ᠱᠤ᠌",	"xv" );
	    put( "ᠱᠥ",	"xo" );
	    put( "ᠱᠦ᠌",	"xo" );
	    put( "ᠱᠦ᠍",	"xo" );
	    put( "ᠱᠦ",	"xu" );
	    put( "ᠱᠦ᠌",	"xu" );
	    put( "ᠱᠦ᠍",	"xu" );
	    put( "ᠱᠧ",	"xE" );

	    // t
	    put( "ᠲᠠ",	"ta" );
	    put( "ᠲᠡ",	"te" );
	    put( "ᠲᠢ",	"ti" );
	    put( "ᠲᠣ",	"tq" );
	    put( "ᠲᠣ᠌",	"tq" );
	    put( "ᠲᠤ",	"tv" );
	    put( "ᠲᠤ᠌",	"tv" );
	    put( "ᠲᠥ",	"to" );
	    put( "ᠲᠦ᠌",	"to" );
	    put( "ᠲᠦ᠍",	"to" );
	    put( "ᠲᠦ",	"tu" );
	    put( "ᠲᠦ᠌",	"tu" );
	    put( "ᠲᠦ᠍",	"tu" );
	    put( "ᠲᠧ",	"tE" );

	    // d
	    put( "ᠳᠠ",	"da" );
	    put( "ᠳᠡ",	"de" );
	    put( "ᠳᠢ",	"di" );
	    put( "ᠳᠣ",	"dq" );
	    put( "ᠳᠣ᠌",	"dq" );
	    put( "ᠳᠤ",	"dv" );
	    put( "ᠳᠤ᠌",	"dv" );
	    put( "ᠳᠥ",	"do" );
	    put( "ᠳᠦ᠌",	"do" );
	    put( "ᠳᠦ᠍",	"do" );
	    put( "ᠳᠦ",	"du" );
	    put( "ᠳᠦ᠌",	"du" );
	    put( "ᠳᠦ᠍",	"du" );
	    put( "ᠳᠧ",	"dE" );

	    // c
	    put( "ᠴᠠ",	"ca" );
	    put( "ᠴᠡ",	"ce" );
	    put( "ᠴᠢ",	"ci" );
	    put( "ᠴᠣ",	"cq" );
	    put( "ᠴᠣ᠌",	"cq" );
	    put( "ᠴᠤ",	"cv" );
	    put( "ᠴᠤ᠌",	"cv" );
	    put( "ᠴᠥ",	"co" );
	    put( "ᠴᠦ᠌",	"co" );
	    put( "ᠴᠦ᠍",	"co" );
	    put( "ᠴᠦ",	"cu" );
	    put( "ᠴᠦ᠌",	"cu" );
	    put( "ᠴᠦ᠍",	"cu" );
	    put( "ᠴᠧ",	"cE" );

	    // j
	    put( "ᠵᠠ",	"ja" );
	    put( "ᠵᠡ",	"je" );
	    put( "ᠵᠢ",	"ji" );
	    put( "ᠵᠣ",	"jq" );
	    put( "ᠵᠣ᠌",	"jq" );
	    put( "ᠵᠤ",	"jv" );
	    put( "ᠵᠤ᠌",	"jv" );
	    put( "ᠵᠥ",	"jo" );
	    put( "ᠵᠦ᠌",	"jo" );
	    put( "ᠵᠦ᠍",	"jo" );
	    put( "ᠵᠦ",	"ju" );
	    put( "ᠵᠦ᠌",	"ju" );
	    put( "ᠵᠦ᠍",	"ju" );
	    put( "ᠵᠧ",	"jE" );

	    // y
	    put( "ᠶᠠ",	"ya" );
	    put( "ᠶᠡ",	"ye" );
	    put( "ᠶᠢ",	"yi" );
	    put( "ᠶᠣ",	"yq" );
	    put( "ᠶᠣ᠌",	"yq" );
	    put( "ᠶᠤ",	"yv" );
	    put( "ᠶᠤ᠌",	"yv" );
	    put( "ᠶᠥ",	"yo" );
	    put( "ᠶᠦ᠌",	"yo" );
	    put( "ᠶᠦ᠍",	"yo" );
	    put( "ᠶᠦ",	"yu" );
	    put( "ᠶᠦ᠌",	"yu" );
	    put( "ᠶᠦ᠍",	"yu" );
	    put( "ᠶᠧ",	"yE" );

	    // r
	    put( "ᠷᠠ",	"ra" );
	    put( "ᠷᠡ",	"re" );
	    put( "ᠷᠢ",	"ri" );
	    put( "ᠷᠣ",	"rq" );
	    put( "ᠷᠣ᠌",	"rq" );
	    put( "ᠷᠤ",	"rv" );
	    put( "ᠷᠤ᠌",	"rv" );
	    put( "ᠷᠥ",	"ro" );
	    put( "ᠷᠦ᠌",	"ro" );
	    put( "ᠷᠦ᠍",	"ro" );
	    put( "ᠷᠦ",	"ru" );
	    put( "ᠷᠦ᠌",	"ru" );
	    put( "ᠷᠦ᠍",	"ru" );
	    put( "ᠷᠧ",	"rE" );

	    // w
	    put( "ᠸᠠ",	"wa" );
	    put( "ᠸᠡ",	"we" );
	    put( "ᠸᠢ",	"wi" );
	    put( "ᠸᠣ",	"wq" );
	    put( "ᠸᠣ᠌",	"wq" );
	    put( "ᠸᠤ",	"wv" );
	    put( "ᠸᠤ᠌",	"wv" );
	    put( "ᠸᠥ",	"wo" );
	    put( "ᠸᠦ᠌",	"wo" );
	    put( "ᠸᠦ᠍",	"wo" );
	    put( "ᠸᠦ",	"wu" );
	    put( "ᠸᠦ᠌",	"wu" );
	    put( "ᠸᠦ᠍",	"wu" );
	    put( "ᠸᠧ",	"wE" );

	    // f
	    put( "ᠹᠠ",	"fa" );
	    put( "ᠹᠡ",	"fe" );
	    put( "ᠹᠢ",	"fi" );
	    put( "ᠹᠣ",	"fq" );
	    put( "ᠹᠤ",	"fv" );
	    put( "ᠹᠥ",	"fo" );
	    put( "ᠹᠦ᠌",	"fo" );
	    put( "ᠹᠦ",	"fu" );
	    put( "ᠹᠦ᠌",	"fu" );
	    put( "ᠹᠧ",	"fE" );

	    // k
	    put( "ᠺᠠ",	"ka" );
	    put( "ᠺᠡ",	"ke" );
	    put( "ᠺᠢ",	"ki" );
	    put( "ᠺᠣ",	"kq" );
	    put( "ᠺᠤ",	"kv" );
	    put( "ᠺᠥ",	"ko" );
	    put( "ᠺᠦ᠌",	"ko" );
	    put( "ᠺᠦ",	"ku" );
	    put( "ᠺᠦ᠌",	"ku" );
	    put( "ᠺᠧ",	"kE" );

	    // K
	    put( "ᠻᠠ",	"Ka" );
	    put( "ᠻᠡ",	"Ke" );
	    put( "ᠻᠢ",	"Ki" );
	    put( "ᠻᠣ",	"Kq" );
	    put( "ᠻᠤ",	"Kv" );
	    put( "ᠻᠥ",	"Ko" );
	    put( "ᠻᠦ᠌",	"Ko" );
	    put( "ᠻᠦ",	"Ku" );
	    put( "ᠻᠦ᠌",	"Ku" );
	    put( "ᠻᠧ",	"KE" );

	    // C
	    put( "ᠼᠠ",	"Ca" );
	    put( "ᠼᠡ",	"Ce" );
	    put( "ᠼᠢ",	"Ci" );
	    put( "ᠼᠣ",	"Cq" );
	    put( "ᠼᠣ᠌",	"Cq" );
	    put( "ᠼᠤ",	"Cv" );
	    put( "ᠼᠤ᠌",	"Cv" );
	    put( "ᠼᠥ",	"Co" );
	    put( "ᠼᠦ᠌",	"Co" );
	    put( "ᠼᠦ᠍",	"Co" );
	    put( "ᠼᠦ",	"Cu" );
	    put( "ᠼᠦ᠌",	"Cu" );
	    put( "ᠼᠦ᠍",	"Cu" );
	    put( "ᠼᠧ",	"CE" );

	    // z
	    put( "ᠽᠠ",	"za" );
	    put( "ᠽᠡ",	"ze" );
	    put( "ᠽᠢ",	"zi" );
	    put( "ᠽᠣ",	"zq" );
	    put( "ᠽᠣ᠌",	"zq" );
	    put( "ᠽᠤ",	"zv" );
	    put( "ᠽᠤ᠌",	"zv" );
	    put( "ᠽᠥ",	"zo" );
	    put( "ᠽᠦ᠌",	"zo" );
	    put( "ᠽᠦ᠍",	"zo" );
	    put( "ᠽᠦ",	"zu" );
	    put( "ᠽᠦ᠌",	"zu" );
	    put( "ᠽᠦ᠍",	"zu" );
	    put( "ᠽᠧ",	"zE" );

	    // H
	    put( "ᠾᠠ",	"Ha" );
	    put( "ᠾᠡ",	"He" );
	    put( "ᠾᠢ",	"Hi" );
	    put( "ᠾᠣ",	"Hq" );
	    put( "ᠾᠣ᠌",	"Hq" );
	    put( "ᠾᠤ",	"Hv" );
	    put( "ᠾᠤ᠌",	"Hv" );
	    put( "ᠾᠥ",	"Ho" );
	    put( "ᠾᠦ᠌",	"Ho" );
	    put( "ᠾᠦ᠍",	"Ho" );
	    put( "ᠾᠦ",	"Hu" );
	    put( "ᠾᠦ᠌",	"Hu" );
	    put( "ᠾᠦ᠍",	"Hu" );
	    put( "ᠾᠧ",	"HE" );

	    // R
	    put( "ᠿᠠ",	"Ra" );
	    put( "ᠿᠡ",	"Re" );
	    put( "ᠿᠢ",	"Ri" );
	    put( "ᠿᠣ",	"Rq" );
	    put( "ᠿᠣ᠌",	"Rq" );
	    put( "ᠿᠤ",	"Rv" );
	    put( "ᠿᠤ᠌",	"Rv" );
	    put( "ᠿᠥ",	"Ro" );
	    put( "ᠿᠦ᠌",	"Ro" );
	    put( "ᠿᠦ᠍",	"Ro" );
	    put( "ᠿᠦ",	"Ru" );
	    put( "ᠿᠦ᠌",	"Ru" );
	    put( "ᠿᠦ᠍",	"Ru" );
	    put( "ᠿᠧ",	"RE" );

	    // L
	    put( "ᡀᠠ",	"La" );
	    put( "ᡀᠡ",	"Le" );
	    put( "ᡀᠢ",	"Li" );
	    put( "ᡀᠣ",	"Lq" );
	    put( "ᡀᠣ᠌",	"Lq" );
	    put( "ᡀᠤ",	"Lv" );
	    put( "ᡀᠤ᠌",	"Lv" );
	    put( "ᡀᠥ",	"Lo" );
	    put( "ᡀᠦ᠌",	"Lo" );
	    put( "ᡀᠦ᠍",	"Lo" );
	    put( "ᡀᠦ",	"Lu" );
	    put( "ᡀᠦ᠌",	"Lu" );
	    put( "ᡀᠦ᠍",	"Lu" );
	    put( "ᡀᠧ",	"LE" );

	    // Z
	    put( "ᡁᠢ",	"Zi" );
		// Q
	    put( "ᡂᠢ",	"Qi" );
	}};

	@SuppressWarnings("serial")
	public static final Map<String , String> PINYIN_MAP = new LinkedHashMap<String , String>() {{
		put( "ᠠ", "a" );
		put( "ᠠᠢ", "ai" );
		put( "ᠠᠨ", "an" );
		put( "ᠠᠩ", "ang" );
		put( "ᠣᠣ", "ao" );
		put( "ᠪᠠ", "ba" );
		put( "ᠪᠠᠢ", "bai" );
		put( "ᠪᠠᠨ", "ban" );
		put( "ᠪᠠᠩ", "bang" );
		put( "ᠪᠣᠣ", "bao" );
		put( "ᠪᠡ", "be" );
		put( "ᠪᠧᠢ", "bei" );
		put( "ᠪᠧᠨ", "ben" );
		put( "ᠪᠧᠩ", "beng" );
		put( "ᠪᠢ", "bi" );
		put( "ᠪᠢᠶᠠᠨ", "bian" );
		put( "ᠪᠢᠶᠣᠣ", "biao" );
		put( "ᠪᠢᠶᠧ", "bie" );
		put( "ᠪᠢᠨ", "bin" );
		put( "ᠪᠢᠩ", "bing" );
		put( "ᠪᠥᠸᠧ", "bo" );
		put( "ᠪᠦ", "bu" );
		put( "ᠼᠠ", "ca" );
		put( "ᠼᠠᠢ", "cai" );
		put( "ᠼᠠᠨ", "can" );
		put( "ᠼᠠᠩ", "cang" );
		put( "ᠼᠣᠣ", "cao" );
		put( "ᠼᠧ", "ce" );
		put( "ᠼᠧᠨ", "cen" );
		put( "ᠼᠧᠩ", "ceng" );
		put( "ᠴᠠ", "cha" );
		put( "ᠴᠠᠢ", "chai" );
		put( "ᠴᠠᠨ", "chan" );
		put( "ᠴᠠᠩ", "chang" );
		put( "ᠴᠣᠣ", "chao" );
		put( "ᠴᠧ", "che" );
		put( "ᠴᠧᠨ", "chen" );
		put( "ᠴᠧᠩ", "cheng" );
		put( "ᡂᠢ", "chi" );
		put( "ᠴᠦᠩ", "chong" );
		put( "ᠼᠧᠦ", "chou" );
		put( "ᠴᠦ᠍", "chu" );
		put( "ᠴᠤᠸᠠ", "chua" );
		put( "ᠴᠤᠸᠠᠢ", "chuai" );
		put( "ᠴᠤᠸᠠᠨ", "chuan" );
		put( "ᠴᠤᠸᠠᠩ", "chuang" );
		put( "ᠴᠦᠢ", "chui" );
		put( "ᠴᠦᠨ", "chun" );
		put( "ᠴᠦᠸᠧ", "chuo" );
		put( "ᠼᠢ", "ci" );
		put( "ᠼᠦᠩ", "cong" );
		put( "ᠼᠧᠦ", "cou" );
		put( "ᠼᠦ", "cu" );
		put( "ᠼᠤᠸᠠᠨ", "cuan" );
		put( "ᠼᠦᠢ", "cui" );
		put( "ᠼᠦᠨ", "cun" );
		put( "ᠼᠦᠸᠧ", "cuo" );
		put( "ᠳ᠋ᠠ", "da" );
		put( "ᠳ᠋ᠠᠢ", "dai" );
		put( "ᠳ᠋ᠠᠨ", "dan" );
		put( "ᠳ᠋ᠠᠩ", "dang" );
		put( "ᠳ᠋ᠣᠣ", "dao" );
		put( "ᠳᠧ", "de" );
		put( "ᠳ᠋ᠧᠢ", "dei" );
		put( "ᠳ᠋ᠧᠨ", "den" );
		put( "ᠳ᠋ᠧᠩ", "deng" );
		put( "ᠳᠢ", "di" );
		put( "ᠳ᠋ᠢᠶᠠ", "dia" );
		put( "ᠳ᠋ᠢᠶᠠᠨ", "dian" );
		put( "ᠳ᠋ᠢᠶᠣᠣ", "diao" );
		put( "ᠳ᠋ᠢᠶᠧ", "die" );
		put( "ᠳ᠋ᠢᠩ", "ding" );
		put( "ᠳ᠋ᠢᠦ", "diu" );
		put( "ᠳ᠋ᠦᠩ", "dong" );
		put( "ᠳ᠋ᠧᠦ", "dou" );
		put( "ᠳᠦ᠍", "du" );
		put( "ᠳ᠋ᠤᠸᠠᠨ", "duan" );
		put( "ᠳ᠋ᠦᠢ", "dui" );
		put( "ᠳ᠋ᠦᠨ", "dun" );
		put( "ᠳ᠋ᠦᠸᠧ", "duo" );
		put( "ᠧ", "e" );
		put( "ᠧᠢ", "ei" );
		put( "ᠧᠨ", "en" );
		put( "ᠧᠩ", "eng" );
		put( "ᠡᠯ", "er" );
		put( "ᠹᠠ", "fa" );
		put( "ᠹᠠᠨ", "fan" );
		put( "ᠹᠠᠩ", "fang" );
		put( "ᠹᠧᠢ", "fei" );
		put( "ᠹᠧᠨ", "fen" );
		put( "ᠹᠧᠩ", "feng" );
		put( "ᠹᠢᠶᠣᠣ", "fiao" );
		put( "ᠹᠦᠸᠧ", "fo" );
		put( "ᠹᠧᠦ", "fou" );
		put( "ᠹᠦ", "fu" );
		put( "ᠭᠠ", "ga" );
		put( "ᠭᠠᠢ", "gai" );
		put( "ᠭᠠᠨ", "gan" );
		put( "ᠭᠠᠩ", "gang" );
		put( "ᠭᠣᠣ", "gao" );
		put( "ᠭᠧ", "ge" );
		put( "ᠭᠧᠢ", "gei" );
		put( "ᠭᠧᠨ", "gen" );
		put( "ᠭᠧᠩ", "geng" );
		put( "ᠭᠦᠩ", "gong" );
		put( "ᠭᠧᠦ", "gou" );
		put( "ᠭᠦ", "gu" );
		put( "ᠭᠤᠸᠠ", "gua" );
		put( "ᠭᠤᠸᠠᠢ", "guai" );
		put( "ᠭᠤᠸᠠᠨ", "guan" );
		put( "ᠭᠤᠸᠠᠩ", "guang" );
		put( "ᠭᠦᠢ", "gui" );
		put( "ᠭᠦᠨ", "gun" );
		put( "ᠭᠦᠸᠧ", "guo" );
		put( "ᠬᠠ", "ha" );
		put( "ᠬᠠᠢ", "hai" );
		put( "ᠬᠠᠨ", "han" );
		put( "ᠬᠠᠩ", "hang" );
		put( "ᠬᠣᠣ", "hao" );
		put( "ᠾᠧ", "he" );
		put( "ᠾᠧᠢ", "hei" );
		put( "ᠾᠧᠨ", "hen" );
		put( "ᠾᠧᠩ", "heng" );
		put( "ᠬᠤᠩ", "hong" );
		put( "ᠾᠧᠦ", "hou" );
		put( "ᠬᠤ", "hu" );
		put( "ᠬᠤᠸᠠ", "hua" );
		put( "ᠬᠤᠸᠠᠢ", "huai" );
		put( "ᠬᠤᠸᠠᠨ", "huan" );
		put( "ᠬᠤᠸᠠᠩ", "huang" );
		put( "ᠬᠤᠢ", "hui" );
		put( "ᠬᠤᠨ", "hun" );
		put( "ᠾᠦᠸᠧ", "huo" );
		put( "ᠢ", "i" );
		put( "ᠵᠢᠢ", "ji" );
		put( "ᠵᠢᠶᠠ", "jia" );
		put( "ᠵᠢᠶᠠᠨ", "jian" );
		put( "ᠵᠢᠶᠠᠩ", "jiang" );
		put( "ᠵᠢᠶᠣᠣ", "jiao" );
		put( "ᠵᠢᠶᠧ", "jie" );
		put( "ᠵᠢᠨ", "jin" );
		put( "ᠵᠢᠩ", "jing" );
		put( "ᠵᠢᠦ᠋ᠩ", "jiong" );
		put( "ᠵᠢᠦ", "jiu" );
		put( "ᠵᠢᠦᠢ", "ju" );
		put( "ᠵᠢᠤᠸᠠᠨ", "juan" );
		put( "ᠵᠢᠤᠸᠠᠢ", "jue" );
		put( "ᠵᠢᠶᠦ᠋ᠨ", "jun" );
		put( "ᠺᠠ", "ka" );
		put( "ᠺᠠᠢ", "kai" );
		put( "ᠺᠠᠨ", "kan" );
		put( "ᠺᠠᠩ", "kang" );
		put( "ᠺᠣᠣ", "kao" );
		put( "ᠺᠧ", "ke" );
		put( "ᠺᠧᠢ", "kei" );
		put( "ᠺᠧᠨ", "ken" );
		put( "ᠺᠧᠩ", "keng" );
		put( "ᠺᠦᠩ", "kong" );
		put( "ᠺᠧᠦ", "kou" );
		put( "ᠺᠦ", "ku" );
		put( "ᠺᠤᠸᠠ", "kua" );
		put( "ᠺᠤᠸᠠᠢ", "kuai" );
		put( "ᠺᠤᠸᠠᠨ", "kuan" );
		put( "ᠺᠤᠸᠠᠩ", "kuang" );
		put( "ᠺᠦᠢ", "kui" );
		put( "ᠺᠦᠨ", "kun" );
		put( "ᠺᠦᠸᠧ", "kuo" );
		put( "ᠯᠠ", "la" );
		put( "ᠯᠠᠢ", "lai" );
		put( "ᠯᠠᠨ", "lan" );
		put( "ᠯᠠᠩ", "lang" );
		put( "ᠯᠣᠣ", "lao" );
		put( "ᠯᠧ", "le" );
		put( "ᠯᠧᠢ", "lei" );
		put( "ᠯᠧᠨ", "len" );
		put( "ᠯᠧᠩ", "leng" );
		put( "ᠯᠢ", "li" );
		put( "ᠯᠢᠶᠠ", "lia" );
		put( "ᠯᠢᠶᠠᠨ", "lian" );
		put( "ᠯᠢᠶᠠᠩ", "liang" );
		put( "ᠯᠢᠶᠣᠣ", "liao" );
		put( "ᠯᠢᠶᠧ", "lie" );
		put( "ᠯᠢᠨ", "lin" );
		put( "ᠯᠢᠩ", "ling" );
		put( "ᠯᠢᠦ", "liu" );
		put( "ᠯᠦᠩ", "long" );
		put( "ᠯᠧᠦ", "lou" );
		put( "ᠯᠦ᠍", "lu" );
		put( "ᠯᠤᠸᠠᠨ", "luan" );
		put( "ᠯᠢᠦᠸᠡᠢ", "lue" );
		put( "ᠯᠦᠨ", "lun" );
		put( "ᠯᠦᠸᠧ", "luo" );
		put( "ᠯᠢᠦᠢ", "lv" );
		put( "ᠮᠠ", "ma" );
		put( "ᠮᠠᠢ", "mai" );
		put( "ᠮᠠᠨ", "man" );
		put( "ᠮᠠᠩ", "mang" );
		put( "ᠮᠣᠣ", "mao" );
		put( "ᠮᠧ", "me" );
		put( "ᠮᠧᠢ", "mei" );
		put( "ᠮᠧᠨ", "men" );
		put( "ᠮᠧᠩ", "meng" );
		put( "ᠮᠢ", "mi" );
		put( "ᠮᠢᠶᠠᠨ", "mian" );
		put( "ᠮᠢᠶᠣᠣ", "miao" );
		put( "ᠮᠢᠶᠧ", "mie" );
		put( "ᠮᠢᠨ", "min" );
		put( "ᠮᠢᠩ", "ming" );
		put( "ᠮᠢᠦ", "miu" );
		put( "ᠮᠦᠸᠧ", "mo" );
		put( "ᠮᠧᠦ", "mou" );
		put( "ᠮᠦ᠍", "mu" );
		put( "ᠨᠠ", "na" );
		put( "ᠨᠠᠢ", "nai" );
		put( "ᠨᠠᠨ", "nan" );
		put( "ᠨᠠᠩ", "nang" );
		put( "ᠨᠣᠣ", "nao" );
		put( "ᠨᠧ", "ne" );
		put( "ᠨᠧᠢ", "nei" );
		put( "ᠨᠧᠨ", "nen" );
		put( "ᠨᠧᠩ", "neng" );
		put( "ᠨᠢ", "ni" );
		put( "ᠨᠢᠶᠠᠨ", "nian" );
		put( "ᠨᠢᠶᠠᠩ", "niang" );
		put( "ᠨᠢᠶᠣᠣ", "niao" );
		put( "ᠨᠢᠶᠧ", "nie" );
		put( "ᠨᠢᠨ", "nin" );
		put( "ᠨᠢᠩ", "ning" );
		put( "ᠨᠢᠦ", "niu" );
		put( "ᠨᠦᠩ", "nong" );
		put( "ᠨᠧᠦ", "nou" );
		put( "ᠨᠦ᠍", "nu" );
		put( "ᠨᠤᠸᠠᠨ", "nuan" );
		put( "ᠨᠢᠦᠸᠡᠢ", "nue" );
		put( "ᠨᠦᠸᠧ", "nuo" );
		put( "ᠨᠢᠦᠢ", "nv" );
		put( "ᠨᠢᠦᠸᠡᠢ", "nve" );
		put( "ᠥᠸᠧ", "o" );
		put( "ᠧᠦ", "ou" );
		put( "ᠫᠠ", "pa" );
		put( "ᠫᠠᠢ", "pai" );
		put( "ᠫᠠᠨ", "pan" );
		put( "ᠫᠠᠩ", "pang" );
		put( "ᠫᠣᠣ", "pao" );
		put( "ᠫᠧᠢ", "pei" );
		put( "ᠫᠧᠨ", "pen" );
		put( "ᠫᠧᠩ", "peng" );
		put( "ᠫᠢ", "pi" );
		put( "ᠫᠢᠶᠠᠨ", "pian" );
		put( "ᠫᠢᠶᠣᠣ", "piao" );
		put( "ᠫᠢᠶᠧ", "pie" );
		put( "ᠫᠢᠨ", "pin" );
		put( "ᠫᠢᠩ", "ping" );
		put( "ᠫᠦᠸᠧ", "po" );
		put( "ᠫᠧᠦ", "pou" );
		put( "ᠫᠦ", "pu" );
		put( "ᠴᠢ", "qi" );
		put( "ᠴᠢᠶᠠ", "qia" );
		put( "ᠴᠢᠶᠠᠨ", "qian" );
		put( "ᠴᠢᠶᠠᠩ", "qiang" );
		put( "ᠴᠢᠶᠣᠣ", "qiao" );
		put( "ᠴᠢᠶᠧ", "qie" );
		put( "ᠴᠢᠨ", "qin" );
		put( "ᠴᠢᠩ", "qing" );
		put( "ᠴᠢᠦ᠋ᠩ", "qiong" );
		put( "ᠴᠢᠦ", "qiu" );
		put( "ᠴᠢᠦᠢ", "qu" );
		put( "ᠴᠢᠤᠸᠠᠨ", "quan" );
		put( "ᠴᠢᠦᠸᠡᠢ", "que" );
		put( "ᠴᠢᠶᠦ᠋ᠨ", "qun" );
		put( "ᠷᠠ", "ra" );
		put( "ᠷᠠᠨ", "ran" );
		put( "ᠷᠠᠩ", "rang" );
		put( "ᠷᠣᠣ", "rao" );
		put( "ᠷᠧ", "re" );
		put( "ᠷᠧᠨ", "ren" );
		put( "ᠷᠧᠩ", "reng" );
		put( "ᠿᠢ", "ri" );
		put( "ᠷᠦᠩ", "rong" );
		put( "ᠷᠧᠦ", "rou" );
		put( "ᠷᠦ᠍", "ru" );
		put( "ᠷᠤᠸᠠ", "rua" );
		put( "ᠷᠤᠸᠠᠨ", "ruan" );
		put( "ᠷᠦᠢ", "rui" );
		put( "ᠷᠦᠨ", "run" );
		put( "ᠷᠦᠸᠧ", "ruo" );
		put( "ᠰᠠ", "sa" );
		put( "ᠰᠠᠢ", "sai" );
		put( "ᠰᠠᠨ", "san" );
		put( "ᠰᠠᠩ", "sang" );
		put( "ᠰᠣᠣ", "sao" );
		put( "ᠰᠧ", "se" );
		put( "ᠰᠧᠢ", "sei" );
		put( "ᠰᠧᠨ", "sen" );
		put( "ᠰᠧᠩ", "seng" );
		put( "ᠱᠠ", "sha" );
		put( "ᠱᠠᠢ", "shai" );
		put( "ᠱᠠᠨ", "shan" );
		put( "ᠱᠠᠩ", "shang" );
		put( "ᠱᠣᠣ", "shao" );
		put( "ᠱᠧ", "she" );
		put( "ᠱᠧᠢ", "shei" );
		put( "ᠱᠧᠨ", "shen" );
		put( "ᠱᠧᠩ", "sheng" );
		put( "ᠱᠢ", "shi" );
		put( "ᠱᠧᠦ", "shou" );
		put( "ᠱᠦ᠍", "shu" );
		put( "ᠱᠤᠸᠠ", "shua" );
		put( "ᠱᠤᠸᠠᠢ", "shuai" );
		put( "ᠱᠤᠸᠠᠨ", "shuan" );
		put( "ᠱᠤᠸᠠᠩ", "shuang" );
		put( "ᠱᠦᠢ", "shui" );
		put( "ᠱᠦᠨ", "shun" );
		put( "ᠱᠦᠸᠧ", "shuo" );
		put( "ᠰᡁᠢ", "si" );
		put( "ᠰᠦᠩ", "song" );
		put( "ᠰᠧᠦ", "sou" );
		put( "ᠰᠦ᠍", "su" );
		put( "ᠰᠤᠸᠠᠨ", "suan" );
		put( "ᠰᠦᠢ", "sui" );
		put( "ᠰᠦᠨ", "sun" );
		put( "ᠰᠦᠸᠧ", "suo" );
		put( "ᠲᠠ", "ta" );
		put( "ᠲᠠᠢ", "tai" );
		put( "ᠲᠠᠨ", "tan" );
		put( "ᠲᠠᠩ", "tang" );
		put( "ᠲᠣᠣ", "tao" );
		put( "ᠲᠧ", "te" );
		put( "ᠲᠧᠢ", "tei" );
		put( "ᠲᠧᠩ", "teng" );
		put( "ᠲᠢ", "ti" );
		put( "ᠲᠢᠶᠠᠨ", "tian" );
		put( "ᠲᠢᠶᠣᠣ", "tiao" );
		put( "ᠲᠢᠶᠧ", "tie" );
		put( "ᠲᠢᠩ", "ting" );
		put( "ᠲᠧᠦ", "tiu" );
		put( "ᠲᠦᠩ", "tong" );
		put( "ᠲᠧᠦ", "tou" );
		put( "ᠲᠦ᠍", "tu" );
		put( "ᠲᠤᠸᠠᠨ", "tuan" );
		put( "ᠲᠦᠢ", "tui" );
		put( "ᠲᠦᠨ", "tun" );
		put( "ᠲᠦᠸᠧ", "tuo" );
		put( "ᠡᠦ", "uu" );
		put( "ᠸᠠ", "wa" );
		put( "ᠸᠠᠢ", "wai" );
		put( "ᠸᠠᠨ", "wan" );
		put( "ᠸᠠᠩ", "wang" );
		put( "ᠸᠧᠢ", "wei" );
		put( "ᠸᠧᠨ", "wen" );
		put( "ᠸᠧᠩ", "weng" );
		put( "ᠸᠧ", "wo" );
		put( "ᠦ᠋", "wu" );
		put( "ᠰᠢ", "xi" );
		put( "ᠱᠢᠶᠠ", "xia" );
		put( "ᠱᠢᠶᠠᠨ", "xian" );
		put( "ᠱᠢᠶᠠᠩ", "xiang" );
		put( "ᠱᠢᠶᠣᠣ", "xiao" );
		put( "ᠱᠢᠶᠧ", "xie" );
		put( "ᠱᠢᠨ", "xin" );
		put( "ᠱᠢᠩ", "xing" );
		put( "ᠱᠢᠶᠦ᠋ᠩ", "xiong" );
		put( "ᠱᠢᠦ", "xiu" );
		put( "ᠱᠢᠦᠢ", "xu" );
		put( "ᠱᠢᠤᠸᠠᠨ", "xuan" );
		put( "ᠱᠢᠦᠸᠡᠢ", "xue" );
		put( "ᠱᠢᠶᠦ᠋ᠨ", "xun" );
		put( "ᠶᠠ", "ya" );
		put( "ᠶᠠᠨ", "yan" );
		put( "ᠶᠠᠩ", "yang" );
		put( "ᠶᠣᠣ", "yao" );
		put( "ᠶᠧ", "ye" );
		put( "ᠶᠧᠨ", "yen" );
		put( "ᠢ", "yi" );
		put( "ᠶᠢᠨ", "yin" );
		put( "ᠶᠢᠩ", "ying" );
		put( "ᠶᠦᠩ", "yong" );
		put( "ᠶᠧᠦ", "you" );
		put( "ᠢᠦᠢ", "yu" );
		put( "ᠶᠤᠸᠠᠨ", "yuan" );
		put( "ᠶᠤᠸᠠᠢ", "yue" );
		put( "ᠶᠦᠨ", "yun" );
		put( "ᠽᠠ", "za" );
		put( "ᠽᠠᠢ", "zai" );
		put( "ᠽᠠᠨ", "zan" );
		put( "ᠽᠠᠩ", "zang" );
		put( "ᠽᠣᠣ", "zao" );
		put( "ᠽᠧ", "ze" );
		put( "ᠽᠧᠢ", "zei" );
		put( "ᠽᠧᠨ", "zen" );
		put( "ᠽᠧᠩ", "zeng" );
		put( "ᠵᠠ", "zha" );
		put( "ᠵᠠᠢ", "zhai" );
		put( "ᠵᠠᠨ", "zhan" );
		put( "ᠵᠠᠩ", "zhang" );
		put( "ᠵᠣᠣ", "zhao" );
		put( "ᠵᠧ", "zhe" );
		put( "ᠵᠧᠢ", "zhei" );
		put( "ᠵᠧᠨ", "zhen" );
		put( "ᠵᠧᠩ", "zheng" );
		put( "ᡁᠢ", "zhi" );
		put( "ᠵᠦᠩ", "zhong" );
		put( "ᠵᠧᠦ", "zhou" );
		put( "ᠵᠦ᠍", "zhu" );
		put( "ᠵᠤᠸᠠ", "zhua" );
		put( "ᠵᠤᠸᠠᠢ", "zhuai" );
		put( "ᠵᠤᠸᠠᠨ", "zhuan" );
		put( "ᠵᠤᠸᠠᠩ", "zhuang" );
		put( "ᠵᠦᠢ", "zhui" );
		put( "ᠵᠦᠨ", "zhun" );
		put( "ᠵᠦᠸᠧ", "zhuo" );
		put( "ᠽᠢ", "zi" );
		put( "ᠽᠦᠩ", "zong" );
		put( "ᠽᠧᠦ", "zou" );
		put( "ᠽᠦ᠍", "zu" );
		put( "ᠽᠤᠸᠠᠨ", "zuan" );
		put( "ᠽᠦᠢ", "zui" );
		put( "ᠽᠦᠨ", "zun" );
		put( "ᠽᠦᠸᠧ", "zuo" );
	}};

	@SuppressWarnings("serial")
	public static final Map<String , String> OTHER_CHARACTER_MAP = new LinkedHashMap<String , String>() {{
		// birga
	    put( "\u1800",						"ᠪᠢᠷᠭ᠎ᠠ" );
		// four dots
//	    put( "\u1801",						"ᠳᠥᠷᠪᠡ" );
	    put( "\u1805",						"ᠳᠥᠷᠪᠡ" );

	    // Mongolian number
	    put( "\u1810",						"ᠨᠢᠭᠡ" );
	    put( "\u1811",						"ᠬᠣᠶᠠᠷ" );
	    put( "\u1812",						"ᠭᠤᠷᠪᠠ" );
	    put( "\u1813",						"ᠳᠥᠷᠪᠡ" );
	    put( "\u1814",						"ᠲᠠᠪᠤ" );
	    put( "\u1815",						"ᠵᠢᠷᠭᠤᠭ᠎ᠠ" );
	    put( "\u1816",						"ᠳᠣᠯᠤᠭ᠎ᠠ" );
	    put( "\u1817",						"ᠨᠠᠢ᠍ᠮᠠ" );
	    put( "\u1818",						"ᠶᠢᠰᠦ" );
	    put( "\u1819",						"ᠠᠷᠪᠠ" );
	}};

}
