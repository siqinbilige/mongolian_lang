package org.mongol.lang.siqinbilige.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class ImportDataFromMongolianDictionary {

	public static int COMMIT_SIZE = 10000;
	public static int ADMIN_ID = 1;
	
	public static void main(String[] args) {
//		System.out.println("import mongol words from mongolian dictionary");
//		importMongolWordFromMongolianDictionary();
//		System.out.println("import mongol correction words from mongolian dictionary");
//		importMongolWordCorrectionFromMongolianDictionary();
//		System.out.println("import cyrillic mongol words from mongolian dictionary");
//		importCyrillicMongolWordFromMongolianDictionary();
//		System.out.println("import cyrillic mongol abbreviations from mongolian dictionary");
//		importCyrillicMongolAbbreviationFromMongolianDictionary();
//		System.out.println("import cyrillic mongol supplement from mongolian dictionary");
//		importCyrillicMongolSuffixFromMongolianDictionary();
//		System.out.println("import cyrillic mongol special from mongolian dictionary");
//		importCyrillicMongolSpecialFromMongolianDictionary();
//		System.out.println("import menksoft mongol words from mongolian dictionary");
//		importMenksoftMongolWordCorrectionFromMongolianDictionary();
//		System.out.println("import sainbilig mongol words from mongolian dictionary");
//		importSainbiligMongolWordCorrectionFromMongolianDictionary();
		System.out.println("import almas mongol words from mongolian dictionary");
		importAlmasMongolWordCorrectionFromMongolianDictionary();
//		System.out.println("import mongolian dictionary from mongolian dictionary");
//		importMongolianDictionaryFromMongolianDictionary();
//		System.out.println("import mongolian dictionary phrase from mongolian dictionary");
//		importMongolianDictionaryPhraseFromMongolianDictionary();
//		System.out.println("import cyrillic dictionary from mongolian dictionary");
//		importCyrillicDictionaryPhraseFromMongolianDictionary();
//		System.out.println("import mongol chinese dictionary from mongolian dictionary");
//		importMongolChineseDictionaryPhraseFromMongolianDictionary();
//		System.out.println("import cyrillic big dictionary from file ");
//		importCyrillicBigDictionaryPhraseFromFile();
//		System.out.println("update cyrillic big dictionary words ");
//		updateCyrillicBigDictionaryWords();
//		System.out.println("update cyrillic big dictionary phrases");
//		updateCyrillicBigDictionaryPhrases();
//		System.out.println("update cyrillic big dictionary mongol");
//		updateCyrillicBigDictionaryMongol();
    }

	private static void importMongolWordFromMongolianDictionary() {
        try {
            String driver	= "org.postgresql.Driver";
            Class.forName (driver);

            Connection connTo = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_lang", "languser", "languser1234567890");
            connTo.setAutoCommit(false);

            Statement stmtTo = connTo.createStatement ();
            stmtTo.execute("DELETE FROM mongol_word");
            stmtTo.execute("SELECT setval('public.mongol_word_id_seq', 1, false)");
            stmtTo.close();

            int count = 0;
    		Date dt = new Date();
            PreparedStatement pstmtTo = connTo.prepareStatement("INSERT INTO mongol_word (word,word_ambiguous,word_type, update_date,user_ID) VALUES (?,?,?,?,?) ");

            Connection connectionFrom = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_dictionary", "dicuser", "mongolian1234567890");
            Statement stmtFrom = connectionFrom.createStatement ();
            ResultSet rsFrom = stmtFrom.executeQuery ("SELECT word FROM mongol_word ORDER BY word ");
            while(rsFrom.next()){
            	String word = rsFrom.getString("word");
            	if( word.startsWith("\u180A") ||
            			word.indexOf("\u202F") >= 0 ||
            			word.indexOf(" ") >= 0 ) {
            			System.out.println(word);
            		continue;
            	}

        		String wordAmbiguous = UtilsMongolian.convertMongolWordToAmbiguous(word);
        		if( word != null && !word.equals(wordAmbiguous) ) {
        		} else {
        			wordAmbiguous = null;
        		}

        		pstmtTo.setString(1, word);
            	pstmtTo.setString(2, wordAmbiguous);
            	pstmtTo.setInt(3, ADMIN_ID);
            	pstmtTo.setTimestamp(4, new java.sql.Timestamp(dt.getTime()));
            	pstmtTo.setLong(5, ADMIN_ID);
            	pstmtTo.executeUpdate();
            	count++;
            	if( count >= COMMIT_SIZE ) {
            		connTo.commit();
                	count = 0;
            	}
            }
            rsFrom.close();
            stmtFrom.close();
            connectionFrom.close();

            connTo.commit();
            pstmtTo.close();

            connTo.close();

        } catch (Exception e) {
            e.printStackTrace ();
        }
        
    }

	private static void importMongolWordCorrectionFromMongolianDictionary() {
        try {
            String driver	= "org.postgresql.Driver";
            Class.forName (driver);

            Connection connTo = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_lang", "languser", "languser1234567890");
            connTo.setAutoCommit(false);

            Statement stmtTo = connTo.createStatement ();
            stmtTo.execute("DELETE FROM mongol_word_correction");
            stmtTo.execute("SELECT setval('public.mongol_word_correction_id_seq', 1, false)");
            stmtTo.close();

            int count = 0;
    		Date dt = new Date();
            PreparedStatement pstmtTo = connTo.prepareStatement("INSERT INTO mongol_word_correction (invalid_word, valid_word, update_date, user_id) VALUES (?,?,?,?) ");

            Connection connectionFrom = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_dictionary", "dicuser", "mongolian1234567890");
            Statement stmtFrom = connectionFrom.createStatement ();
            ResultSet rsFrom = stmtFrom.executeQuery ("SELECT invalid_word, valid_word FROM mongol_word_correction ORDER BY invalid_word");
            while(rsFrom.next()){
            	String invalidWord = rsFrom.getString("invalid_word");
            	String validWord = rsFrom.getString("valid_word");
            	if( invalidWord.trim().length() <= 0 || !UtilsMongolian.isMonglianCharacter( invalidWord.charAt(0),true) ) {
            		System.out.println(invalidWord);
            		continue;
            	}

        		pstmtTo.setString(1, invalidWord);
        		pstmtTo.setString(2, validWord);
            	pstmtTo.setTimestamp(3, new java.sql.Timestamp(dt.getTime()));
            	pstmtTo.setLong(4, ADMIN_ID);
            	pstmtTo.executeUpdate();
            	count++;
            	if( count >= COMMIT_SIZE ) {
            		connTo.commit();
                	count = 0;
            	}
            }
            rsFrom.close();
            stmtFrom.close();
            connectionFrom.close();

            connTo.commit();
            pstmtTo.close();

            connTo.close();

        } catch (Exception e) {
            e.printStackTrace ();
        }
        
    }

	private static void importCyrillicMongolWordFromMongolianDictionary() {
        try {
            String driver	= "org.postgresql.Driver";
            Class.forName (driver);

            Connection connTo = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_lang", "languser", "languser1234567890");
            connTo.setAutoCommit(false);

            Statement stmtTo = connTo.createStatement ();
            stmtTo.execute("DELETE FROM cyrillic_mongol ");
            stmtTo.execute("SELECT setval('public.cyrillic_mongol_id_seq', 1, false)");
            stmtTo.close();

            int count = 0;
    		Date dt = new Date();
            PreparedStatement pstmtTo = connTo.prepareStatement("INSERT INTO cyrillic_mongol (cyrillic, mongol, mongol_other, update_date, user_id) VALUES (?,?,?,?,?) ");

            Connection connectionFrom = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_dictionary", "dicuser", "mongolian1234567890");
            Statement stmtFrom = connectionFrom.createStatement ();
            ResultSet rsFrom = stmtFrom.executeQuery ("SELECT cyrillic, mongol, mongol_other FROM cyrillic_mongol_word ORDER BY cyrillic");
            while(rsFrom.next()){
            	String cyrillic = rsFrom.getString("cyrillic");
            	String mongol = rsFrom.getString("mongol");
            	String mongolOther = rsFrom.getString("mongol_other");
            	if( cyrillic.trim().length() <= 0 || !ConverterCyrillic.isCyrillicMonglianCharacter( cyrillic.charAt(0) ) ) {
            		System.out.println(cyrillic);
            		continue;
            	}

        		pstmtTo.setString(1, cyrillic);
            	pstmtTo.setString(2, mongol);
            	pstmtTo.setString(3, mongolOther);
            	pstmtTo.setTimestamp(4, new java.sql.Timestamp(dt.getTime()));
            	pstmtTo.setInt(5, ADMIN_ID);
            	pstmtTo.executeUpdate();
            	count++;
            	if( count >= COMMIT_SIZE ) {
            		connTo.commit();
                	count = 0;
            	}
            }
            rsFrom.close();
            stmtFrom.close();
            connectionFrom.close();

            connTo.commit();
            pstmtTo.close();

            connTo.close();

        } catch (Exception e) {
            e.printStackTrace ();
        }
        
    }

	private static void importCyrillicMongolAbbreviationFromMongolianDictionary() {
        try {
            String driver	= "org.postgresql.Driver";
            Class.forName (driver);

            Connection connTo = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_lang", "languser", "languser1234567890");
            connTo.setAutoCommit(false);

            Statement stmtTo = connTo.createStatement ();
            stmtTo.execute("DELETE FROM cyrillic_mongol_abbreviation");
            stmtTo.execute("SELECT setval('public.cyrillic_mongol_abbreviation_id_seq', 1, false)");
            stmtTo.close();

            int count = 0;
    		Date dt = new Date();
            PreparedStatement pstmtTo = connTo.prepareStatement("INSERT INTO cyrillic_mongol_abbreviation (cyrillic_short, cyrillic, mongol, update_date, user_id) VALUES (?,?,?,?,?) ");

            Connection connectionFrom = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_dictionary", "dicuser", "mongolian1234567890");
            Statement stmtFrom = connectionFrom.createStatement ();
            ResultSet rsFrom = stmtFrom.executeQuery ("SELECT cyrillic_short, cyrillic, mongol FROM cyrillic_mongol_abbreviation ORDER BY cyrillic_short");
            while(rsFrom.next()){
            	String cyrillicShort = rsFrom.getString("cyrillic_short");
            	String cyrillic = rsFrom.getString("cyrillic");
            	String mongol = rsFrom.getString("mongol");
            	if( !ConverterCyrillic.isCyrillicAll(cyrillicShort)) {
            		System.out.println(cyrillicShort);
            		continue;
            	}

        		pstmtTo.setString(1, cyrillicShort);
        		pstmtTo.setString(2, cyrillic);
            	pstmtTo.setString(3, mongol);
            	pstmtTo.setTimestamp(4, new java.sql.Timestamp(dt.getTime()));
            	pstmtTo.setInt(5, ADMIN_ID);
            	pstmtTo.executeUpdate();
            	count++;
            	if( count >= COMMIT_SIZE ) {
            		connTo.commit();
                	count = 0;
            	}
            }
            rsFrom.close();
            stmtFrom.close();
            connectionFrom.close();

            connTo.commit();
            pstmtTo.close();

            connTo.close();

        } catch (Exception e) {
            e.printStackTrace ();
        }
        
    }

	private static void importCyrillicMongolSuffixFromMongolianDictionary() {
        try {
            String driver	= "org.postgresql.Driver";
            Class.forName (driver);

            Connection connTo = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_lang", "languser", "languser1234567890");
            connTo.setAutoCommit(false);

            Statement stmtTo = connTo.createStatement ();
            stmtTo.execute("DELETE FROM cyrillic_mongol_supplement");
            stmtTo.execute("SELECT setval('public.cyrillic_mongol_supplement_id_seq', 1, false)");
            stmtTo.close();

            int count = 0;
    		Date dt = new Date();
            PreparedStatement pstmtTo = connTo.prepareStatement("INSERT INTO cyrillic_mongol_supplement (cyrillic, mongol, update_date, user_id) VALUES (?,?,?,?) ");

            Connection connectionFrom = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_dictionary", "dicuser", "mongolian1234567890");
            Statement stmtFrom = connectionFrom.createStatement ();
            StringBuilder sql = new StringBuilder();
            sql.append("SELECT distinct lower(cyrillic) AS cyrillic, mongol ");
            sql.append("FROM cyrillic_mongol_dagabvri ");
            sql.append("WHERE dagabvri_type=1  ");
            sql.append("  AND length(cyrillic) > 1  ");
            ResultSet rsFrom = stmtFrom.executeQuery (sql.toString());
            while(rsFrom.next()){
            	String cyrillic = rsFrom.getString("cyrillic");
            	String mongol = rsFrom.getString("mongol");
            	if( !ConverterCyrillic.isCyrillicAll(cyrillic)) {
            		System.out.println(cyrillic);
            		continue;
            	}

        		pstmtTo.setString(1, cyrillic);
            	pstmtTo.setString(2, mongol);
            	pstmtTo.setTimestamp(3, new java.sql.Timestamp(dt.getTime()));
            	pstmtTo.setInt(4, ADMIN_ID);
            	pstmtTo.executeUpdate();
            	count++;
            	if( count >= COMMIT_SIZE ) {
            		connTo.commit();
                	count = 0;
            	}
            }
            rsFrom.close();
            stmtFrom.close();
            connectionFrom.close();

            connTo.commit();
            pstmtTo.close();

            connTo.close();

        } catch (Exception e) {
            e.printStackTrace ();
        }
        
    }

	private static void importCyrillicMongolSpecialFromMongolianDictionary() {
        try {
            String driver	= "org.postgresql.Driver";
            Class.forName (driver);

            Connection connTo = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_lang", "languser", "languser1234567890");
            connTo.setAutoCommit(false);

            Statement stmtTo = connTo.createStatement ();
            stmtTo.execute("DELETE FROM cyrillic_mongol_special");
            stmtTo.execute("SELECT setval('public.cyrillic_mongol_special_id_seq', 1, false)");
            stmtTo.close();

            int count = 0;
    		Date dt = new Date();
            PreparedStatement pstmtTo = connTo.prepareStatement("INSERT INTO cyrillic_mongol_special (cyrillic, mongol, update_date, user_id) VALUES (?,?,?,?) ");

            Connection connectionFrom = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_dictionary", "dicuser", "mongolian1234567890");
            Statement stmtFrom = connectionFrom.createStatement ();
            StringBuilder sql = new StringBuilder();
            sql.append("SELECT distinct lower(cyrillic) AS cyrillic, mongol ");
            sql.append("FROM cyrillic_mongol_special ");
            sql.append("WHERE cyrillic LIKE '-%' ");
            ResultSet rsFrom = stmtFrom.executeQuery (sql.toString());
            while(rsFrom.next()){
            	String cyrillic = rsFrom.getString("cyrillic");
            	String mongol = rsFrom.getString("mongol");
            	if( !ConverterCyrillic.isCyrillicAll(cyrillic)) {
            		if( cyrillic.startsWith("-") ) {
                    	if( !ConverterCyrillic.isCyrillicAll(cyrillic.substring(1))) {
    	            		System.out.println(cyrillic);
    	            		continue;
                    	}
            		}
            	}

        		pstmtTo.setString(1, cyrillic);
            	pstmtTo.setString(2, mongol);
            	pstmtTo.setTimestamp(3, new java.sql.Timestamp(dt.getTime()));
            	pstmtTo.setInt(4, ADMIN_ID);
            	pstmtTo.executeUpdate();
            	count++;
            	if( count >= COMMIT_SIZE ) {
            		connTo.commit();
                	count = 0;
            	}
            }
            rsFrom.close();
            stmtFrom.close();
            connectionFrom.close();

            connTo.commit();
            pstmtTo.close();

            connTo.close();

        } catch (Exception e) {
            e.printStackTrace ();
        }
        
    }

	private static void importMenksoftMongolWordCorrectionFromMongolianDictionary() {
        try {
            String driver	= "org.postgresql.Driver";
            Class.forName (driver);

            Connection connTo = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_lang", "languser", "languser1234567890");
            connTo.setAutoCommit(false);

            Statement stmtTo = connTo.createStatement ();
            stmtTo.execute("DELETE FROM menksoft_mongol ");
            stmtTo.execute("SELECT setval('public.menksoft_mongol_id_seq', 1, false)");
            stmtTo.close();

            int count = 0;
    		Date dt = new Date();
            PreparedStatement pstmtTo = connTo.prepareStatement("INSERT INTO menksoft_mongol (menksoft, mongol, update_date, user_id) VALUES (?,?,?,?) ");

            Connection connectionFrom = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_dictionary", "dicuser", "mongolian1234567890");
            Statement stmtFrom = connectionFrom.createStatement ();
            ResultSet rsFrom = stmtFrom.executeQuery ("SELECT menksoft, mongol FROM menksoft_mongol_word ORDER BY menksoft");
            while(rsFrom.next()){
            	String menksoft = rsFrom.getString("menksoft");
            	String mongol = rsFrom.getString("mongol");
            	if( menksoft.startsWith(" ") ) {
            		System.out.println(menksoft);
            		continue;
            	}

        		pstmtTo.setString(1, menksoft);
            	pstmtTo.setString(2, mongol);
            	pstmtTo.setTimestamp(3, new java.sql.Timestamp(dt.getTime()));
            	pstmtTo.setInt(4, ADMIN_ID);
            	pstmtTo.executeUpdate();
            	count++;
            	if( count >= COMMIT_SIZE ) {
            		connTo.commit();
                	count = 0;
            	}
            }
            rsFrom.close();
            stmtFrom.close();
            connectionFrom.close();

            connTo.commit();
            pstmtTo.close();

            connTo.close();

        } catch (Exception e) {
            e.printStackTrace ();
        }
        
    }

	private static void importSainbiligMongolWordCorrectionFromMongolianDictionary() {
        try {
            String driver	= "org.postgresql.Driver";
            Class.forName (driver);

            Connection connTo = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_lang", "languser", "languser1234567890");
            connTo.setAutoCommit(false);

            Statement stmtTo = connTo.createStatement ();
            stmtTo.execute("DELETE FROM sainbilig_mongol ");
            stmtTo.execute("SELECT setval('public.sainbilig_mongol_id_seq', 1, false)");
            stmtTo.close();

            int count = 0;
    		Date dt = new Date();
            PreparedStatement pstmtTo = connTo.prepareStatement("INSERT INTO sainbilig_mongol (sainbilig, mongol, update_date, user_id) VALUES (?,?,?,?) ");

            Connection connectionFrom = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_dictionary", "dicuser", "mongolian1234567890");
            Statement stmtFrom = connectionFrom.createStatement ();
            ResultSet rsFrom = stmtFrom.executeQuery ("SELECT sainbilig, mongol FROM sainbilig_mongol_word ORDER BY sainbilig");
            while(rsFrom.next()){
            	String sainbilig = rsFrom.getString("sainbilig");
            	String mongol = rsFrom.getString("mongol");
            	if( sainbilig.startsWith(" ") ) {
            		System.out.println(sainbilig);
            		continue;
            	}

        		pstmtTo.setString(1, sainbilig);
            	pstmtTo.setString(2, mongol);
            	pstmtTo.setTimestamp(3, new java.sql.Timestamp(dt.getTime()));
            	pstmtTo.setInt(4, ADMIN_ID);
            	pstmtTo.executeUpdate();
            	count++;
            	if( count >= COMMIT_SIZE ) {
            		connTo.commit();
                	count = 0;
            	}
            }
            rsFrom.close();
            stmtFrom.close();
            connectionFrom.close();

            connTo.commit();
            pstmtTo.close();

            connTo.close();

        } catch (Exception e) {
            e.printStackTrace ();
        }
        
    }

	private static void importAlmasMongolWordCorrectionFromMongolianDictionary() {
        try {
            String driver	= "org.postgresql.Driver";
            Class.forName (driver);

            Connection connTo = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_lang", "languser", "languser1234567890");
            connTo.setAutoCommit(false);

            Statement stmtTo = connTo.createStatement ();
            stmtTo.execute("DELETE FROM almas_mongol ");
            stmtTo.execute("SELECT setval('public.almas_mongol_id_seq', 1, false)");
            stmtTo.close();

            int count = 0;
    		Date dt = new Date();
            PreparedStatement pstmtTo = connTo.prepareStatement("INSERT INTO almas_mongol (almas, mongol, update_date, user_id) VALUES (?,?,?,?) ");

            Connection connectionFrom = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mwc", "mwc", "mwc1234567890");
            Statement stmtFrom = connectionFrom.createStatement ();
            ResultSet rsFrom = stmtFrom.executeQuery ("SELECT almas_word as almas,word as mongol FROM almas_word_correction ORDER BY almas_word");
            while(rsFrom.next()){
            	String sainbilig = rsFrom.getString("almas");
            	String mongol = rsFrom.getString("mongol");
            	if( sainbilig.startsWith(" ") ) {
            		System.out.println(sainbilig);
            		continue;
            	}

        		pstmtTo.setString(1, sainbilig);
            	pstmtTo.setString(2, mongol);
            	pstmtTo.setTimestamp(3, new java.sql.Timestamp(dt.getTime()));
            	pstmtTo.setInt(4, ADMIN_ID);
            	pstmtTo.executeUpdate();
            	count++;
            	if( count >= COMMIT_SIZE ) {
            		connTo.commit();
                	count = 0;
            	}
            }
            rsFrom.close();
            stmtFrom.close();
            connectionFrom.close();

            connTo.commit();
            pstmtTo.close();

            connTo.close();

        } catch (Exception e) {
            e.printStackTrace ();
        }
        
    }

	private static void importMongolianDictionaryFromMongolianDictionary() {
        try {

        	Map<String,Integer> map = new HashMap<String,Integer>();
        	map.put("ᠦᠢᠯᠡ",2);
        	map.put("ᠬᠣᠯᠪᠤᠬᠤ",9);
        	map.put("ᠨᠡᠷ᠎ᠡ",1);
        	map.put("ᠲᠣᠭ᠎ᠠ",4);
        	map.put("ᠲᠥᠯᠦᠭᠡᠨ",5);
        	map.put("ᠲᠡᠮᠳᠡᠭ",3);
        	map.put("ᠠᠶᠠᠯᠭ᠎ᠠ",10);
        	map.put("ᠳᠠᠢᠪᠤᠷᠢ",6);
        	map.put("ᠲᠥᠯᠦᠭᠡ",5);
        	map.put("ᠳᠠᠭᠠᠪᠤᠷᠢ",7);
        	map.put("ᠬᠣᠯᠪᠤᠭᠠᠰᠤ",9);
        	map.put("ᠰᠤᠯᠠ",8);
        	map.put("ᠨᠡᠷ᠎ᠠ",1);
        	map.put("ᠠᠶᠠᠯᠭᠤ",10);

    	    String driver	= "org.postgresql.Driver";
            Class.forName (driver);

            Connection connTo = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_lang", "languser", "languser1234567890");
            connTo.setAutoCommit(false);

            Statement stmtTo = connTo.createStatement ();
            stmtTo.execute("DELETE FROM mongol_dictionary ");
            stmtTo.execute("SELECT setval('public.mongol_dictionary_id_seq', 1, false)");
            stmtTo.close();

            int count = 0;
    		Date dt = new Date();
            PreparedStatement pstmtTo = connTo.prepareStatement("INSERT INTO mongol_dictionary (word_type, word, pronunciation, description, word_ambiguous, update_date, user_id) VALUES (?,?,?,?,?,?,?) ");

            Connection connectionFrom = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_dictionary", "dicuser", "mongolian1234567890");
            Statement stmtFrom = connectionFrom.createStatement ();
            ResultSet rsFrom = stmtFrom.executeQuery ("SELECT word_type, word, pronunciation, description FROM mongol_dictionary ORDER BY word,id");
            while(rsFrom.next()){
            	int intWordType = 0;
            	String wordType = rsFrom.getString("word_type");
            	String word = rsFrom.getString("word");
            	String pronunciation = rsFrom.getString("pronunciation");
            	String description = rsFrom.getString("description");
            	if( map.containsKey(wordType) ) {
            		intWordType = map.get(wordType);
            	}

            	pstmtTo.setInt(1, intWordType);
        		pstmtTo.setString(2, word);
            	pstmtTo.setString(3, pronunciation);
            	pstmtTo.setString(4, description);
            	pstmtTo.setString(5, UtilsMongolian.convertMongolWordToAmbiguous(word));
            	pstmtTo.setTimestamp(6, new java.sql.Timestamp(dt.getTime()));
            	pstmtTo.setInt(7, ADMIN_ID);
            	pstmtTo.executeUpdate();
            	count++;
            	if( count >= COMMIT_SIZE ) {
            		connTo.commit();
                	count = 0;
            	}
            }
            rsFrom.close();
            stmtFrom.close();
            connectionFrom.close();

            connTo.commit();
            pstmtTo.close();

            connTo.close();

        } catch (Exception e) {
            e.printStackTrace ();
        }
        
    }

	private static void importMongolianDictionaryPhraseFromMongolianDictionary() {
        try {
    	    String driver	= "org.postgresql.Driver";
            Class.forName (driver);

            Connection connTo = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_lang", "languser", "languser1234567890");
            connTo.setAutoCommit(false);

            Statement stmtTo = connTo.createStatement ();
            stmtTo.execute("DELETE FROM mongol_dictionary_phrase ");
            stmtTo.execute("SELECT setval('public.mongol_dictionary_phrase_id_seq', 1, false)");
            Map<String,Long> map = new HashMap<String,Long>();
            ResultSet rsTo = stmtTo.executeQuery ("SELECT word, word_other, id FROM mongol_dictionary ORDER BY word,id");
            while(rsTo.next()){
            	String word = rsTo.getString("word");
            	String wordOther = rsTo.getString("word_other");
            	long id = rsTo.getLong("id");
            	map.put(word, id);
            	if( wordOther != null && wordOther.trim().length() > 0 ) {
                	map.put(wordOther, id);
            	}
            }
            rsTo.close();
            stmtTo.close();

            int count = 0;
    		Date dt = new Date();

            PreparedStatement pstmtTo = connTo.prepareStatement("INSERT INTO mongol_dictionary_phrase (word_id, phrase, description, update_date, user_id) VALUES (?,?,?,?,?) ");

            Connection connectionFrom = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_dictionary", "dicuser", "mongolian1234567890");
            Statement stmtFrom = connectionFrom.createStatement ();
            
            Map<String,Long> mapPhrase = new HashMap<String,Long>();
            ResultSet rsFrom = stmtFrom.executeQuery ("SELECT phrase, description FROM mongol_dictionary_phrase ORDER BY phrase,id");
            while(rsFrom.next()){

            	String phrase = rsFrom.getString("phrase");
            	if( mapPhrase.containsKey(phrase) ) {
            		continue;
            	}
            	mapPhrase.put(phrase, null);

               	long wordId = 0;
            	
            	String [] words = phrase.split(" ");
            	words = words[0].split("\u202F");
            	if( map.containsKey(words[0]) ) {
            		wordId = map.get(words[0]);
            	}
            	String description = rsFrom.getString("description");

            	pstmtTo.setLong(1, wordId);
        		pstmtTo.setString(2, phrase);
            	pstmtTo.setString(3, description);
            	pstmtTo.setTimestamp(4, new java.sql.Timestamp(dt.getTime()));
            	pstmtTo.setInt(5, ADMIN_ID);
            	pstmtTo.executeUpdate();
            	count++;
            	if( count >= COMMIT_SIZE ) {
            		connTo.commit();
                	count = 0;
            	}
            }
            rsFrom.close();
            stmtFrom.close();
            connectionFrom.close();

            connTo.commit();
            pstmtTo.close();

            connTo.close();

        } catch (Exception e) {
            e.printStackTrace ();
        }
        
    }

	private static void importCyrillicDictionaryPhraseFromMongolianDictionary() {
        try {
    	    String driver	= "org.postgresql.Driver";
            Class.forName (driver);

            Connection connTo = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_lang", "languser", "languser1234567890");
            connTo.setAutoCommit(false);

            Statement stmtTo = connTo.createStatement ();
            stmtTo.execute("DELETE FROM cyrillic_dictionary ");
            stmtTo.execute("SELECT setval('public.cyrillic_dictionary_id_seq', 1, false)");
            stmtTo.close();

            int count = 0;
    		Date dt = new Date();

            PreparedStatement pstmtTo = connTo.prepareStatement("INSERT INTO cyrillic_dictionary (dic_type, cyrillic, mongol, description, update_date, user_id) VALUES (?,?,?,?,?,?) ");

            Connection connectionFrom = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_dictionary", "dicuser", "mongolian1234567890");
            Statement stmtFrom = connectionFrom.createStatement ();
            
            StringBuffer sql = new StringBuffer();
            sql.append( "SELECT 1 as dic_type, word as cyrillic, mongol_word as mongol, description FROM cyrillic_mongol_dic " );
            sql.append(" UNION ALL ");
            sql.append( "SELECT 2 as dic_type, word as cyrillic, mongol_word as mongol, description FROM cyrillic_dic_huraangui " );
            sql.append(" UNION ALL ");
            sql.append( "SELECT 3 as dic_type, word as cyrillic, mongol_word as mongol, description FROM cyrillic_dic_cebel " );
            ResultSet rsFrom = stmtFrom.executeQuery (sql.toString());
            while(rsFrom.next()){

            	pstmtTo.setInt(1, rsFrom.getInt("dic_type"));
        		pstmtTo.setString(2, rsFrom.getString("cyrillic"));
        		pstmtTo.setString(3, rsFrom.getString("mongol"));
        		pstmtTo.setString(4, rsFrom.getString("description"));
            	pstmtTo.setTimestamp(5, new java.sql.Timestamp(dt.getTime()));
            	pstmtTo.setInt(6, ADMIN_ID);
            	pstmtTo.executeUpdate();
            	count++;
            	if( count >= COMMIT_SIZE ) {
            		connTo.commit();
                	count = 0;
            	}
            }
            rsFrom.close();
            stmtFrom.close();
            connectionFrom.close();

            connTo.commit();
            pstmtTo.close();

            connTo.close();

        } catch (Exception e) {
            e.printStackTrace ();
        }
        
    }

	private static void importMongolChineseDictionaryPhraseFromMongolianDictionary() {
        try {
    	    String driver	= "org.postgresql.Driver";
            Class.forName (driver);

            Connection connTo = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_lang", "languser", "languser1234567890");
            connTo.setAutoCommit(false);

            Statement stmtTo = connTo.createStatement ();
            stmtTo.execute("DELETE FROM vertical_dictionary ");
            stmtTo.execute("SELECT setval('public.vertical_dictionary_id_seq', 1, false)");
            stmtTo.close();

            int count = 0;
    		Date dt = new Date();

            PreparedStatement pstmtTo = connTo.prepareStatement("INSERT INTO vertical_dictionary (dic_type, word, pronunciation, description, word_ambiguous, update_date, user_id) VALUES (?,?,?,?,?,?,?) ");

            Connection connectionFrom = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_dictionary", "dicuser", "mongolian1234567890");
            Statement stmtFrom = connectionFrom.createStatement ();
            
            StringBuffer sql = new StringBuffer();
            sql.append( "SELECT 1 as dic_type, word, null as pronunciation, word_description as description FROM mongol_chinese_dick2 " );
            sql.append(" UNION ALL ");
            sql.append( "SELECT 2 as dic_type, chinese_word as word, pronunciation, description FROM chinese_mongol_dictionary " );
            sql.append(" UNION ALL ");
            sql.append( "SELECT 3 as dic_type, chinese as word, pin_yin as pronunciation, mongol as description FROM cheng_yu " );
            sql.append(" UNION ALL ");
            sql.append( "SELECT 4 as dic_type, chinese as word, null as pronunciation, mongol as description FROM chinese_english_mongol_dictionary " );
            ResultSet rsFrom = stmtFrom.executeQuery (sql.toString());
            while(rsFrom.next()){
            	String word = rsFrom.getString("word");
            	pstmtTo.setInt(1, rsFrom.getInt("dic_type"));
        		pstmtTo.setString(2, word);
        		pstmtTo.setString(3, rsFrom.getString("pronunciation"));
        		pstmtTo.setString(4, rsFrom.getString("description"));
        		pstmtTo.setString(5, UtilsMongolian.convertMongolWordToAmbiguous(word));
            	pstmtTo.setTimestamp(6, new java.sql.Timestamp(dt.getTime()));
            	pstmtTo.setInt(7, ADMIN_ID);
            	pstmtTo.executeUpdate();
            	count++;
            	if( count >= COMMIT_SIZE ) {
            		connTo.commit();
                	count = 0;
            	}
            }
            rsFrom.close();
            stmtFrom.close();
            connectionFrom.close();

            connTo.commit();
            pstmtTo.close();

            connTo.close();

        } catch (Exception e) {
            e.printStackTrace ();
        }
        
    }

	private static void importCyrillicBigDictionaryPhraseFromFile() {
		
		Map<String,String> map = new HashMap<String,String>();
			map.put("А",null);
			map.put("Б",null);
			map.put("В",null);
			map.put("Г",null);
			map.put("Д",null);
			map.put("Е",null);
			map.put("Ё",null);
			map.put("Ж",null);
			map.put("З",null);
			map.put("И",null);
			map.put("К",null);
			map.put("Л",null);
			map.put("М",null);
			map.put("Н",null);
			map.put("О",null);
			map.put("Ө",null);
			map.put("Р",null);
			map.put("С",null);
			map.put("Т",null);
			map.put("У",null);
			map.put("Ү",null);
			map.put("Ф",null);
			map.put("Х",null);
			map.put("Ц",null);
			map.put("Ч",null);
			map.put("Ш",null);
			map.put("Э",null);
			map.put("Ю",null);
			map.put("Я",null);
			map.put("П",null);
        try {
    	    String driver	= "org.postgresql.Driver";
            Class.forName (driver);

            Connection connTo = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_lang", "languser", "languser1234567890");
            connTo.setAutoCommit(false);

            Statement stmtTo = connTo.createStatement ();
            stmtTo.execute("DELETE FROM cyrillic_big_dictionary ");
            stmtTo.close();

            int count = 0;
    		Date dt = new Date();

            PreparedStatement pstmtTo = connTo.prepareStatement("INSERT INTO cyrillic_big_dictionary (id, parent_id, word, description, update_date, user_id) VALUES (?,?,?,?,?,?) ");

    		File aFile = new File("O://toli/CyrillicDictionary.txt");
    		try {
    			BufferedReader input = new BufferedReader(new FileReader(aFile));
    			try {
    				String line = null;
    				while ((line = input.readLine()) != null) {
    					System.out.println(line);
						String[] items = line.split("\t");
						if( items.length < 3 ) {
							continue;
						}
		            	pstmtTo.setLong(1, Long.valueOf(items[0]));
		            	if( map.containsKey(items[1].substring(0,1)) ) {
			        		pstmtTo.setLong(2, 0L);
		            	} else {
			        		pstmtTo.setLong(2, -1);
		            	}
		        		pstmtTo.setString(3, items[1].toLowerCase());
		        		pstmtTo.setString(4, items[2]);
		            	pstmtTo.setTimestamp(5, new java.sql.Timestamp(dt.getTime()));
		            	pstmtTo.setInt(6, ADMIN_ID);
		            	pstmtTo.executeUpdate();
		            	count++;
		            	if( count >= COMMIT_SIZE ) {
		            		connTo.commit();
		                	count = 0;
		            	}
    				}
    			} finally {
    				input.close();
    			}
    		} catch (IOException ex) {
    			ex.printStackTrace();
    		}

            connTo.commit();
            pstmtTo.close();

            connTo.close();

        } catch (Exception e) {
            e.printStackTrace ();
        }
        
    }

	private static void updateCyrillicBigDictionaryWords() {
		
        try {
    	    String driver	= "org.postgresql.Driver";
            Class.forName (driver);

            Connection connTo = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_lang", "languser", "languser1234567890");
            connTo.setAutoCommit(false);

            int count = 0;

            PreparedStatement pstmtTo = connTo.prepareStatement("UPDATE cyrillic_big_dictionary set parent_id=-2 WHERE id=? ");

    		File aFile = new File("O://toli/CyrillicDictionaryWords.txt");
    		try {
    			BufferedReader input = new BufferedReader(new FileReader(aFile));
    			try {
    				String line = null;
    				while ((line = input.readLine()) != null) {
    					System.out.println(line);
						String[] items = line.split("\t");
		            	pstmtTo.setLong(1, Long.valueOf(items[0]));
		            	pstmtTo.executeUpdate();
		            	count++;
		            	if( count >= COMMIT_SIZE ) {
		            		connTo.commit();
		                	count = 0;
		            	}
    				}
    			} finally {
    				input.close();
    			}
    		} catch (IOException ex) {
    			ex.printStackTrace();
    		}

            connTo.commit();
            pstmtTo.close();

            connTo.close();

        } catch (Exception e) {
            e.printStackTrace ();
        }
        
    }

	private static void updateCyrillicBigDictionaryPhrases() {
		
		String DETAIL_URL = "https://mongoltoli.mn/dictionary/detail/";

		try {
    	    String driver	= "org.postgresql.Driver";
            Class.forName (driver);

            Connection connTo = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_lang", "languser", "languser1234567890");
            connTo.setAutoCommit(false);

            PreparedStatement pstmtTo = connTo.prepareStatement("UPDATE cyrillic_big_dictionary set parent_id=? WHERE id=? ");
            PreparedStatement pstmtTo2 = connTo.prepareStatement("UPDATE cyrillic_big_dictionary set parent_id=0,mongol_org=? WHERE id=? ");

            Connection connectionFrom = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_lang", "languser", "languser1234567890");
            Statement stmtFrom = connectionFrom.createStatement ();
            
            StringBuffer sql = new StringBuffer();
            sql.append( "SELECT id FROM cyrillic_big_dictionary WHERE parent_id=-2 ORDER BY id " );
            ResultSet rsFrom = stmtFrom.executeQuery (sql.toString());
            while(rsFrom.next()){
            	Long parentId = rsFrom.getLong("id");

				Document docDetail = Jsoup.connect(DETAIL_URL + parentId)
				.userAgent("Mozilla/5.0 (Windows NT 6.1; Win64; x64; rv:64.0) Gecko/20100101 Firefox/64.0")
				.timeout(30 * 1000).validateTLSCertificates(false).get();

				String mongol = null;
				if ( docDetail.select("div.mscriptout").first() != null ) {
					mongol = docDetail.select("div.mscriptout").first().select("input[type=text]").first().val();
				}
				System.out.println(parentId + " / " + mongol);
				Element elementDetail = docDetail.select("table[class=table]").first();
				if( elementDetail != null ) {
					Elements elementsDetail = elementDetail.select("tr");
					if (!elementsDetail.isEmpty()) {
						for (Element detail : elementsDetail) {
							String phraseId = detail.select("a").first().attr("abs:href").replace(DETAIL_URL, "");
			            	pstmtTo.setLong(1, parentId);
			        		pstmtTo.setLong(2, Long.valueOf(phraseId));
			            	pstmtTo.executeUpdate();
			            	System.out.println(parentId + " / " + phraseId );
						}
					}
				}

            	pstmtTo2.setString(1 , mongol);
            	pstmtTo2.setLong(2, parentId);
            	pstmtTo2.executeUpdate();
        		connTo.commit();
            }
            rsFrom.close();
            stmtFrom.close();
            connectionFrom.close();

            connTo.commit();
            pstmtTo.close();

            connTo.close();

        } catch (Exception e) {
            e.printStackTrace ();
        }
        
    }

	private static void updateCyrillicBigDictionaryMongol() {
		
		try {
    	    String driver	= "org.postgresql.Driver";
            Class.forName (driver);

            Connection connTo = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_lang", "languser", "languser1234567890");
            connTo.setAutoCommit(false);

            PreparedStatement pstmtTo = connTo.prepareStatement("UPDATE cyrillic_big_dictionary set mongol=? WHERE id=? ");

            Connection connectionFrom = DriverManager.getConnection("jdbc:postgresql://127.0.0.1/mongolian_lang", "languser", "languser1234567890");
            Statement stmtFrom = connectionFrom.createStatement ();
            
            StringBuffer sql = new StringBuffer();
            sql.append( "SELECT id,mongol_org FROM cyrillic_big_dictionary WHERE mongol_org IS NOT NULL ORDER BY id " );
            ResultSet rsFrom = stmtFrom.executeQuery (sql.toString());
            while(rsFrom.next()){
            	Long id = rsFrom.getLong("id");
				String mongol = rsFrom.getString("mongol_org");
				mongol = mongol.replaceAll("ᠠᠶᠢ", "ᠠᠢ");
				mongol = mongol.replaceAll("ᠡᠶᠢ", "ᠡᠢ");
				mongol = mongol.replaceAll("ᠧᠶᠢ", "ᠧᠢ");
				mongol = mongol.replaceAll("ᠣᠶᠢ", "ᠣᠢ");
				mongol = mongol.replaceAll("ᠤᠶᠢ", "ᠤᠢ");
				mongol = mongol.replaceAll("ᠥᠶᠢ", "ᠥᠢ");
				mongol = mongol.replaceAll("ᠦᠶᠢ", "ᠦᠢ");

				mongol = mongol.replaceAll("ᠨᠶᠢ", "ᠨᠢᠢ");
				mongol = mongol.replaceAll("ᠨ᠋ᠶᠢ", "ᠨᠢᠢ");
				mongol = mongol.replaceAll("ᠪᠶᠢ", "ᠪᠢᠢ");
				mongol = mongol.replaceAll("ᠫᠶᠢ", "ᠫᠢᠢ");
				mongol = mongol.replaceAll("ᠬᠶᠢ", "ᠬᠢᠢ");
				mongol = mongol.replaceAll("ᠭᠶᠢ", "ᠭᠢᠢ");
				mongol = mongol.replaceAll("ᠮᠶᠢ", "ᠮᠢᠢ");
				mongol = mongol.replaceAll("ᠯᠶᠢ", "ᠯᠢᠢ");
				mongol = mongol.replaceAll("ᠰᠶᠢ", "ᠰᠢᠢ");
				mongol = mongol.replaceAll("ᠱᠶᠢ", "ᠱᠢᠢ");
				mongol = mongol.replaceAll("ᠲᠶᠢ", "ᠲᠢᠢ");
				mongol = mongol.replaceAll("ᠳᠶᠢ", "ᠳᠢᠢ");
				mongol = mongol.replaceAll("ᠶᠶᠢ", "ᠶᠢᠢ");
				mongol = mongol.replaceAll("ᠷᠶᠢ", "ᠷᠢᠢ");
				mongol = mongol.replaceAll("ᠴᠶᠢ", "ᠴᠢᠢ");
				mongol = mongol.replaceAll("ᠵᠶᠢ", "ᠵᠢᠢ");

				mongol = mongol.replaceAll("ᠶ᠋", "ᠶ");
				if ( mongol.endsWith("ᠶ") ) {
					mongol = mongol.substring(0,mongol.length() - 1) + "ᠢ";
				}

            	pstmtTo.setString(1 , mongol);
            	pstmtTo.setLong(2, id);
            	pstmtTo.executeUpdate();
        		connTo.commit();
        		System.out.println(id + " / " + mongol);
            }
            rsFrom.close();
            stmtFrom.close();
            connectionFrom.close();

            connTo.commit();
            pstmtTo.close();

            connTo.close();

        } catch (Exception e) {
            e.printStackTrace ();
        }
        
    }

}
