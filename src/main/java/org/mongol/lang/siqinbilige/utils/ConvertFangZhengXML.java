package org.mongol.lang.siqinbilige.utils;

import java.text.CharacterIterator;
import java.text.StringCharacterIterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ConvertFangZhengXML {

	@SuppressWarnings("serial")
	public static final Map<String , String> WORD_TYPE_MAP = new LinkedHashMap<String , String>() {{
	    put("1",	"ᠨᠡᠷ᠎ᠡ ᠦᠭᠡ");
	    put("2",	"ᠦᠢᠯᠡ ᠦᠭᠡ");
	    put("3",	"ᠲᠡᠮᠳᠡᠭ ᠦᠭᠡ");
	    put("4",	"ᠲᠣᠭᠠᠨ᠎ᠤ ᠦᠭᠡ");
	    put("5",	"ᠲᠥᠯᠦᠭᠡᠨ᠎ᠦ ᠦᠭᠡ");
	    put("6",	"ᠳᠠᠢᠪᠤᠷᠢ ᠦᠭᠡ");
	    put("7",	"ᠳᠠᠭᠠᠪᠤᠷᠢ ᠦᠭᠡ");
	    put("8",	"ᠰᠤᠯᠠ ᠦᠭᠡ");
	    put("9",	"ᠬᠣᠯᠪᠤᠬᠤ ᠦᠭᠡ");
	    put("10",	"ᠠᠶᠠᠯᠭ᠎ᠠ ᠦᠭᠡ");
	    put("0",	"ᠮᠡᠳᠡᠬᠦ ᠦᠭᠡᠢ");
	}};
	
	public static final String SUFFIX_BAV			= "ᠪᠠᠤ";
	public static final String SUFFIX_BAV_CORRECT	= "ᠪᠠ ᠤᠤ";
	public static final String SUFFIX_BEU			= "ᠪᠡᠦ";
	public static final String SUFFIX_BEU_CORRECT	= "ᠪᠡ ᠦᠦ";
	public static final String SUFFIX_NAV			= "ᠨᠠᠤ";
	public static final String SUFFIX_NAV_CORRECT	= "ᠨ᠎ᠠ ᠤᠤ";
	public static final String SUFFIX_NEU			= "ᠨᠡᠦ";
	public static final String SUFFIX_NEU_CORRECT	= "ᠨ᠎ᠡ ᠦᠦ";

	public static final String WORD_BISIU			= "ᠪᠢᠰᠢᠦ";
	public static final String WORD_BISIU_CORRECT	= "ᠪᠢᠰᠢ ᠦᠦ";
	public static final String WORD_BILEU			= "ᠪᠢᠯᠢᠦ";
	public static final String WORD_BILEU_CORRECT	= "ᠪᠢᠯᠡ ᠦᠦ";

	public static final char NIRVGV	= 0x180A;
	public static final char FVS1	= 0x180B;
	public static final char FVS2	= 0x180C;
	public static final char FVS3	= 0x180D;
	public static final char MVS	= 0x180E;
	public static final char ZWNJ	= 0x200C;
	public static final char ZWJ	= 0x200D;
	public static final char NNBSP	= 0x202F;

	public static final String [][] ROMAN_MONGOL_TABLE = {
		{"*","\u180A"}, 
		{"+","\u180B"},
		{",","\u180C"},
		{"-","\u180D"},
		{".","\u180E"},
		{"0","\u202F"},

		{"1","\u1820"},
		{"2","\u1821"},
		{"3","\u1822"},
		{"4","\u1823"},
		{"5","\u1824"},
		{"6","\u1825"},
		{"7","\u1826"},
		{"8","\u1827"},

		{"9","\u1828"},
		{"a","\u1829"},
		{"b","\u182A"},
		{"c","\u182B"},
		{"d","\u182C"},
		{"e","\u182D"},
		{"f","\u182E"},
		{"g","\u182F"},
		{"h","\u1830"},
		{"i","\u1831"},
		{"j","\u1832"},
		{"k","\u1833"},
		{"l","\u1834"},
		{"m","\u1835"},
		{"n","\u1836"},
		{"o","\u1837"},
		{"p","\u1838"},

		{"q","\u1839"},
		{"r","\u183A"},
		{"s","\u183B"},
		{"t","\u183C"},
		{"u","\u183D"},
		{"v","\u183E"},
		{"w","\u183F"},
		{"x","\u1840"},
		{"y","\u1841"},
		{"z","\u1842"}
	};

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

	public static String getLatin( String word, boolean isAmbiguous ) {

		if( word == null || word.trim().length() <= 0 ) {
			return word;
		}

		StringBuffer sb = new StringBuffer();
		for (int j = 0; j < word.length(); j++){
			char oneChar = word.charAt(j);
			if( oneChar >= 0x1820 && oneChar <= 0x1842 ) {
				if( MONGOL_LATIN_MAP.containsKey(String.valueOf(oneChar))) {
					sb.append(MONGOL_LATIN_MAP.get(String.valueOf(oneChar)));
				}
			}
		}
		
		String latin = sb.toString();
		if( isAmbiguous ) {
			latin = getAmbiguous(latin);
		}

		return latin;
	}
	
	public static String getAmbiguous( String word ) {

		if( word == null || word.trim().length() <= 0 ) {
			return word;
		}

		StringBuffer sb = new StringBuffer();
		int len = word.length();
		for (int i = 0; i < len; i++){
			char oneChar = word.charAt(i);
			char next = ' ';
			if( i<(len-1) ) {
				next = word.charAt(i+1);
			}
			if( oneChar == 'q' || oneChar == 'v' ) {
				sb.append("[qv]");
			} else if( oneChar == 'o' || oneChar == 'u' ) {
				sb.append("[ou]");
			} else if( ( oneChar == 'h' || oneChar == 'g' ) && ( next == 'e' || next == 'i' || next == 'o' || next == 'u' ) ) {
				sb.append("[hg]");
			} else if( oneChar == 's' || oneChar == 'x' ) {
				sb.append("[sx]");
			} else if( oneChar == 't' || oneChar == 'd' ) {
				sb.append("[td]");
			} else {
				sb.append(String.valueOf(oneChar));
			}
		}

		return sb.toString();
	}
	
	public static boolean isMonglianVowel( char character ) {
		boolean result = false;

		if ( ( character >= 0x1820 ) && ( character <= 0x1827 ) ) {
			result = true;
		}

		return result;
	}

	public static boolean isMonglianCharacter( char character, boolean includeNNBSP ) {
		boolean result = false;

		if ( ( character >= 0x1820 ) && ( character <= 0x1842 ) ) {
			result = true;
		} else if ( character == NIRVGV ) {
			result = true;
		} else if ( character == MVS ) {
			result = true;
		} else if ( character == FVS1 || character == FVS2 || character == FVS3 ) {
			result = true;
		} else if ( character == ZWJ ) {
			result = true;
		} else if ( character == NNBSP ) {
			if ( includeNNBSP ) {
				result = true;
			} else {
				result = false;
			}
		}

		return result;
	}

	static public String checkMongolianWords( String lineOfText, MongolWordMap mongolWordMap) {
		CharacterIterator it = new StringCharacterIterator(lineOfText);
		StringBuilder sbLine = new StringBuilder();
		StringBuilder sb = new StringBuilder();
		for (char ch=it.first(); ch != CharacterIterator.DONE; ch=it.next()) {
			if ( isMonglianCharacter( ch,true ) ) {
				sb.append( ch );
			} else {
				if ( sb.length() > 0 ) {
					String [] words = UtilsMongolianDagabvri.splitWithDagabvri(sb.toString());
					for (int i = 0; i < words.length; i++) {
						if( i > 0 ) {
							sbLine.append( UtilsMongolianDagabvri.DAGABVRI_SEPARATOR_MVS );
						}
						if ( mongolWordMap.map.containsKey( words[i] ) ) {
							sbLine.append( words[i] );
						} else {
							sbLine.append( "<span class=\"checked\">" + words[i] + "</span>" );
						}
					}
					sb = new StringBuilder("");
				}
				if( "\r".equals(String.valueOf(ch)) ) {
					sbLine.append( "<br>" );
				} else if( "\n".equals(String.valueOf(ch)) ) {
				} else if( "  ".equals(String.valueOf(ch)) ) {
					sbLine.append( "&nbsp;&nbsp;" );
				} else {
					sbLine.append( ch );
				}
			}
		}
		if ( sb.length() > 0 ) {
			String [] words = UtilsMongolianDagabvri.splitWithDagabvri(sb.toString());
			for (int i = 0; i < words.length; i++) {
				if ( mongolWordMap.map.containsKey( words[i] ) ) {
					sbLine.append( words[i] );
				} else {
					sbLine.append( "<span class=\"checked\">" + words[i] + "</span>" );
				}
			}
			sb = new StringBuilder("");
		}

		return sbLine.toString();
	}

	static public String correctMongolianWords( String lineOfText, MongolMap mapCorrection ) {

		if( lineOfText == null || lineOfText.trim().length() <= 0 ) {
			return lineOfText;
		}

		if( mapCorrection == null ) {
			mapCorrection = new MongolMap();
		}
		
		Map<String,String> mapDagabvri = UtilsMongolianDagabvri.getDagabvriMap();
//		mapDagabvri.remove(UtilsMongolianDagabvri.DAGAN);
//		mapDagabvri.remove(UtilsMongolianDagabvri.TUR);
//		mapDagabvri.remove(UtilsMongolianDagabvri.YIN);
		
		StringBuilder sbLine = new StringBuilder();
		StringBuilder sb = new StringBuilder();
		int len = lineOfText.length();
		for (int i=0; i<len; i++) {
			char ch = lineOfText.charAt(i);
			char prevPrev = ' ';
			if( i>1 ) {
				prevPrev = lineOfText.charAt(i-2);
			}
			char prev = ' ';
			if( i>0 ) {
				prev = lineOfText.charAt(i-1);
			}
			char next = ' ';
			if( i<(len-1) ) {
				next = lineOfText.charAt(i+1);
			}
			char nextNext = ' ';
			if( i<(len-2) ) {
				nextNext = lineOfText.charAt(i+2);
			}
			if ( isMonglianCharacter( ch,false ) ) {
				if( ch == ZWJ  ) {
					sb.append( (char)0x180A );
				} else if( ch == MVS ) {
					if ( ( next == 0x1820 || next == 0x1821 ) ) {
						if( nextNext < 0x1820 || nextNext > 0x1842 ) {
							sb.append( ch );
							sb.append( next );
							i++;
						} else {
							if ( sb.length() > 0 ) {
								String word = convertWordOldToNew( sb.toString() );
								if ( mapCorrection.containsKey( word ) ) {
									word = mapCorrection.get( word );
								}
								if( word != null && word.trim().length() > 0 ) {
									if(  mapDagabvri.containsKey(word) || word.charAt(0) == MVS ) {
										if( sbLine.length() > 0 ) {
											char lastChar = sbLine.charAt(sbLine.length()-1);
											if( lastChar != MVS && lastChar != NNBSP && word.charAt(0) != MVS) {
												word = MVS + word;
											}
										} else {
											if( word.charAt(0) != MVS ) {
												word = MVS + word;
											}
										}
										sbTrim(sbLine);
									}
								}
								sbLine.append( word );
								sb = new StringBuilder("");
							}
							sbLine.append( ch );
						}
					} else {
						if ( sb.length() > 0 ) {
							String word = convertWordOldToNew( sb.toString() );
							if ( mapCorrection.containsKey( word ) ) {
								word = mapCorrection.get( word );
							}
							if( word != null && word.trim().length() > 0 ) {
								if(  mapDagabvri.containsKey(word) || word.charAt(0) == MVS ) {
									if( sbLine.length() > 0 ) {
										char lastChar = sbLine.charAt(sbLine.length()-1);
										if( lastChar != MVS && lastChar != NNBSP && word.charAt(0) != MVS ) {
											word = MVS + word;
										}
									} else {
										if( word.charAt(0) != MVS ) {
											word = MVS + word;
										}
									}
									sbTrim(sbLine);
								}
							}
							sbLine.append( word );
							sb = new StringBuilder("");
						}
						if( next >= 0x1820 && next <= 0x1842 ) {
							sbTrim(sbLine);
							sbLine.append( ch );
						}
					}
				} else {
					sb.append( ch );
				}
			} else {
				if( ( ch == 0x0020 || ch == 0x0082 ) && next == MVS ) {
					continue;
				}
				if( ch == 0x0020 && prev == MVS && (next == 0x1820 || next == 0x1821 ) ) {
					continue;
				}
				if( ch == 0xFEFF ) {
					continue;
				}
				if ( sb.length() > 0 ) {
					String word = convertWordOldToNew( sb.toString() );
					if ( mapCorrection.containsKey( word ) ) {
						word = mapCorrection.get( word );
					}
					if(  word != null && word.trim().length() > 0 && (mapDagabvri.containsKey(word) || word.charAt(0) == MVS )) {
						if( sbLine.length() > 0 ) {
							sbTrim(sbLine);
							if( sbLine.length() > 0 ) {
								char lastChar = sbLine.charAt(sbLine.length()-1);
								if( lastChar != MVS && lastChar != NNBSP && word.charAt(0) != MVS ) {
									word = MVS + word;
								}
							}
						} else {
							if( word.charAt(0) != MVS ) {
								word = MVS + word;
							}
						}
					}
					sbLine.append( word );
					sb = new StringBuilder("");
				}

				if( ch == 0x200C || ch == 0xFFFD ) {
					sbLine.append( " " );
				} else if( ch == NNBSP ) {
					if( next >= 0x1820 && next <= 0x1842 ) {
						sbTrim(sbLine);
						sbLine.append( (char)0x180E );
					}
				} else if( ch == 0x1802 || ch == 0x1803 ) {
					sbTrim(sbLine);
					sbLine.append( ch );
				} else if( ch == 0xFE10 ) {
					sbLine.append( (char)0xFF0C );// ，
				} else if( ch == 0xFE11 ) {
					sbLine.append( (char)0x3001 );// 、
				} else if( ch == 0xFE12 ) {
					sbLine.append( (char)0x3002 );// 。
				} else if( ch == 0xFE14 ) {
					sbLine.append( (char)0xFF1B );
				} else if( ch == 0xFE15 ) {
					sbLine.append( (char)0xFF01 );// ！
				} else if( ch == 0xFE16 ) {
					sbLine.append( (char)0xFF1F );// ？
				} else if( ch == 0xFE19 ) {
					sbLine.append( (char)0x1801 );// ᠁
				} else if( ch == 0xFE31 ) {
					sbLine.append( (char)0xFF0D );// 〡
				} else if( ch == 0xFE35 ) {
					sbLine.append( (char)0xFF08 );// （
				} else if( ch == 0xFE36 ) {
					sbLine.append( (char)0xFF09 );// ）
				} else if( ch == 0xFE3D ) {
					sbLine.append( (char)0x300A );// 《
				} else if( ch == 0xFE3E ) {
					sbLine.append( (char)0x300B );// 》
				} else if( ch == 0xFE3F ) {
					sbLine.append( (char)0x3008 );// 〈
				} else if( ch == 0xFE40 ) {
					sbLine.append( (char)0x3009 );// 〉
				} else if( ch == 0xFE41 ) {
					sbLine.append( (char)0x300C );// 「
				} else if( ch == 0xFE42 ) {
					sbLine.append( (char)0x300D );// 」
				} else if( ch == 0xFE43 ) {
					sbLine.append( (char)0x300E );// 『
				} else if( ch == 0xFE44 ) {
					sbLine.append( (char)0x300F );// 』
				} else if( ch == 0xFE47 ) {
					sbLine.append( (char)0x3010 );// 【
				} else if( ch == 0xFE48 ) {
					sbLine.append( (char)0x3011 );// 】
				} else if( ch == 0xFF01 ) {
					sbLine.append( (char)0x0021 );
				} else if( ch == 0xFF1A ) {
					sbLine.append( (char)0x003A );
				} else if( ch == 0xFF1B ) {
					sbLine.append( (char)0x003B );
				} else if( ch == 0xFF1F ) {
					sbLine.append( (char)0x003F );
				} else {
					sbLine.append( ch );
				}
			}
		}
		if ( sb.length() > 0 ) {
			String word = convertWordOldToNew( sb.toString() );
			if ( mapCorrection.containsKey( word ) ) {
				word = mapCorrection.get( word );
			}
			if( word != null && word.trim().length() > 0 ) {
				if(  mapDagabvri.containsKey(word) || word.charAt(0) == MVS ) {
					if( sbLine.length() > 0 ) {
						char lastChar = sbLine.charAt(sbLine.length()-1);
						if( lastChar != MVS && lastChar != NNBSP && word.charAt(0) != MVS ) {
							word = MVS + word;
						}
					} else {
						if( word.charAt(0) != MVS ) {
							word = MVS + word;
						}
					}
					sbTrim(sbLine);
				}
			} else {
				// System.out.println("["+word+"]");
			}
			sbLine.append( word );
			sb = new StringBuilder("");
		}

		return correctMongolianDagabvri(sbLine.toString());
	}

	public static void sbTrim( StringBuilder sb ) {
	    while (sb.length() > 0 && ' ' == sb.charAt(sb.length() - 1) ) {
	    	sb.deleteCharAt(sb.length() - 1);
	    }
	}

	public static String correctMongolianDagabvri( String lineOfText) {
		if ( lineOfText == null ) return lineOfText;
		CharacterIterator it = new StringCharacterIterator(lineOfText);
		StringBuilder sbLine = new StringBuilder();
		StringBuilder sb = new StringBuilder();
		for (char ch=it.first(); ch != CharacterIterator.DONE; ch=it.next()) {
			if ( isMonglianCharacter( ch,true ) ) {
				sb.append( ch );
			} else {
				if ( sb.length() > 0 ) {
					String word = sb.toString(); 
					sbLine.append( UtilsMongolianDagabvri.correctDagabvri( word ) );
					sb = new StringBuilder("");
				}
				sbLine.append( ch );
			}
		}
		if ( sb.length() > 0 ) {
			String word = sb.toString(); 
			sbLine.append( UtilsMongolianDagabvri.correctDagabvri( word ) );
			sb = new StringBuilder("");
		}

		return sbLine.toString();
	}

	static public String [] getMongolianWords( String lineOfText, boolean isFromMenksoft ) {
		String [] words = null;
		Map<String,String> map = new HashMap<String,String>();
		List<String> list = new ArrayList<String>();

		CharacterIterator it = new StringCharacterIterator(lineOfText);
		StringBuilder sb = new StringBuilder();
		int len = lineOfText.length();
		for (int i=0; i<len; i++) {
			char ch = lineOfText.charAt(i);
			char prevPrev = ' ';
			if( i>1 ) {
				prevPrev = lineOfText.charAt(i-2);
			}
			char prev = ' ';
			if( i>0 ) {
				prev = lineOfText.charAt(i-1);
			}
			char next = ' ';
			if( i<(len-1) ) {
				next = lineOfText.charAt(i+1);
			}
			char nextNext = ' ';
			if( i<(len-2) ) {
				nextNext = lineOfText.charAt(i+2);
			}
			if ( isMonglianCharacter( ch,false ) ) {
				if( ch == ZWJ  ) {
					sb.append( (char)0x180A );
				} else {
					sb.append( ch );
				}
			} else {
				if ( sb.length() > 0 ) {
					String word = convertWordOldToNew( sb.toString() );
					String [] subWords = UtilsMongolianDagabvri.splitWithDagabvri(word);
					for (int j=0;j<subWords.length;j++) {
						if ( !map.containsKey( subWords[j] ) ) {
							map.put(subWords[j], null);
							list.add( subWords[j] );
						}
					}
					sb = new StringBuilder("");
				}
			}
		}
		if ( sb.length() > 0 ) {
			String word = convertWordOldToNew( sb.toString() );
			String [] subWords = UtilsMongolianDagabvri.splitWithDagabvri(word);
			for (int j=0;j<subWords.length;j++) {
				if ( !map.containsKey( subWords[j] ) ) {
					map.put(subWords[j], null);
					list.add( subWords[j] );
				}
			}
			sb = new StringBuilder("");
		}

		words = new String[list.size()];
		list.toArray( words );

		return words;
	}

	public static String convertMongolToSpelling( String text ) {
		if ( null == text || text.trim().length() <=0 ) {
			return text;
		}
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < text.length(); i++) {
			String ch = text.substring( i, i+1 );
			if ( ch.equals( "\u180A" ) ) {
				sb.append( "\u2010" );
			} else if ( ch.equals( "\u180B" ) ) {
				sb.append( "'" );
			} else if ( ch.equals( "\u180C" ) ) {
				sb.append( "\"" );
			} else if ( ch.equals( "\u180D" ) ) {
				sb.append( "`" );
			} else if ( ch.equals( "\u180E" ) ) {
				sb.append( "_" ); //
			} else if ( ch.equals( "\u1820" ) ) {
				sb.append( "ɑ" ); //ᠠ
			} else if ( ch.equals( "\u1821" ) ) {
				sb.append( "e" ); //ᠡ
			} else if ( ch.equals( "\u1822" ) ) {
				sb.append( "i" ); //ᠢ
			} else if ( ch.equals( "\u1823" ) ) {
				sb.append( "o" ); //ᠣ
			} else if ( ch.equals( "\u1824" ) ) {
				sb.append( "u" ); //ᠤ
			} else if ( ch.equals( "\u1825" ) ) {
				sb.append( "ö" ); //ᠥ
			} else if ( ch.equals( "\u1826" ) ) {
				sb.append( "ü" ); //ᠦ
			} else if ( ch.equals( "\u1827" ) ) {
				sb.append( "ë" ); //ᠧ
			} else if ( ch.equals( "\u1828" ) ) {
				sb.append( "n" ); //ᠨ
			} else if ( ch.equals( "\u1829" ) ) {
				sb.append( "ŋ" ); //ᠩ
			} else if ( ch.equals( "\u182A" ) ) {
				sb.append( "b" ); //ᠪ
			} else if ( ch.equals( "\u182B" ) ) {
				sb.append( "p" ); //ᠫ
			} else if ( ch.equals( "\u182C" ) ) {
				sb.append( "x" ); //ᠬ
			} else if ( ch.equals( "\u182D" ) ) {
				sb.append( "ɡ" ); //ᠭ
			} else if ( ch.equals( "\u182E" ) ) {
				sb.append( "m" ); //ᠮ
			} else if ( ch.equals( "\u182F" ) ) {
				sb.append( "l" ); //ᠯ
			} else if ( ch.equals( "\u1830" ) ) {
				sb.append( "s" ); //ᠰ
			} else if ( ch.equals( "\u1831" ) ) {
				sb.append( "š" ); //ᠱ
			} else if ( ch.equals( "\u1832" ) ) {
				sb.append( "t" ); //ᠲ
			} else if ( ch.equals( "\u1833" ) ) {
				sb.append( "d" ); //ᠳ
			} else if ( ch.equals( "\u1834" ) ) {
				sb.append( "č" ); //ᠴ
			} else if ( ch.equals( "\u1835" ) ) {
				sb.append( "ǰ" ); //ᠵ
			} else if ( ch.equals( "\u1836" ) ) {
				sb.append( "y" ); //ᠶ
			} else if ( ch.equals( "\u1837" ) ) {
				sb.append( "r" ); //ᠷ
			} else if ( ch.equals( "\u1838" ) ) {
				sb.append( "w" ); //ᠸ
			} else if ( ch.equals( "\u1839" ) ) {
				sb.append( "f" ); //ᠹ
			} else if ( ch.equals( "\u183A" ) ) {
				sb.append( "k" ); //ᠺ
			} else if ( ch.equals( "\u183B" ) ) {
				sb.append( "ḳ" ); //ᠻ
			} else if ( ch.equals( "\u183C" ) ) {
				sb.append( "c" ); //ᠼ
			} else if ( ch.equals( "\u183D" ) ) {
				sb.append( "z" ); //ᠽ
			} else if ( ch.equals( "\u183E" ) ) {
				sb.append( "h" ); //ᠾ
			} else if ( ch.equals( "\u183F" ) ) {
				sb.append( "ž" ); //ᠿ
			} else if ( ch.equals( "\u1840" ) ) {
				sb.append( "lh" ); //ᡀ
			} else if ( ch.equals( "\u1841" ) ) {
				sb.append( "ẑ" ); //ᡁ
			} else if ( ch.equals( "\u1842" ) ) {
				sb.append( "ĉ" ); //ᡂ
			} else if ( ch.equals( "\u202F" ) ) {
				sb.append( "-" ); //
			} else {
				sb.append( ch );
			}
		}

		return sb.toString();

	}

	public static String convertMongolToEncryp( String text ) {
		if ( null == text || text.trim().length() <=0 ) {
			return text;
		}
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < text.length(); i++) {
			String ch = text.substring( i, i+1 );
			if ( ch.equals( "\u180A" ) ) {
				sb.append( "0" );
			} else if ( ch.equals( "\u180B" ) ) {
				sb.append( "1" );
			} else if ( ch.equals( "\u180C" ) ) {
				sb.append( "2" );
			} else if ( ch.equals( "\u180D" ) ) {
				sb.append( "3" );
			} else if ( ch.equals( "\u180E" ) ) {
				sb.append( "4" ); //
			} else if ( ch.equals( "\u1820" ) ) {
				sb.append( "a" ); //ᠠ
			} else if ( ch.equals( "\u1821" ) ) {
				sb.append( "e" ); //ᠡ
			} else if ( ch.equals( "\u1822" ) ) {
				sb.append( "i" ); //ᠢ
			} else if ( ch.equals( "\u1823" ) ) {
				sb.append( "q" ); //ᠣ
			} else if ( ch.equals( "\u1824" ) ) {
				sb.append( "v" ); //ᠤ
			} else if ( ch.equals( "\u1825" ) ) {
				sb.append( "o" ); //ᠥ
			} else if ( ch.equals( "\u1826" ) ) {
				sb.append( "u" ); //ᠦ
			} else if ( ch.equals( "\u1827" ) ) {
				sb.append( "e5" ); //ᠧ
			} else if ( ch.equals( "\u1828" ) ) {
				sb.append( "n" ); //ᠨ
			} else if ( ch.equals( "\u1829" ) ) {
				sb.append( "n5" ); //ᠩ
			} else if ( ch.equals( "\u182A" ) ) {
				sb.append( "b" ); //ᠪ
			} else if ( ch.equals( "\u182B" ) ) {
				sb.append( "p" ); //ᠫ
			} else if ( ch.equals( "\u182C" ) ) {
				sb.append( "h" ); //ᠬ
			} else if ( ch.equals( "\u182D" ) ) {
				sb.append( "g" ); //ᠭ
			} else if ( ch.equals( "\u182E" ) ) {
				sb.append( "m" ); //ᠮ
			} else if ( ch.equals( "\u182F" ) ) {
				sb.append( "l" ); //ᠯ
			} else if ( ch.equals( "\u1830" ) ) {
				sb.append( "s" ); //ᠰ
			} else if ( ch.equals( "\u1831" ) ) {
				sb.append( "x" ); //ᠱ
			} else if ( ch.equals( "\u1832" ) ) {
				sb.append( "t" ); //ᠲ
			} else if ( ch.equals( "\u1833" ) ) {
				sb.append( "d" ); //ᠳ
			} else if ( ch.equals( "\u1834" ) ) {
				sb.append( "c" ); //ᠴ
			} else if ( ch.equals( "\u1835" ) ) {
				sb.append( "j" ); //ᠵ
			} else if ( ch.equals( "\u1836" ) ) {
				sb.append( "y" ); //ᠶ
			} else if ( ch.equals( "\u1837" ) ) {
				sb.append( "r" ); //ᠷ
			} else if ( ch.equals( "\u1838" ) ) {
				sb.append( "w" ); //ᠸ
			} else if ( ch.equals( "\u1839" ) ) {
				sb.append( "f" ); //ᠹ
			} else if ( ch.equals( "\u183A" ) ) {
				sb.append( "k" ); //ᠺ
			} else if ( ch.equals( "\u183B" ) ) {
				sb.append( "k5" ); //ᠻ
			} else if ( ch.equals( "\u183C" ) ) {
				sb.append( "c5" ); //ᠼ
			} else if ( ch.equals( "\u183D" ) ) {
				sb.append( "z" ); //ᠽ
			} else if ( ch.equals( "\u183E" ) ) {
				sb.append( "h5" ); //ᠾ
			} else if ( ch.equals( "\u183F" ) ) {
				sb.append( "r5" ); //ᠿ
			} else if ( ch.equals( "\u1840" ) ) {
				sb.append( "l5" ); //ᡀ
			} else if ( ch.equals( "\u1841" ) ) {
				sb.append( "z5" ); //ᡁ
			} else if ( ch.equals( "\u1842" ) ) {
				sb.append( "q5" ); //ᡂ
			} else if ( ch.equals( "\u202F" ) ) {
				sb.append( "6" ); //
			} else {
				sb.append( ch );
			}
		}

		return sb.toString();

	}

	public static String convertMongolToImeNew( Map<String,String> map, String text ) {
		if ( null == text || text.trim().length() <=0 ) {
			return text;
		}

		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < text.length(); i++) {
			String ch = text.substring( i, i+1 );
			if( map.containsKey(ch) ) {
				sb.append(map.get(ch));
			} else {
				sb.append(ch);
			}
		}

		return sb.toString();
	}

	public static String convertMongolToIme( String text ) {
		if ( null == text || text.trim().length() <=0 ) {
			return text;
		}

		char ch;
		String tmp = convertMongolToEncryp(text);
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < tmp.length(); i++){
			ch = tmp.charAt(i);
			ch +=4;
			sb.append(ch);
		}
		return sb.toString();

	}

	public static String reverseMongolToIme( String text ) {
		if ( null == text || text.trim().length() <=0 ) {
			return text;
		}

		char c;
		String tmp = text;
		StringBuilder sbResult = new StringBuilder();
		for (int i = 0; i < tmp.length(); i++){
			c = tmp.charAt(i);
			c -=4;
			sbResult.append(c);
		}
		
		StringBuilder sb = new StringBuilder();
		int len = tmp.length();
		for (int i = 0; i < len; i++) {
			String ch = tmp.substring( i, i+1 );
			String next = " ";
			if( i< (len-1) ) {
				next = tmp.substring( i+1, i+2 );
			}
			if ( ch.equals( "0" ) ) {
				sb.append( "\u180A" );
			} else if ( ch.equals( "1" ) ) {
				sb.append( "\u180B" );
			} else if ( ch.equals( "2" ) ) {
				sb.append( "\u180C" );
			} else if ( ch.equals( "3" ) ) {
				sb.append( "\u180D" );
			} else if ( ch.equals( "4" ) ) {
				sb.append( "\u180E" ); //
			} else if ( ch.equals( "a" ) ) {
				sb.append( "\u1820" ); //ᠠ
			} else if ( ch.equals( "e" ) ) {
				if( next.equals("5") ) {
					sb.append( "\u1827" ); //ᠧ
				} else {
					sb.append( "\u1821" ); //ᠡ
				}
			} else if ( ch.equals( "i" ) ) {
				sb.append( "\u1822" ); //ᠢ
			} else if ( ch.equals( "q" ) ) {
				if( next.equals("5") ) {
					sb.append( "\u1842" ); //ᡂ
				} else {
					sb.append( "\u1823" ); //ᠣ
				}
			} else if ( ch.equals( "v" ) ) {
				sb.append( "\u1824" ); //ᠤ
			} else if ( ch.equals( "o" ) ) {
				sb.append( "\u1825" ); //ᠥ
			} else if ( ch.equals( "u" ) ) {
				sb.append( "\u1826" ); //ᠦ
			} else if ( ch.equals( "n" ) ) {
				if( next.equals("5") ) {
					sb.append( "\u1829" ); //ᠩ
				} else {
					sb.append( "\u1828" ); //ᠨ
				}
			} else if ( ch.equals( "b" ) ) {
				sb.append( "\u182A" ); //ᠪ
			} else if ( ch.equals( "p" ) ) {
				sb.append( "\u182B" ); //ᠫ
			} else if ( ch.equals( "h" ) ) {
				if( next.equals("5") ) {
					sb.append( "\u183E" ); //ᠾ
				} else {
					sb.append( "\u182C" ); //ᠬ 
				}
			} else if ( ch.equals( "g" ) ) {
				sb.append( "\u182D" ); //ᠭ
			} else if ( ch.equals( "m" ) ) {
				sb.append( "\u182E" ); //ᠮ
			} else if ( ch.equals( "l" ) ) {
				if( next.equals("5") ) {
					sb.append( "\u1840" ); //ᡀ
				} else {
					sb.append( "\u182F" ); //ᠯ
				}
			} else if ( ch.equals( "s" ) ) {
				sb.append( "\u1830" ); //ᠰ
			} else if ( ch.equals( "x" ) ) {
				sb.append( "\u1831" ); //ᠱ
			} else if ( ch.equals( "t" ) ) {
				sb.append( "\u1832" ); //ᠲ
			} else if ( ch.equals( "d" ) ) {
				sb.append( "\u1833" ); //ᠳ
			} else if ( ch.equals( "c" ) ) {
				if( next.equals("5") ) {
					sb.append( "\u183C" ); //ᠼ
				} else {
					sb.append( "\u1834" ); //ᠴ
				}
			} else if ( ch.equals( "j" ) ) {
				sb.append( "\u1835" ); //ᠵ
			} else if ( ch.equals( "y" ) ) {
				sb.append( "\u1836" ); //ᠶ
			} else if ( ch.equals( "r" ) ) {
				if( next.equals("5") ) {
					sb.append( "\u183F" ); //ᠿ
				} else {
					sb.append( "\u1837" ); //ᠷ
				}
			} else if ( ch.equals( "w" ) ) {
				sb.append( "\u1838" ); //ᠸ
			} else if ( ch.equals( "f" ) ) {
				sb.append( "\u1839" ); //ᠹ
			} else if ( ch.equals( "k" ) ) {
				if( next.equals("5") ) {
					sb.append( "\u183B" ); //ᠻ
				} else {
					sb.append( "\u183A" ); //ᠺ
				}
			} else if ( ch.equals( "z" ) ) {
				if( next.equals("5") ) {
					sb.append( "\u1841" ); //ᡁ
				} else {
					sb.append( "\u183D" ); //ᠽ
				}
			} else if ( ch.equals( "6" ) ) {
				sb.append( "\u202F" ); //
			} else {
				sb.append( ch );
			}
		}

		return sb.toString();

	}

	public static String convertMongolWordToAmbiguous( String word ) {
		String result = word;

		result = result.replaceAll("ᠣ", "ᠤ");
		result = result.replaceAll("ᠥ", "ᠦ");
		result = result.replaceAll("ᠭ", "ᠬ");
		result = result.replaceAll("ᠲ", "ᠳ");
		result = result.replaceAll("\u180A", "");
		result = result.replaceAll("\u180B", "");
		result = result.replaceAll("\u180C", "");
		result = result.replaceAll("\u180D", "");
		result = result.replaceAll("\u180E", "");

		return result;

	}

	public static boolean isMasculine( String word ) {
		boolean result = false;

		for (int i = word.length(); i > 0; i--) {
		    String ch = word.substring(i-1, i);
		    if ( "\u1820".equals( ch ) || "\u1823".equals( ch ) || "\u1824".equals( ch ) ) {
		    	result = true;
		    	break;
		    } else if ( "\u1821".equals( ch ) || "\u1825".equals( ch ) || "\u1826".equals( ch ) || "\u1827".equals( ch ) ) {
		    	result = false;
		    	break;
		    }
		}

		return result;
	}
	
	public static String convertMongolToLatin( String text ) {
		if ( null == text || text.trim().length() <=0 ) {
			return text;
		}

		StringBuilder sb = new StringBuilder();
		int len = text.length();
		for (int i = 0; i < len; i++) {
			String ch = text.substring( i, i+1 );
			if ( ch.equals( "ᠽ" ) ) {
				sb.append( "z" );
			} else if ( ch.equals( "ᡁ" ) ) {
				sb.append( "Z" );
			} else if ( ch.equals( "ᠱ" ) ) {
				sb.append( "x" );
			} else if ( ch.equals( "ᠴ" ) ) {
				sb.append( "c" );
			} else if ( ch.equals( "ᠼ" ) ) {
				sb.append( "C" );
			} else if ( ch.equals( "ᠤ" ) ) {
				sb.append( "v" );
			} else if ( ch.equals( "ᠪ" ) ) {
				sb.append( "b" );
			} else if ( ch.equals( "ᠨ" ) ) {
				sb.append( "n" );
			} else if ( ch.equals( "ᠩ" ) ) {
				sb.append( "N" );
			} else if ( ch.equals( "ᠮ" ) ) {
				sb.append( "m" );
			} else if ( ch.equals( "᠂" ) ) {
				sb.append( "," );
			} else if ( ch.equals( "︽" ) ) {
				sb.append( "<" );
			} else if ( ch.equals( "᠃" ) ) {
				sb.append( "." );
			} else if ( ch.equals( "︾" ) ) {
				sb.append( ">" );
			} else if ( ch.equals( "·" ) ) {
				sb.append( "/" );
			} else if ( ch.equals( "︖" ) ) {
				sb.append( "?" );
			} else if ( ch.equals( "ᠠ" ) ) {
				sb.append( "a" );
			} else if ( ch.equals( "\u180E" ) ) {
				sb.append( "A" );
			} else if ( ch.equals( "ᠰ" ) ) {
				sb.append( "s" );
			} else if ( ch.equals( "\u202F" ) ) {
				sb.append( "S" );
			} else if ( ch.equals( "ᠳ" ) ) {
				sb.append( "d" );
			} else if ( ch.equals( "\u180B" ) ) {
				sb.append( "D" );
			} else if ( ch.equals( "ᠹ" ) ) {
				sb.append( "f" );
			} else if ( ch.equals( "\u180C" ) ) {
				sb.append( "F" );
			} else if ( ch.equals( "ᠭ" ) ) {
				sb.append( "g" );
			} else if ( ch.equals( "\u180D" ) ) {
				sb.append( "G" );
			} else if ( ch.equals( "ᠬ" ) ) {
				sb.append( "h" );
			} else if ( ch.equals( "ᠾ" ) ) {
				sb.append( "H" );
			} else if ( ch.equals( "ᠵ" ) ) {
				sb.append( "j" );
			} else if ( ch.equals( "ᠺ" ) ) {
				sb.append( "k" );
			} else if ( ch.equals( "ᠻ" ) ) {
				sb.append( "K" );
			} else if ( ch.equals( "ᠯ" ) ) {
				sb.append( "l" );
			} else if ( ch.equals( "ᡀ" ) ) {
				sb.append( "L" );
			} else if ( ch.equals( "︔" ) ) {
				sb.append( ";" );
			} else if ( ch.equals( "᠄" ) ) {
				sb.append( ":" );
			} else if ( ch.equals( "\u180B" ) ) {
				sb.append( "'" );
			} else if ( ch.equals( "\u180C" ) ) {
				sb.append( "\"" );
			} else if ( ch.equals( "ᠣ" ) ) {
				sb.append( "q" );
			} else if ( ch.equals( "ᡂ" ) ) {
				sb.append( "Q" );
			} else if ( ch.equals( "ᠸ" ) ) {
				sb.append( "w" );
			} else if ( ch.equals( "ᠡ" ) ) {
				sb.append( "e" );
			} else if ( ch.equals( "ᠧ" ) ) {
				sb.append( "E" );
			} else if ( ch.equals( "ᠷ" ) ) {
				sb.append( "r" );
			} else if ( ch.equals( "ᠿ" ) ) {
				sb.append( "R" );
			} else if ( ch.equals( "ᠲ" ) ) {
				sb.append( "t" );
			} else if ( ch.equals( "ᠶ" ) ) {
				sb.append( "y" );
			} else if ( ch.equals( "ᠦ" ) ) {
				sb.append( "u" );
			} else if ( ch.equals( "ᠢ" ) ) {
				sb.append( "i" );
			} else if ( ch.equals( "᠊" ) ) {
				sb.append( "I" );
			} else if ( ch.equals( "ᠥ" ) ) {
				sb.append( "o" );
			} else if ( ch.equals( "ᠫ" ) ) {
				sb.append( "p" );
			} else if ( ch.equals( "﹇" ) ) {
				sb.append( "[" );
			} else if ( ch.equals( "︿" ) ) {
				sb.append( "{" );
			} else if ( ch.equals( "﹈" ) ) {
				sb.append( "]" );
			} else if ( ch.equals( "﹀" ) ) {
				sb.append( "}" );
			} else if ( ch.equals( "᠁" ) ) {
				sb.append( "\\" );
			} else if ( ch.equals( "︱" ) ) {
				sb.append( "|" );
			} else if ( ch.equals( "\u180D" ) ) {
				sb.append( "`" );
			} else if ( ch.equals( "︕" ) ) {
				sb.append( "!" );
			} else if ( ch.equals( "⁈" ) ) {
				sb.append( "@" );
			} else if ( ch.equals( "⁉" ) ) {
				sb.append( "#" );
			} else if ( ch.equals( "‌" ) ) {
				sb.append( "#" );
			} else if ( ch.equals( "᠊" ) ) {
				sb.append( "&" );
			} else if ( ch.equals( "‍" ) ) {
				sb.append( "*" );
			} else if ( ch.equals( "︵" ) ) {
				sb.append( "(" );
			} else if ( ch.equals( "︶" ) ) {
				sb.append( ")" );
			} else if ( ch.equals( "\u202F" ) ) {
				sb.append( "-" );
			} else if ( ch.equals( "\u180E" ) ) {
				sb.append( "_" );
			} else {
				sb.append( ch );
			}
		}

		return sb.toString();

	}

	public static boolean isVowel( char character ) {
		boolean result = false;

		if( character >= 0x1820 && character <= 0x1827 ) {
			result = true;
		}
		
		return result;
	}
	
	public static boolean isConsonant( char character ) {
		boolean result = false;

		if( character >= 0x1828 && character <= 0x1842 ) {
			result = true;
		}
		
		return result;
	}
	
	public static boolean isFVS( char character ) {
		boolean result = false;

		if( character >= 0x180B && character <= 0x180D ) {
			result = true;
		}
		
		return result;
	}

	public static String convertWordOldToNew( String word ) {
		
		if( word == null || word.trim().length() <= 0 ) {
			return word;
		}

		if( word.startsWith(String.valueOf(NIRVGV)) || word.endsWith(String.valueOf(NIRVGV))) {
			return word;
		}

		StringBuilder sb = new StringBuilder();
		int lastIndex = word.length()-1;
		for (int i = 0; i <= lastIndex; i++){
		    char ch = word.charAt(i);

		    char prev = 0x0020;
		    if( i > 0 ) {
		    	prev = word.charAt(i-1);
		    }

		    char next = 0x0020;
		    if( i < lastIndex ) {
		    	next = word.charAt(i+1);
		    }

		    char nextNext = 0x0020;
		    if( i < ( lastIndex - 1) ) {
		    	nextNext = word.charAt(i+2);
		    }

			if( ch == FVS1 ) {
				if( prev == 0x1820 ) {
					sb.append( ch );
				} else if( prev == 0x1821 ) {
					if( !isMedi(i,lastIndex) ) {
						sb.append( ch );
					}
				} else if( prev == 0x1822 ) {
					if( !isFina(i,lastIndex) ) {
						sb.append( ch );
					}
				} else if( prev == 0x1823 ) {
					if( isMedi(i,lastIndex) || isFina(i,lastIndex) ) {
						sb.append( ch );
					}
				} else if( prev == 0x1824 ) {
					sb.append( ch );
				} else if( prev == 0x1825 ) {
					if( !isInit(i,lastIndex) ) {
						sb.append( ch );
					}
				} else if( prev == 0x1826 ) {
					sb.append( ch );
				} else if( prev == 0x1828 ) {
					sb.append( ch );
				} else if( prev == 0x182C ) {
					sb.append( ch );
				} else if( prev == 0x182D ) {
					sb.append( ch );
				} else if( prev == 0x1830 ) {
					if( isFina(i,lastIndex) ) {
						sb.append( ch );
					}
				} else if( prev == 0x1831 ) {
					if( !isFina(i,lastIndex) ) {
						sb.append( ch );
					}
				} else if( prev == 0x1832 ) {
					if( isMedi(i,lastIndex) && next >= 0x1820 && next <= 0x1826 ) {
						sb.append( ch );
					}
				} else if( prev == 0x1833 ) {
					sb.append( ch );
				} else if( prev == 0x1835 ) {
					if( isIsol(i,lastIndex) || isFina(i,lastIndex) ) {
						sb.append( ch );
					}
				} else if( prev == 0x1836 ) {
					if( !isFina(i,lastIndex) ) {
						sb.append( ch );
					}
				} else if( prev == 0x1838 ) {
					if( isMedi(i,lastIndex) || isFina(i,lastIndex) ) {
						sb.append( ch );
					}
				}
			} else if( ch == FVS2 ) {
				if( prev == 0x1820 ) {
					if( isIsol(i,lastIndex) ) {
						sb.append( ch );
					}
				} else if( prev == 0x1822 ) {
					if( isIsol(i,lastIndex) || isMedi(i,lastIndex) ) {
						sb.append( ch );
					}
				} else if( prev == 0x1823 ) {
					if( isFina(i,lastIndex) ) {
						sb.append( ch );
					}
				} else if( prev == 0x1824 || isFina(i,lastIndex)) {
					if( isIsol(i,lastIndex) ) {
						sb.append( ch );
					}
				} else if( prev == 0x1825 ) {
					if( isMedi(i,lastIndex) || isFina(i,lastIndex) ) {
						sb.append( ch );
					}
				} else if( prev == 0x1826 ) {
					if( isInit(i,lastIndex) ) {
						sb.append( ch );
					}
				} else if( prev == 0x182C ) {
					sb.append( ch );
				} else if( prev == 0x182D ) {
					sb.append( ch );
				}
			} else if( ch == FVS3  ) {
				if( prev == 0x1822 ) {
					if( isMedi(i,lastIndex) ) {
						sb.append( ch );
					}
				} else if( prev == 0x1825 ) {
					if( isMedi(i,lastIndex) || isFina(i,lastIndex) ) {
						sb.append( ch );
					}
				} else if( prev == 0x1826 ) {
					if( isMedi(i,lastIndex) || isFina(i,lastIndex) ) {
						sb.append( ch );
					}
				} else if( prev == 0x182D ) {
					sb.append( FVS2 );
				}
			} else if( ch == 0x180A ) {
		    	if( i==0 || i==lastIndex ) {
					sb.append(ch);
		    	}
		    } else if( ch == 0x180E && ( next < 0x1820 || next > 0x1842) ) {
		    } else if( ch == 0x1822 ) {
		    	if( ( prev == 0x1820 ||
						prev == 0x1821 ||
						prev == 0x1822 ||
						prev == 0x1823 ||
						prev == 0x1824 ||
						prev == 0x1825 ||
						prev == 0x1826 ||
						prev == 0x1827 ) && next == 0x1822 ) {
		    	} else if( next == MVS && ( nextNext == 0x1820 || nextNext == 0x1821 ) ) {
					sb.append( (char)0x1836 );
		    	} else {
					sb.append(ch);
		    	}
			} else if( ch == 0x1824 && prev == 0x1823 ) {
				sb.append( (char)0x1823 );
			} else if( ch == 0x1826 && prev == 0x1825 ) {
				sb.append( (char)0x1825 );
			} else if( ch == 0x1825 ) {
				if( i>1 || next == 0x1822 ) {
					sb.append( (char)0x1826 );
				} else {
					sb.append(ch);
				}
			} else if( ch == 0x182C) {
				if( ( prev == 0x1830 || prev == 0x1833 ) && ( ( next==0x180E && ( nextNext == 0x1820 || nextNext == 0x1821 ) ) || next==0x1820 || next==0x1821 || next==0x1823 || next==0x1824 || next==0x1826 ) ) {
					sb.append( (char)0x182D );
				} else if( i<lastIndex && next >= 0x1828 && next <= 0x1842 ) {
					sb.append( (char)0x182D );
				} else if ( i == lastIndex && lastIndex > 0 ) {
					sb.append( (char)0x182D );
				} else {
					sb.append(ch);
				}
			} else if( ch == 0x182D ) {
				if( prev == 0x1828 && !isMonglianVowel(next) ) {
					sb.setLength(sb.length() - 1);
					sb.append((char)0x1829);
				} else {
					sb.append(ch);
				}
			} else if( prev == 0x1826 && ch == 0x1822 && next == 0x1829 ) {
				sb.append((char)0x180B);
		    } else if ( ch == 0x1830 ) {
		    	if( next == 0x1822 && lastIndex > 1 ) {
					sb.append( (char)0x1831 );
		    	} else {
					sb.append(ch);
		    	}
//		    } else if ( ch == 0x1831 ) {
//		    	if( next == 0x1822 && lastIndex > 1 ) {
//					sb.append( (char)0x1831 );
//					sb.append( (char)0x180C );
//		    	} else {
//					sb.append(ch);
//		    	}
		    } else if ( ch == 0x1833) {
				sb.append(ch);
		    	if( i==0 && next == 0x1827 ) {
					sb.append( (char)0x180B );
				} else if( i==1 && prev == 0x1821 && ( next >= 0x182F || next >= 0x1830 || next >= 0x1831 ) ) {
					sb.append( (char)0x180B );
		    	}
		    } else if ( ch == 0x1836 ) {
		    	if ( ( i == lastIndex && lastIndex > 0 ) || ( prev == 0x1822 && next >= 0x1828 && next <= 0x1842 ) ) {
					sb.append( (char)0x1822 );
		    	} else if ( ( prev == 0x1820 || prev == 0x1821 || prev == 0x1823 || prev == 0x1824 ) && next == 0x1822 ) {
				} else {
					sb.append( ch );
				}
		    } else if ( ch == 0x1838 ) {
		    	if( prev >= 0x1820 && prev <= 0x1827 && next == FVS1 ) {
					sb.append( (char)0x1824 );
					i++;
		    	} else if( prev >= 0x1820 && prev <= 0x1827 && ( ( next >= 0x1828 && next <= 0x1842 ) || i==lastIndex ) ) {
						sb.append( (char)0x1824 );
		    	} else {
					sb.append( ch );
		    	}
			} else {
				sb.append( ch );
			}
		}

		String newWord = sb.toString();

		if( newWord.equals("ᠢᠭᠴᠢ") || newWord.equals("ᠢᠭ᠌ᠴᠢ") ) {
			newWord = "ᠢᠭ᠍ᠴᠢ";
		}

		if( newWord.startsWith("ᠣᠭᠶᠤ") || newWord.startsWith("ᠤᠭᠶᠤ") ) {
			newWord = "ᠣᠭ᠌ᠶᠤ" + newWord.substring(4);
		}
		
		if( newWord.endsWith("ᠰᠬᠢᠭᠰᠠᠨ") ) {
			newWord = newWord.substring(0,newWord.length()-7) + "ᠰᠬᠢᠭᠰᠡᠨ";
		}
		if( newWord.endsWith("ᠰᠬᠢᠭᠰᠡᠨ") ) {
			boolean isMasculine = false;
			for( int i=newWord.length()-7;i>=0;i-- ) {
				if( newWord.charAt(i) == 0x1820 || newWord.charAt(i) == 0x1823 || newWord.charAt(i) == 0x1824 ) {
					isMasculine = true;
					break;
				} else if( newWord.charAt(i) == 0x1821 || newWord.charAt(i) == 0x1826 || newWord.charAt(i) == 0x1826 || newWord.charAt(i) == 0x1827 ) {
					break;
				}
			}
			if( isMasculine ) {
				newWord = newWord.substring(0,newWord.length()-7) + "ᠰᠬᠢᠭ᠌ᠰᠡᠨ";
			}
		}

		if( newWord.endsWith("ᠪᠢᠯᠢᠭ") ) {
			boolean isMasculine = false;
			for( int i=newWord.length()-5;i>=0;i-- ) {
				if( newWord.charAt(i) == 0x1820 || newWord.charAt(i) == 0x1823 || newWord.charAt(i) == 0x1824 ) {
					isMasculine = true;
					break;
				} else if( newWord.charAt(i) == 0x1821 || newWord.charAt(i) == 0x1826 || newWord.charAt(i) == 0x1826 || newWord.charAt(i) == 0x1827 ) {
					break;
				}
			}
			if( isMasculine ) {
				newWord = newWord.substring(0,newWord.length()-5) + "ᠪᠢᠯᠢᠭ᠌";
			}
		}

		return newWord;
	}

	public static boolean isIsol( int i, int lastIndex ) {
		boolean result = false;
		
		if ( i == 1 && lastIndex == 1 ) {
			result = true;
		}
		
		return result;
	}

	public static boolean isInit( int i, int lastIndex ) {
		boolean result = false;
		
		if ( i == 1 && lastIndex > 1 ) {
			result = true;
		}
		
		return result;
	}

	public static boolean isMedi( int i, int lastIndex ) {
		boolean result = false;
		
		if ( i > 1 && i <lastIndex ) {
			result = true;
		}
		
		return result;
	}

	public static boolean isFina( int i, int lastIndex ) {
		boolean result = false;
		
		if ( i == lastIndex && lastIndex > 1 ) {
			result = true;
		}
		
		return result;
	}

	public static boolean isMonglianCharacterNew( char character ) {
		boolean result = false;

		if ( isVowel( character ) || isConsonant( character ) ) {
			result = true;
		} else if ( character == MVS ) {
			result = true;
		} else if ( character == NIRVGV ) {
			result = true;
		} else if ( character == FVS1 || character == FVS2 || character == FVS3 ) {
			result = true;
		}

		return result;
	}

	public static List<String> getBaseCharacters() {
		List<String> list = new ArrayList<String>();

		for (char chV = 0x1820; chV <= 0x1827; chV++) {
			list.add( "" + chV );
			list.add( "" + chV + "" + NIRVGV );
			list.add( "" + NIRVGV + "" + chV + "" + NIRVGV );
			list.add( "" + NIRVGV + "" + chV );
		}
		for (char chC = 0x1828; chC <= 0x1840; chC++) {
			list.add( "" + chC );
			list.add( "" + chC + "" + NIRVGV );
			list.add( "" + NIRVGV + "" + chC + "" + NIRVGV );
			list.add( "" + NIRVGV + "" + chC );
			if( chC == 0x1829 ) {
				continue;
			}
			for (char chV = 0x1820; chV <= 0x1827; chV++) {
				list.add( chC + "" + chV );
				list.add( chC + "" + chV + "" + NIRVGV );
				list.add( NIRVGV + "" + chC + "" + chV + "" + NIRVGV );
				list.add( NIRVGV + "" + chC + "" + chV );
				if( chV == 0x1823 ||  chV == 0x1824 ) {
					if( chC != 0x182A && chC != 0x182B && chC != 0x1839 && chC != 0x183A && chC != 0x183B ) {
						list.add( chC + "" + chV + "" + FVS2 );
					}
				} else if( chV == 0x1825 ||  chV == 0x1826 ) {
					if( chC != 0x182A && chC != 0x182B && chC != 0x182C && chC != 0x182D && chC != 0x1839 && chC != 0x183A && chC != 0x183B ) {
						list.add( chC + "" + chV + "" + FVS3 );
					} else {
						list.add( chC + "" + chV + "" + FVS2 );

						list.add( chC + "" + chV + "" + FVS1 + "" + NIRVGV );
						list.add( "" + NIRVGV + chC + "" + chV + "" + FVS1 + "" + NIRVGV );
						list.add( "" + NIRVGV + chC + "" + chV + "" + FVS1 );
					}
				}
			}
		}

		for (char chC = 0x1841; chC <= 0x1842; chC++) {
			list.add( "" + chC );
			list.add( "" + chC + "" + NIRVGV );
			list.add( "" + NIRVGV + "" + chC + "" + NIRVGV );
			// list.add( "" + NIRVGV + "" + chC );
			list.add( chC + "\u1822" );
		}

		char ch = 0x1820;
		list.add( "" + ch + "" + FVS1);
		list.add( "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 );

		ch = 0x1821;
		list.add( "" + ch + "" + FVS1);
		list.add( "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 );

		ch = 0x1822;
		list.add( "" + ch + "" + FVS1);
		list.add( "" + ch + "" + FVS2);
		list.add( "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS2 + "" + NIRVGV );

		ch = 0x1823;
		list.add( "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 );

		ch = 0x1824;
		list.add( "" + ch + "" + FVS1);
		list.add( "" + ch + "" + FVS2);
		list.add( "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 );

		ch = 0x1825;
		list.add( "" + ch + "" + FVS1);
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS2 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 );
		list.add( "" + NIRVGV + "" + ch + "" + FVS2 );

		ch = 0x1826;
		list.add( "" + ch + "" + FVS1);
		list.add( "" + ch + "" + FVS2);
		list.add( "" + ch + "" + FVS3);
		list.add( "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS2 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 );
		list.add( "" + NIRVGV + "" + ch + "" + FVS2 );

		ch = 0x182A;
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 );

		ch = 0x182C;
		list.add( "" + ch + "" + FVS1);
		list.add( "" + ch + "" + FVS2);
		list.add( "" + ch + "" + FVS1 + "" + FVS1);
		list.add( "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + ch + "" + FVS2 + "" + NIRVGV );
		list.add( "" + ch + "" + FVS3 + "" + NIRVGV );
		list.add( "" + ch + "" + FVS1 + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS2 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS3 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 );

		ch = 0x182D;
		list.add( "" + ch + "" + FVS1);
		list.add( "" + ch + "" + FVS2);
		list.add( "" + ch + "" + FVS1 + "" + FVS1);
		list.add( "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + ch + "" + FVS2 + "" + NIRVGV );
		list.add( "" + ch + "" + FVS3 + "" + NIRVGV );
		list.add( "" + ch + "" + FVS1 + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS2 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS3 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS2 );
		list.add( "" + NIRVGV + "" + ch + "" + FVS3 );

		ch = 0x1830;
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 );

		ch = 0x1831;
		list.add( "" + ch + "" + FVS1);
		list.add( "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 + "" + NIRVGV );

		ch = 0x1832;
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 + "" + NIRVGV );

		ch = 0x1833;
		list.add( "" + ch + "" + FVS1);
		list.add( "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 );

		ch = 0x1835;
		list.add( "" + ch + "" + FVS1);
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 );

		ch = 0x1836;
		list.add( "" + ch + "" + FVS1);
		list.add( "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS2 + "" + NIRVGV );

		ch = 0x1838;
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 + "" + NIRVGV );
		list.add( "" + NIRVGV + "" + ch + "" + FVS1 );

//		ch = 0x18;
//		list.add( "" + ch + "" + FVS1);
//		list.add( "" + ch + "" + FVS1 + "" + NIRVGV );
//		list.add( "" + NIRVGV + "" + ch + "" + FVS1 + "" + NIRVGV );
//		list.add( "" + NIRVGV + "" + ch + "" + FVS1 );

		for (String string : list) {
			System.out.println(string);
		}

		return list;
	}

	public static String trimLeftFVS( String word ) {
		if( word == null || word.trim().length() <= 0 ) {
			return word;
		}

		StringBuffer sb = new StringBuffer();

		int len = word.length();
		for (int i=0; i<len; i++) {
			char ch = word.charAt(i);
			if( !ConvertFangZhengXML.isFVS(ch) ) {
				sb.append(ch);
			}
		}

		return sb.toString();
	}

}
