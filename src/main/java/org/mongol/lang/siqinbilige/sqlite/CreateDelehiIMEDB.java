package org.mongol.lang.siqinbilige.sqlite;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import org.mongol.lang.siqinbilige.utils.DBUtils;
import org.mongol.lang.siqinbilige.utils.MongolMap;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;

public class CreateDelehiIMEDB {

	public static void main(String[] args) throws Exception {

		Connection conn = null;

		conn = DriverManager.getConnection("jdbc:sqlite:O:/DelehiIME2016/bor.dlh");
		conn.setAutoCommit(false);

		String[] tableNames = { "a","e","i","q","o","n","b","p","h","g", "m","l","s","x","t","d","c","j","y","r","w","f","k","z" };

		String fileName = "O:/DelehiIME2016/delehi.txt";
		OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream(new File( fileName )), StandardCharsets.UTF_8);

		Map<String,String> map = new HashMap<String,String>();
		loadMongolWord(map);

		MongolMap mapCorrection = new MongolMap();
		loadMongolWordCorrection(mapCorrection);

		Map<String,String> tmpMap = new HashMap<String,String>();
		
		Statement stmt = conn.createStatement();
		ResultSet rs = null;

		int count = 0;
		for (int i = 0; i < tableNames.length; i++) {

			PreparedStatement pstmtDELETE = conn.prepareStatement("DELETE FROM " + tableNames[i] + " WHERE id=?", Statement.RETURN_GENERATED_KEYS);
			PreparedStatement pstmtUPDATE = conn.prepareStatement("UPDATE " + tableNames[i] + " SET char_word=?, bqr_biclg=?, giglgc=? WHERE id=? ", Statement.RETURN_GENERATED_KEYS);

			rs = stmt.executeQuery("SELECT id, char_word FROM " + tableNames[i] + " ORDER BY char_word ");
			while (rs.next()) {
				int id = rs.getInt("id");
				String word = rs.getString("char_word").trim();
				if( word.length() <= 0 ) {
					continue;
				}

				if( word.startsWith("\u202F") || word.startsWith("\u180E") || word.startsWith("\u180A") || ( word.charAt(0) >= 0x1820 && word.charAt(0) <= 0x1842 ) ) {
					word = word.replaceAll("\u202F", "\u180E");

					if( !map.containsKey(word) ) {
						word = UtilsMongolian.correctMongolianWords( word, null, mapCorrection, null );
					}

					if( CAGAN_TQLVGAI_MAP.containsKey(word) ) {
						word = CAGAN_TQLVGAI_MAP.get(word);
					}


					String wordBqrBiclg = getBorBicilg(word);
					if( MONGOL_PINYIN_MAP.containsKey(word) ) {
						wordBqrBiclg = MONGOL_PINYIN_MAP.get(word);
					}
					String wordGiglgc = getBorBicilgGiglgc(wordBqrBiclg);

					if( tmpMap.containsKey(word) ) {
						pstmtDELETE.setInt(1, id);
						pstmtDELETE.executeUpdate();
						writer.write( "DELETE FROM " + tableNames[i] + " WHERE id=" + id + ";" );
						writer.write(System.lineSeparator());
					} else {
						tmpMap.put(word, null);
						pstmtUPDATE.setString(1, word);
						pstmtUPDATE.setString(2, wordBqrBiclg);
						pstmtUPDATE.setString(3, wordGiglgc);
						pstmtUPDATE.setInt(4, id);
						pstmtUPDATE.executeUpdate();
						writer.write( "UPDATE " + tableNames[i] + " SET char_word='" + word + "', bqr_biclg='" + wordBqrBiclg + "', giglgc='" + wordGiglgc + "' WHERE id=" + id + ";" );
						writer.write(System.lineSeparator());
					}
				}
				count++;
				if( count > 1000 ) {
					conn.commit();
					count=0;
				}
			}
			conn.commit();
			rs.close();
			pstmtDELETE.close();
			pstmtUPDATE.close();
			stmt.close();
		}

		PreparedStatement pstmtUPDATE = conn.prepareStatement("UPDATE phrase1 SET char_word=? WHERE id=? ", Statement.RETURN_GENERATED_KEYS);
		count = 0;
		rs = stmt.executeQuery("SELECT id, char_word FROM phrase1 ORDER BY char_word ");
		while (rs.next()) {
			int id = rs.getInt("id");
			String word = rs.getString("char_word").trim();
			if( word.length() <= 0 ) {
				continue;
			}

			if(  word.startsWith("\u202F") || word.startsWith("\u180E") || word.startsWith("\u180A") || ( word.charAt(0) >= 0x1820 && word.charAt(0) <= 0x1842 ) ) {
				word = word.replaceAll("\u202F", "\u180E");

				if( !map.containsKey(word) ) {
					word = UtilsMongolian.correctMongolianWords( word, null, mapCorrection, null );
				}
				
				if( !map.containsKey(word) ) {
					System.out.println( word );
				}

				if( CAGAN_TQLVGAI_MAP.containsKey(word) ) {
					word = CAGAN_TQLVGAI_MAP.get(word);
				}

				pstmtUPDATE.setString(1, word);
				pstmtUPDATE.setInt(2, id);
				pstmtUPDATE.executeUpdate();
				writer.write( "UPDATE phrase1 SET char_word='" + word + "' WHERE id=" + id + ";" );
				writer.write(System.lineSeparator());
			}
			count++;
			if( count > 1000 ) {
				conn.commit();
				count=0;
			}
		}
		conn.commit();
		rs.close();
		pstmtUPDATE.close();
		stmt.close();
		
		conn.close();
		writer.close();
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

	public static String getBorBicilg( String wordMongol ) {

		if( wordMongol == null || wordMongol.trim().length() <= 0 ) {
			return wordMongol;
		}

		StringBuffer sb = new StringBuffer();

		for (int j = 0; j < wordMongol.length(); j++){
			char oneChar = wordMongol.charAt(j);
			if( oneChar >= 0x1820 && oneChar <= 0x1842 ) {
				if( MONGOL_LATIN_MAP.containsKey(String.valueOf(oneChar))) {
					sb.append(MONGOL_LATIN_MAP.get(String.valueOf(oneChar)));
				}
			}
		}

		return sb.toString();
	}
	
	public static String getBorBicilgGiglgc( String bqrBicilg ) {

		if( bqrBicilg == null || bqrBicilg.trim().length() <= 0 ) {
			return bqrBicilg;
		}

		StringBuffer sb = new StringBuffer();

		int i = 0;
		char firstChar = bqrBicilg.charAt(i);
		sb.append(String.valueOf(firstChar));
		i++;
		if( bqrBicilg.length() > 1 ) {
			char oneChar = bqrBicilg.charAt(i);
			if( isVowel(firstChar) && isVowel(oneChar) ) {
				sb.append(String.valueOf(bqrBicilg.charAt(i)));
				i++;
			}
		}

		for (int j = i; j < bqrBicilg.length(); j++){
			char oneChar = bqrBicilg.charAt(j);
			if( isVowel(oneChar) ) {
				continue;
			}
			sb.append(String.valueOf(oneChar));
		}

		return sb.toString();
	}

	public static boolean isVowel( char oneChar ) {
		boolean result = false;

		if( oneChar == 'a' ||
			oneChar == 'e' ||
			oneChar == 'i' ||
			oneChar == 'q' ||
			oneChar == 'v' ||
			oneChar == 'o' ||
			oneChar == 'u' ) {
			result = true;
		}

		return result;
	}

	@SuppressWarnings("serial")
	public static final Map<String , String> MONGOL_LATIN_MAP = new LinkedHashMap<String , String>() {{
	    put( "\u1820",	"a" );
	    put( "\u1821",	"e" );
	    put( "\u1822",	"i" );
	    put( "\u1823",	"q" );
	    put( "\u1824",	"v" );
	    put( "\u1825",	"o" );
	    put( "\u1826",	"u" );
//	    put( "\u1827",	"E" );
	    put( "\u1827",	"e" );
	    put( "\u1828",	"n" );
//	    put( "\u1829",	"N" );
	    put( "\u1829",	"ng" );
	    put( "\u182A",	"b" );
	    put( "\u182B",	"p" );
	    put( "\u182C",	"h" );
	    put( "\u182D",	"g" );
	    put( "\u182E",	"m" );
	    put( "\u182F",	"l" );
	    put( "\u1830",	"s" );
	    put( "\u1831",	"x" );
	    put( "\u1832",	"t" );
	    put( "\u1833",	"d" );
	    put( "\u1834",	"c" );
	    put( "\u1835",	"j" );
	    put( "\u1836",	"y" );
	    put( "\u1837",	"r" );
	    put( "\u1838",	"w" );
	    put( "\u1839",	"f" );
	    put( "\u183A",	"k" );
//	    put( "\u183B",	"K" );
	    put( "\u183B",	"k" );
//	    put( "\u183C",	"C" );
	    put( "\u183C",	"c" );
	    put( "\u183D",	"z" );
//	    put( "\u183E",	"H" );
	    put( "\u183E",	"h" );
//	    put( "\u183F",	"R" );
	    put( "\u183F",	"r" );
//	    put( "\u1840",	"L" );
	    put( "\u1840",	"l" );
//	    put( "\u1841",	"Z" );
	    put( "\u1841",	"zh" );
//	    put( "\u1842",	"Q" );
	    put( "\u1842",	"ch" );

//	    put( "\u180E",	"_" );
//	    put( "\u180B",	"'" );
//	    put( "\u180C",	"\"" );
//	    put( "\u180D",	"`" );
//	    put( "\u202F",	"-" );
//	    put( "\u200C",	"^" );
//	    put( "\u200D",	"*" );
//	    put( "\u180A",	"&" );
//	    put( "\u180E",	"A" );
//	    put( "\u202F",	"S" );
//	    put( "\u180B",	"D" );
//	    put( "\u180C",	"F" );
//	    put( "\u180D",	"G" );
//	    put( "\u180A",	"I" );
	}};

	@SuppressWarnings("serial")
	public static final Map<String , String> CAGAN_TQLVGAI_MAP = new LinkedHashMap<String , String>() {{
	    // n
	    put( "\u1828\u1823\u180B",	"\u1828\u1823\u180C" );
	    put( "\u1828\u1824\u180B",	"\u1828\u1824\u180C" );
	    put( "\u1828\u1825\u180B",	"\u1828\u1825\u180D" );
	    put( "\u1828\u1826\u180B",	"\u1828\u1826\u180D" );
		// b
	    put( "\u182A\u1825\u180B",	"\u182A\u1825\u180C" );
	    put( "\u182A\u1826\u180B",	"\u182A\u1826\u180C" );
	    // p
	    put( "\u182B\u1825\u180B",	"\u182B\u1825\u180C" );
	    put( "\u182B\u1826\u180B",	"\u182B\u1826\u180C" );
	    // h
	    put( "\u182C\u1823\u180B",	"\u182C\u1823\u180C" );
	    put( "\u182C\u1824\u180B",	"\u182C\u1824\u180C" );
	    put( "\u182C\u1825\u180B",	"\u182C\u1825\u180C" );
	    put( "\u182C\u1826\u180B",	"\u182C\u1826\u180C" );
	    // g
	    put( "\u182D\u1823\u180B",	"\u182D\u1823\u180C" );
	    put( "\u182D\u1824\u180B",	"\u182D\u1824\u180C" );
	    put( "\u182D\u1825\u180B",	"\u182D\u1825\u180C" );
	    put( "\u182D\u1826\u180B",	"\u182D\u1826\u180C" );
	    // m
	    put( "\u182E\u1823\u180B",	"\u182E\u1823\u180C" );
	    put( "\u182E\u1824\u180B",	"\u182E\u1824\u180C" );
	    put( "\u182E\u1825\u180B",	"\u182E\u1825\u180D" );
	    put( "\u182E\u1826\u180B",	"\u182E\u1826\u180D" );
	    // l
	    put( "\u182F\u1823\u180B",	"\u182F\u1823\u180C" );
	    put( "\u182F\u1824\u180B",	"\u182F\u1824\u180C" );
	    put( "\u182F\u1825\u180B",	"\u182F\u1825\u180D" );
	    put( "\u182F\u1826\u180B",	"\u182F\u1826\u180D" );
	    // s
	    put( "\u1830\u1823\u180B",	"\u1830\u1823\u180C" );
	    put( "\u1830\u1824\u180B",	"\u1830\u1824\u180C" );
	    put( "\u1830\u1825\u180B",	"\u1830\u1825\u180D" );
	    put( "\u1830\u1826\u180B",	"\u1830\u1826\u180D" );
	    // sh
	    put( "\u1831\u1823\u180B",	"\u1831\u1823\u180C" );
	    put( "\u1831\u1824\u180B",	"\u1831\u1824\u180C" );
	    put( "\u1831\u1825\u180B",	"\u1831\u1825\u180D" );
	    put( "\u1831\u1826\u180B",	"\u1831\u1826\u180D" );
	    // t
	    put( "\u1832\u1823\u180B",	"\u1832\u1823\u180C" );
	    put( "\u1832\u1824\u180B",	"\u1832\u1824\u180C" );
	    put( "\u1832\u1825\u180B",	"\u1832\u1825\u180D" );
	    put( "\u1832\u1826\u180B",	"\u1832\u1826\u180D" );
	    // d
	    put( "\u1833\u1823\u180B",	"\u1833\u1823\u180C" );
	    put( "\u1833\u1824\u180B",	"\u1833\u1824\u180C" );
	    put( "\u1833\u1825\u180B",	"\u1833\u1825\u180D" );
	    put( "\u1833\u1826\u180B",	"\u1833\u1826\u180D" );
	    put( "\u1833\u180B\u1823\u180B",	"\u1833\u180B\u1823\u180C" );
	    put( "\u1833\u180B\u1824\u180B",	"\u1833\u180B\u1824\u180C" );
	    put( "\u1833\u180B\u1825\u180B",	"\u1833\u180B\u1825\u180D" );
	    put( "\u1833\u180B\u1826\u180B",	"\u1833\u180B\u1826\u180D" );
	    // c
	    put( "\u1834\u1823\u180B",	"\u1834\u1823\u180C" );
	    put( "\u1834\u1824\u180B",	"\u1834\u1824\u180C" );
	    put( "\u1834\u1825\u180B",	"\u1834\u1825\u180D" );
	    put( "\u1834\u1826\u180B",	"\u1834\u1826\u180D" );
	    // j
	    put( "\u1835\u1823\u180B",	"\u1835\u1823\u180C" );
	    put( "\u1835\u1824\u180B",	"\u1835\u1824\u180C" );
	    put( "\u1835\u1825\u180B",	"\u1835\u1825\u180D" );
	    put( "\u1835\u1826\u180B",	"\u1835\u1826\u180D" );
	    // y
	    put( "\u1836\u1823\u180B",	"\u1836\u1823\u180C" );
	    put( "\u1836\u1824\u180B",	"\u1836\u1824\u180C" );
	    put( "\u1836\u1825\u180B",	"\u1836\u1825\u180D" );
	    put( "\u1836\u1826\u180B",	"\u1836\u1826\u180D" );
	    // r
	    put( "\u1837\u1823\u180B",	"\u1837\u1823\u180C" );
	    put( "\u1837\u1824\u180B",	"\u1837\u1824\u180C" );
	    put( "\u1837\u1825\u180B",	"\u1837\u1825\u180D" );
	    put( "\u1837\u1826\u180B",	"\u1837\u1826\u180D" );
	    // w
	    put( "\u1838\u1823\u180B",	"\u1838\u1823\u180C" );
	    put( "\u1838\u1824\u180B",	"\u1838\u1824\u180C" );
	    put( "\u1838\u1825\u180B",	"\u1838\u1825\u180D" );
	    put( "\u1838\u1826\u180B",	"\u1838\u1826\u180D" );
		// f
	    put( "\u1839\u1825\u180B",	"\u1839\u1825\u180C" );
	    put( "\u1839\u1826\u180B",	"\u1839\u1826\u180C" );
		// k
	    put( "\u183A\u1825\u180B",	"\u183A\u1825\u180C" );
	    put( "\u183A\u1826\u180B",	"\u183A\u1826\u180C" );
		// K
	    put( "\u183B\u1825\u180B",	"\u183B\u1825\u180C" );
	    put( "\u183B\u1826\u180B",	"\u183B\u1826\u180C" );
		// C
	    put( "\u183C\u1823\u180B",	"\u183C\u1823\u180C" );
	    put( "\u183C\u1824\u180B",	"\u183C\u1824\u180C" );
	    put( "\u183C\u1825\u180B",	"\u183C\u1825\u180D" );
	    put( "\u183C\u1826\u180B",	"\u183C\u1826\u180D" );
		// z
	    put( "\u183D\u1823\u180B",	"\u183D\u1823\u180C" );
	    put( "\u183D\u1824\u180B",	"\u183D\u1824\u180C" );
	    put( "\u183D\u1825\u180B",	"\u183D\u1825\u180D" );
	    put( "\u183D\u1826\u180B",	"\u183D\u1826\u180D" );
		// H
	    put( "\u183E\u1823\u180B",	"\u183E\u1823\u180C" );
	    put( "\u183E\u1824\u180B",	"\u183E\u1824\u180C" );
	    put( "\u183E\u1825\u180B",	"\u183E\u1825\u180D" );
	    put( "\u183E\u1826\u180B",	"\u183E\u1826\u180D" );
		// R
	    put( "\u183F\u1823\u180B",	"\u183F\u1823\u180C" );
	    put( "\u183F\u1824\u180B",	"\u183F\u1824\u180C" );
	    put( "\u183F\u1825\u180B",	"\u183F\u1825\u180D" );
	    put( "\u183F\u1826\u180B",	"\u183F\u1826\u180D" );
		// L
	    put( "\u1840\u1823\u180B",	"\u1840\u1823\u180C" );
	    put( "\u1840\u1824\u180B",	"\u1840\u1824\u180C" );
	    put( "\u1840\u1825\u180B",	"\u1840\u1825\u180D" );
	    put( "\u1840\u1826\u180B",	"\u1840\u1826\u180D" );
	}};

	@SuppressWarnings("serial")
	public static final Map<String , String> MONGOL_PINYIN_MAP = new LinkedHashMap<String , String>() {{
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

}
