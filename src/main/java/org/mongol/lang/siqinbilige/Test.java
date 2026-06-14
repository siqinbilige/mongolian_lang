package org.mongol.lang.siqinbilige;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.utils.DBUtils;

public class Test {

	private static Map<String,String> map = new HashMap<String,String>();
	private static Map<String,String> mapCorrection = new HashMap<String,String>();
	private static Map<String,String> mapCyrillic = new HashMap<String,String>();

	public static void main(String[] args) throws Exception {
//		String fieldName = "1234567890";
//		fieldName = fieldName.substring(0,fieldName.length() - 1);
//		System.out.println(fieldName);
//		
//		String encoded=new BCryptPasswordEncoder().encode("admin1234567890");
//		System.out.println(encoded);
		
		// UtilsMongolian.getBaseCharacters();

//		String [] words = MongolianDagabvri.splitWithDagabvri("ᠪᠠᠢᠭ᠎ᠠ᠎ᠶᠢᠨ᠎ᠢᠶᠠᠨ");
//		for (int i = 0; i < words.length; i++) {
//			System.out.println(words[i]);
//		}
		// System.out.println(MongolianDagabvri.correctDagabvri("ᠭᠠᠭᠴᠠ ᠬᠦ"));
		loadMongolWord(map);
		loadMongolWordCorrection(mapCorrection);
//		loadCyrillicWord(mapCyrillic);
//		System.out.println(mapCyrillic.toString());
//
//	    Iterator it = map.entrySet().iterator();
//	    while (it.hasNext()) {
//	        Map.Entry pair = (Map.Entry)it.next();
//	        String key = pair.getKey().toString();
//	        if( key.endsWith("ᠰᠬᠢᠭᠰᠡᠨ") || key.endsWith("ᠪᠬᠢᠭᠰᠡᠨ") ) {
//		        System.out.println( key );
//	        }
////	        if(key.indexOf("\u180B")>0 ||key.indexOf("\u180C")>0 ||key.indexOf("\u180D")>0 ) {
////	        	//String value = UtilsMongolian.convertWordOldToNew(key,false);
////	        	String value = key.replaceAll("\u180B", "").replaceAll("\u180C", "").replaceAll("\u180D", "");
////		        if( !key.equals(value) && !map.containsKey(value) && !mapCorrection.containsKey(value)) {
////			        System.out.println( "INSERT INTO mongol_word_correction ( invalid_word, valid_word ) VALUES ( '" + value + "','" + key + "' );");
////		        }
////	        }
//	    }

		Map<String,Integer> tMap = new HashMap<String,Integer>();
		List<String> list = new ArrayList<String>();
		Iterator it = mapCorrection.entrySet().iterator();
	    while (it.hasNext()) {
	        Map.Entry pair = (Map.Entry)it.next();
	        if( !map.containsKey(pair.getValue().toString().trim()) && pair.getValue().toString().indexOf(" ") < 0 ) {
	        	if(!tMap.containsKey(pair.getValue().toString())) {
	        		list.add( pair.getValue().toString() );
	        		tMap.put(pair.getValue().toString(), null);
	        	}
//		        System.out.println( pair.getValue().toString() );
//		        System.out.println( "DELETE FROM mongol_word_correction WHERE invalid_word = '" + pair.getValue().toString() + "';" );
	        }
	    }

		Collections.sort(list);
		for(int i=0;i<list.size();i++){
			System.out.println(list.get(i));
		}

//		System.out.println(UtilsMongolian.correctMongolianWords("ᠬᠡᠳᠦᠶᠢᠪᠡᠷ",mapCorrection));

//		String newWord = "ᠰᠡᠴᠡᠨᠪᠢᠯᠢᠭ";
//		if( newWord.endsWith("ᠪᠢᠯᠢᠭ") ) {
//			boolean isMasculine = false;
//			for( int i=newWord.length()-5;i>=0;i-- ) {
//				if( newWord.charAt(i) == 0x1820 || newWord.charAt(i) == 0x1823 || newWord.charAt(i) == 0x1824 ) {
//					isMasculine = true;
//					break;
//				} else if( newWord.charAt(i) == 0x1821 || newWord.charAt(i) == 0x1826 || newWord.charAt(i) == 0x1826 || newWord.charAt(i) == 0x1827 ) {
//					break;
//				}
//			}
//			if( isMasculine ) {
//				newWord = newWord.substring(0,newWord.length()-7) + "ᠪᠢᠯᠢᠭ᠌";
//			}
//		}
//		System.out.println(newWord);


	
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
		rs.close();
		stmt.close();
		conn.close();
	}

	public static void loadMongolWordCorrection( Map<String,String> map ) throws Exception {
		Connection conn = null;
		conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
		Statement stmt = conn.createStatement();
		ResultSet rs = stmt.executeQuery("SELECT id,invalid_word,valid_word FROM mongol_word_correction ");
		while (rs.next()) {
			map.put(rs.getString("invalid_word"), rs.getString("valid_word"));
		}
		rs.close();
		stmt.close();
		conn.close();
	}

	public static void loadCyrillicWord( Map<String,String> map ) throws Exception {
		Connection conn = null;
		conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
		Statement stmt = conn.createStatement();
		ResultSet rs = stmt.executeQuery("SELECT cyrillic, mongol FROM cyrillic_mongol ORDER BY valid_word");
		while (rs.next()) {
			map.put(rs.getString("cyrillic"), rs.getString("cyrillic"));
		}
		rs.close();
		stmt.close();
		conn.close();
	}

}
