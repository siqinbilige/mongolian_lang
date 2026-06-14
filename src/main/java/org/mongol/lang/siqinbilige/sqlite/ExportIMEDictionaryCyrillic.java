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

import org.mongol.lang.siqinbilige.utils.Utils;

public class ExportIMEDictionaryCyrillic {

	public final static String DBFILE = "O:/DelehiIME2021/Setup/edu/db/D0900001.dat";

	public final static int FREQUENCY_LIMIT = 10;
//	public final static int PER_GEROUP_LIMIT = 50;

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
				sql.append( 	"'"	+ values[0] + "', " );
				sql.append( 	"'"	+ values[0] + "', " );
				sql.append( 	"1, " );
				sql.append( 	"1, " );
				sql.append( 	values[1] + ", " );
				sql.append( 	"0" );
				sql.append( "); " );
//			    System.out.println(sql.toString());
				stmtSqlite.executeUpdate( sql.toString() );
			}
			connSqlite.commit();
			System.out.println( MONGOL_CHARACTER_MAP.size() );

			System.out.println("Other characters. ");
			for (Map.Entry<String, String> entry : OTHER_CHARACTER_MAP.entrySet()) {
				if( wordMap.containsKey( entry.getKey() ) ) {
					continue;
				}
				wordMap.put(entry.getKey(), null);

				String key = entry.getValue();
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
				sql.append( 	"'"	+ key + "', " );
				sql.append( 	"'"	+ toKeyShort(key) + "', " );
				sql.append( 	"" + entry.getKey().length() + ", " );
				sql.append( 	"" + key.length() + ", " );
				sql.append( 	"0, " );
				sql.append( 	"0 " );
				sql.append( "); " );
//			    System.out.println(sql.toString());
				stmtSqlite.executeUpdate( sql.toString() );
			}
			connSqlite.commit();
			System.out.println( OTHER_CHARACTER_MAP.size() );

			System.out.println("Cyrillic words. ");
			Map<String,String> mapWord = new HashMap<String,String>();
			Utils.loadMap(mapWord, "O:/download/CyrillicWord.txt");
			int commitCount = 0;
			for (Map.Entry<String, String> entry : mapWord.entrySet()) {
				String word = entry.getKey();
				if( word == null || word.trim().length() <= 0 || word.indexOf(" ") >=0 ) {
					continue;
				}

				if( wordMap.containsKey( word ) ) {
					continue;
				}
				wordMap.put(word, null);

				if( Integer.valueOf( entry.getValue() ) < 2 ) {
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

				StringBuilder sql = new StringBuilder();
				String key = toKey(toLowerCase(word));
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
				sql.append( 	"'"	+ key + "', " );
				sql.append( 	"'"	+ toKeyShort(toLowerCase(word)) + "', " );
				sql.append( 	"" + word.length() + ", " );
				sql.append( 	"" + key.length() + ", " );
				sql.append( 	entry.getValue() + ", " );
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
			System.out.println( mapWord.size() );

			System.out.print( "Insert associations." );
			Map<String,String> mapPhrase = new HashMap<String,String>();
			Utils.loadMap(mapPhrase, "O:/download/CyrillicPhrase.txt");
			commitCount = 0;
			int firstId = 1;
			int nextId  = 1;
			Map<String,Integer> firstMap = new HashMap<String,Integer>();
			Map<String,Integer> nextMap = new HashMap<String,Integer>();
			for (Map.Entry<String, String> pair : mapPhrase.entrySet()) {
				Integer frequency = Integer.valueOf(pair.getValue());
				if( frequency < FREQUENCY_LIMIT )
				{
					continue;
				}

				String [] words = pair.getKey().toString().trim().split("_");
				String word = words[0];
				String wordnext = words[1];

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
			System.out.println( "(" + mapPhrase.size() + ")" );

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

	private static String toLatin( String word ) {
		CharacterIterator it = new StringCharacterIterator(toLowerCase(word));
		StringBuilder sb = new StringBuilder();
		for (char wch=it.first(); wch != CharacterIterator.DONE; wch=it.next()) {
			if (wch == 'а') { sb.append("1"); }
			else if (wch == 'б') { sb.append("2"); }
			else if (wch == 'в') { sb.append("3"); }
			else if (wch == 'г') { sb.append("4"); }
			else if (wch == 'д') { sb.append("5"); }
			else if (wch == 'е') { sb.append("6"); }
			else if (wch == 'ё') { sb.append("7"); }
			else if (wch == 'ж') { sb.append("8"); }
			else if (wch == 'з') { sb.append("9"); }
			else if (wch == 'и') { sb.append("a"); }
			else if (wch == 'й') { sb.append("b"); }
			else if (wch == 'к') { sb.append("c"); }
			else if (wch == 'л') { sb.append("d"); }
			else if (wch == 'м') { sb.append("e"); }
			else if (wch == 'н') { sb.append("f"); }
			else if (wch == 'о') { sb.append("g"); }
			else if (wch == 'ө') { sb.append("h"); }
			else if (wch == 'п') { sb.append("i"); }
			else if (wch == 'р') { sb.append("j"); }
			else if (wch == 'с') { sb.append("k"); }
			else if (wch == 'т') { sb.append("l"); }
			else if (wch == 'у') { sb.append("m"); }
			else if (wch == 'ү') { sb.append("n"); }
			else if (wch == 'ф') { sb.append("o"); }
			else if (wch == 'х') { sb.append("p"); }
			else if (wch == 'ц') { sb.append("q"); }
			else if (wch == 'ч') { sb.append("r"); }
			else if (wch == 'ш') { sb.append("s"); }
			else if (wch == 'щ') { sb.append("t"); }
			else if (wch == 'ъ') { sb.append("u"); }
			else if (wch == 'ы') { sb.append("v"); }
			else if (wch == 'ь') { sb.append("w"); }
			else if (wch == 'э') { sb.append("x"); }
			else if (wch == 'ю') { sb.append("y"); }
			else if (wch == 'я') { sb.append("z"); }
			else { sb.append(wch); }
		}

		return sb.toString();
	}

	private static String toKey( String word ) {
		CharacterIterator it = new StringCharacterIterator(toLowerCase(word));
		StringBuilder sb = new StringBuilder();
		for (char wch=it.first(); wch != CharacterIterator.DONE; wch=it.next()) {
			if (wch == 'а') { sb.append("a"); }
			else if (wch == 'б') { sb.append("b"); }
			else if (wch == 'в') { sb.append("w"); }
			else if (wch == 'г') { sb.append("g"); }
			else if (wch == 'д') { sb.append("d"); }
			else if (wch == 'е') { sb.append("ye"); }
			else if (wch == 'ё') { sb.append("yq"); }
			else if (wch == 'ж') { sb.append("j"); }
			else if (wch == 'з') { sb.append("j"); }
			else if (wch == 'и') { sb.append("i"); }
			else if (wch == 'й') { sb.append("i"); }
			else if (wch == 'к') { sb.append("k"); }
			else if (wch == 'л') { sb.append("l"); }
			else if (wch == 'м') { sb.append("m"); }
			else if (wch == 'н') { sb.append("n"); }
			else if (wch == 'о') { sb.append("q"); }
			else if (wch == 'ө') { sb.append("o"); }
			else if (wch == 'п') { sb.append("p"); }
			else if (wch == 'р') { sb.append("r"); }
			else if (wch == 'с') { sb.append("s"); }
			else if (wch == 'т') { sb.append("t"); }
			else if (wch == 'у') { sb.append("v"); }
			else if (wch == 'ү') { sb.append("u"); }
			else if (wch == 'ф') { sb.append("f"); }
			else if (wch == 'х') { sb.append("h"); }
			else if (wch == 'ц') { sb.append("c"); }
			else if (wch == 'ч') { sb.append("c"); }
			else if (wch == 'ш') { sb.append("x"); }
			else if (wch == 'щ') { sb.append("x"); }
			else if (wch == 'ъ') { sb.append("z"); }
			else if (wch == 'ы') { sb.append("y"); }
			else if (wch == 'ь') { sb.append("z"); }
			else if (wch == 'э') { sb.append("e"); }
			else if (wch == 'ю') { sb.append("yu"); }
			else if (wch == 'я') { sb.append("ya"); }
		}

		return sb.toString();
	}

	private static String toKeyShort( String word ) {
		CharacterIterator it = new StringCharacterIterator(toLowerCase(word));
		StringBuilder sb = new StringBuilder();
		int i = 0;
		for (char wch=it.first(); wch != CharacterIterator.DONE; wch=it.next()) {
			if (wch == 'а') 	 { if( i == 0 ) { sb.append("a"); }}
			else if (wch == 'э') { if( i == 0 ) { sb.append("e"); }}
			else if (wch == 'и') { if( i == 0 ) { sb.append("i"); }}
			else if (wch == 'й') {}
			else if (wch == 'ы') {}
			else if (wch == 'о') { if( i == 0 ) { sb.append("q"); }}
			else if (wch == 'у') { if( i == 0 ) { sb.append("v"); }}
			else if (wch == 'ө') { if( i == 0 ) { sb.append("o"); }}
			else if (wch == 'ү') { if( i == 0 ) { sb.append("u"); }}
			else if (wch == 'б') { sb.append("b"); }
			else if (wch == 'в') { sb.append("w"); }
			else if (wch == 'г') { sb.append("g"); }
			else if (wch == 'д') { sb.append("d"); }
			else if (wch == 'е') { sb.append("y"); }
			else if (wch == 'ё') { sb.append("y"); }
			else if (wch == 'ж') { sb.append("j"); }
			else if (wch == 'з') { sb.append("j"); }
			else if (wch == 'к') { sb.append("k"); }
			else if (wch == 'л') { sb.append("l"); }
			else if (wch == 'м') { sb.append("m"); }
			else if (wch == 'н') { sb.append("n"); }
			else if (wch == 'п') { sb.append("p"); }
			else if (wch == 'р') { sb.append("r"); }
			else if (wch == 'с') { sb.append("s"); }
			else if (wch == 'т') { sb.append("t"); }
			else if (wch == 'ф') { sb.append("f"); }
			else if (wch == 'х') { sb.append("h"); }
			else if (wch == 'ц') { sb.append("c"); }
			else if (wch == 'ч') { sb.append("c"); }
			else if (wch == 'ш') { sb.append("x"); }
			else if (wch == 'щ') { sb.append("x"); }
			else if (wch == 'ъ') { sb.append("z"); }
			else if (wch == 'ь') { sb.append("z"); }
			else if (wch == 'ю') { sb.append("y"); }
			else if (wch == 'я') { sb.append("y"); }
			i++;
		}

		return sb.toString();
	}

	private static String toLowerCase( String word ) {
		CharacterIterator it = new StringCharacterIterator(word);
		StringBuilder sb = new StringBuilder();
		for (char wch=it.first(); wch != CharacterIterator.DONE; wch=it.next()) {
			if (wch == 'А') { sb.append("а"); }
			else if (wch == 'Б') { sb.append("б"); }
			else if (wch == 'В') { sb.append("в"); }
			else if (wch == 'Г') { sb.append("г"); }
			else if (wch == 'Д') { sb.append("д"); }
			else if (wch == 'Е') { sb.append("е"); }
			else if (wch == 'Ё') { sb.append("ё"); }
			else if (wch == 'Ж') { sb.append("ж"); }
			else if (wch == 'З') { sb.append("з"); }
			else if (wch == 'И') { sb.append("и"); }
			else if (wch == 'Й') { sb.append("й"); }
			else if (wch == 'К') { sb.append("к"); }
			else if (wch == 'Л') { sb.append("л"); }
			else if (wch == 'М') { sb.append("м"); }
			else if (wch == 'Н') { sb.append("н"); }
			else if (wch == 'О') { sb.append("о"); }
			else if (wch == 'Ө') { sb.append("ө"); }
			else if (wch == 'П') { sb.append("п"); }
			else if (wch == 'Р') { sb.append("р"); }
			else if (wch == 'С') { sb.append("с"); }
			else if (wch == 'Т') { sb.append("т"); }
			else if (wch == 'У') { sb.append("у"); }
			else if (wch == 'Ү') { sb.append("ү"); }
			else if (wch == 'Ф') { sb.append("ф"); }
			else if (wch == 'Х') { sb.append("х"); }
			else if (wch == 'Ц') { sb.append("ц"); }
			else if (wch == 'Ч') { sb.append("ч"); }
			else if (wch == 'Ш') { sb.append("ш"); }
			else if (wch == 'Щ') { sb.append("щ"); }
			else if (wch == 'Ъ') { sb.append("ъ"); }
			else if (wch == 'Ы') { sb.append("ы"); }
			else if (wch == 'Ь') { sb.append("ь"); }
			else if (wch == 'Э') { sb.append("э"); }
			else if (wch == 'Ю') { sb.append("ю"); }
			else if (wch == 'Я') { sb.append("я"); }
		    else {
		    	sb.append( wch );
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
		} else if( word.charAt(0) == 'b'  || word.charAt(0) == 'w') {
			tableName = TABLE_NAME_B;
		} else if( word.charAt(0) == 'h' ) {
			tableName = TABLE_NAME_H;
		} else if( word.charAt(0) == 'g' ) {
			tableName = TABLE_NAME_G;
		} else if( word.charAt(0) == 'm' ) {
			tableName = TABLE_NAME_M;
		} else if( word.charAt(0) == 'l' ) {
			tableName = TABLE_NAME_L;
		} else if( word.charAt(0) == 's' || word.charAt(0) == 'x' ) {
			tableName = TABLE_NAME_S;
		} else if( word.charAt(0) == 'd' ) {
			tableName = TABLE_NAME_D;
		} else if( word.charAt(0) == 't' ) {
			tableName = TABLE_NAME_T;
		} else if( word.charAt(0) == 'c' ) {
			tableName = TABLE_NAME_C;
		} else if( word.charAt(0) == 'j' ) {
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
	public final static String TABLE_NAME_H = "word_h";
	public final static String TABLE_NAME_G = "word_g";
	public final static String TABLE_NAME_M = "word_m";
	public final static String TABLE_NAME_L = "word_l";
	public final static String TABLE_NAME_S = "word_s";
	public final static String TABLE_NAME_D = "word_d";
	public final static String TABLE_NAME_T = "word_t";
	public final static String TABLE_NAME_C = "word_c";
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
		TABLE_NAME_H,
		TABLE_NAME_G,
		TABLE_NAME_M,
		TABLE_NAME_L,
		TABLE_NAME_S,
		TABLE_NAME_D,
		TABLE_NAME_T,
		TABLE_NAME_C,
		TABLE_NAME_J,
		TABLE_NAME_Y,
		TABLE_NAME_Z
	};

	@SuppressWarnings("serial")
	public static final Map<String , String> MONGOL_CHARACTER_MAP = new LinkedHashMap<String , String>() {{

		put( "а",	"a,1" );
		put( "аа",	"a,2" );
		put( "аар",	"a,3" );

		put( "э",	"e,1" );
		put( "ээ",	"e,2" );
		put( "ээс",	"e,3" );
		put( "ээр",	"e,4" );
		
		put( "и",	"i,1" );
		put( "й",	"i,2" );
		put( "ий",	"i,3" );
		put( "ийг",	"i,4" );
		put( "ийн",	"i,4" );

		put( "ы",	"y,1" );
		put( "ыг",	"y,2" );
		put( "ын",	"y,3" );
		put( "я",	"y,4" );
		put( "е",	"y,5" );
		put( "ё",	"y,6" );
		put( "ю",	"y,7" );
		put( "юу",	"y,8" );
		put( "юү",	"y,9" );
		put( "юм",	"y,10" );

		put( "о",	"q,1" );
		put( "оо",	"q,2" );
		put( "оос",	"q,3" );
		put( "оор",	"q,4" );
		

		put( "у",	"v,1" );
		put( "уу",	"v,2" );
		put( "уруу","v,3" );
		
		put( "ө",	"o,1" );
		put( "өө",	"o,2" );
		
		put( "ү",	"u,1" );
		put( "үү",	"u,2" );

		put( "н",	"n,1" );
		put( "нь",	"n,2" );
		put( "нъ",	"n,3" );
		put( "ний",	"n,4" );

		put( "б",		"b,1" );
		put( "бь",		"b,2" );
		put( "бъ",		"b,3" );
		put( "бэ",		"b,4" );
		put( "байна",	"b,5" );
		put( "байжээ",	"b,6" );
		put( "билээ",	"b,7" );
		put( "болжээ",	"b,8" );

		put( "в",	"w,1" );
		put( "вь",	"w,2" );
		put( "въ",	"w,3" );
		put( "вэ",	"w,4" );

		put( "п",	"p,1" );
		put( "пь",	"p,2" );
		put( "пъ",	"p,3" );

		put( "х",	"h,1" );
		put( "хь",	"h,2" );
		put( "хъ",	"h,3" );
		put( "ъ",	"h,4" );

		put( "г",		"g,1" );
		put( "гь",		"g,2" );
		put( "гъ",		"g,3" );
		put( "гүй",		"g,4" );
		put( "гэжээ",	"g,5" );
		
		put( "м",		"m,1" );
		put( "мь",		"m,2" );
		put( "мъ",		"m,3" );
		put( "минь",	"m,4" );
		put( "мянга",	"m,5" );

		put( "л",	"l,1" );
		put( "ль",	"l,2" );
		put( "лъ",	"l,3" );

		put( "с",	"s,1" );
		put( "съ",	"s,2" );
		put( "сан",	"s,3" );
		put( "сэн",	"s,4" );
		put( "сон",	"s,5" );
		put( "сөн",	"s,6" );

		put( "ш",	"x,1" );
		put( "шъ",	"x,2" );
		put( "щ",	"x,3" );
		put( "щъ",	"x,4" );

		put( "т",	"t,1" );
		put( "ть",	"t,2" );
		put( "тъ",	"t,3" );
		put( "тэй",	"t,4" );
		

		put( "д",	"d,1" );
		put( "дь",	"d,2" );
		put( "дъ",	"d,3" );
		put( "Даа",	"d,4" );
		put( "даг",	"d,5" );
		put( "дээ",	"d,6" );
		put( "дэг",	"d,7" );
		put( "доо",	"d,8" );
		put( "дог",	"d,9" );
		put( "дөө",	"d,10" );
		put( "дөг",	"d,11" );

		put( "ц",	"c,1" );
		put( "цъ",	"c,2" );
		put( "ч",	"c,3" );
		put( "чъ",	"c,4" );
		put( "чинь","c,5" );

		put( "ж",	"j,1" );
		put( "жъ",	"j,2" );
		put( "з",	"j,3" );
		put( "зъ",	"j,4" );
		put( "ь",	"j,5" );

		put( "р",	"r,1" );
		put( "рь",	"r,2" );
		put( "ръ",	"r,3" );

		put( "ф",	"f,1" );
		put( "фь",	"f,2" );
		put( "фъ",	"f,3" );

		put( "к",	"k,1" );
		put( "кь",	"k,2" );
		put( "къ",	"k,3" );

	}};

	@SuppressWarnings("serial")
	public static final Map<String , String> OTHER_CHARACTER_MAP = new LinkedHashMap<String , String>() {{
	    put( "–",		"jvraas" );
	    put( "—",		"jvraas" );
	    put( "§",		"juil" );
	    put( "№",		"des" );
	    put( "“",		"haxilta" );
	    put( "”",		"haxilta" );
	}};
}
