package org.mongol.lang.siqinbilige.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ConverterHas {

	private static final String [][] CONVERT_DATA = {
		{ "A",	"\u1821" },
		{ "a",	"\u1820" },
		{ "B",	"\u182A\u1822" },
		{ "b",	"\u182A\u1820" },
		{ "C",	"\u1830" },
		{ "c",	"\u1834" },
		{ "D",	"\u182D\u182D" },
		{ "d",	"\u1833" },
		{ "E",	"\u1827" },
		{ "e",	"\u1821" },
		{ "F",	"\u182A" },
		{ "f",	"\u182A" },
		{ "G",	"\u182D" },
		{ "g",	"\u182D" },
		{ "H",	"\u182C" },
		{ "h",	"\u182C" },
		{ "I",	"\u182D\u1827" },
		{ "i",	"\u1822" },
		{ "J",	"\u182D" },
		{ "j",	"\u1835" },
		{ "K",	"\u182D\u1822" },
		{ "k",	"\u182D\u1821" },
		{ "L",	"\u182F" },
		{ "l",	"\u182F" },
		{ "M",	"\u182E" },
		{ "m",	"\u182E" },
		{ "N",	"\u1828" },
		{ "n",	"\u1828" },
		{ "O",	"\u1824" },
		{ "o",	"\u1824" },
		{ "P",	"\u182B\u1822" },
		{ "p",	"\u182B\u1820" },
		{ "Q",	"\u182D" },
		{ "q",	"\u182D" },
		{ "R",	"\u1837" },
		{ "r",	"\u1837" },
		{ "S",	"\u1830" },
		{ "s",	"\u1830" },
		{ "T",	"\u182A\u1827" },
		{ "t",	"\u1832" },
		{ "U",	"\u182D\u182E" },
		{ "u",	"\u182D\u182F" },
		{ "V",	"\u182D\u1826" },
		{ "v",	"\u182A\u1824" },
		{ "W",	"\u1841" },
		{ "w",	"\u1824" },
		{ "X",	"\u1828\u180E\u1820" },
		{ "x",	"\u180E\u1820" },
		{ "Y",	"\u1836" },
		{ "y",	"\u1836" },
		{ "Z",	"\u1820" },
		{ "z",	"\u1820" },
		{ "\"",	"\u182A\u182F" },
		{ "#",	"\u183A\u1822" },
		{ "$",	"\u183A\u1824" },
		{ "@",	"\u183A\u1820" },
		{ "%",	"\u183A" },
		{ "&",	"\u183A" },
		{ "^",	"\u183A\u1827" },
		{ "*",	"\u183F" },
		{ "'",	"\u182D\u1830" },
		{ "<",	"\u182E" },
		{ ">",	"\u182F" },
		{ "\\",	"\u183C" },
		{ "_",	"\u183D" },
		{ "[",	"\u180E\u1820" },
		{ "{",	"\u182B\u1824" },
		{ "|",	"\u182B" },
		{ "}",	"\u182B" },
		{ "]",	"\u182B\u1827" },
		{ ",",	"" },	//sh
		{ "`",	"" },	//sh
		{ "~",	"" }	// f
	};

	private static Map<String,String> getMap() {
		Map<String,String> map = new HashMap<String,String>();
		for (int i = 0; i < CONVERT_DATA.length; i++) {
			map.put(CONVERT_DATA[i][0], CONVERT_DATA[i][1]);
		}
		return map;
	}

	private static  Map<String,String> mapChar = getMap();

	private static final String [][] DAGABVRI_DATA = {
		{ "w",		"\u180E\u1824" },
		{ "y",		"\u180E\u1822" },
		{ "iiz",	"\u180E\u1836\u1822\u1828" },
		{ "iy",		"\u180E\u1836\u1822" },
		{ "dagaz",	"\u180E\u1833\u1820\u182D\u1820\u1828" },
		{ "dakz",	"\u180E\u1833\u1821\u182D\u1821\u1828" },
		{ "oz",		"\u180E\u1824\u1828" },
		{ "ooz",	"\u180E\u1824\u1833" },
		{ "iiaR",	"\u180E\u1822\u1836\u1820\u1837" },
		{ "iiaz",	"\u180E\u1822\u1836\u1820\u1828" },
		{ "dw",		"\u180E\u1833\u1824" },
		{ "dony",	"\u180E\u1833\u1824\u1828\u1822" },
		{ "doR",	"\u180E\u1833\u1824\u1837" },
		{ "dz",		"\u180E\u1833\u1820" },
		{ "tw",		"\u180E\u1832\u1824" },
		{ "tony",	"\u180E\u1832\u1824\u1828\u1822" },
		{ "toR",	"\u180E\u1832\u1824\u1837" },
		{ "V",		"\u180E\u182C\u1826" },
		{ "cw",		"\u180E\u1834\u1824" },
		{ "Yo<",	"\u180E\u1836\u1824\u182E" },
		{ "daK,",	"\u180E\u1833\u1820\u182C\u1822" },
		{ "taK,",	"\u180E\u1832\u1820\u182C\u1822" },
		{ "",	"" },
		{ "",	"" },
		{ "",	"" },
		{ "",	"" },
		{ "",	"" },
		{ "",	"" },
		{ "",	"" },
		{ "",	"" },
		{ "",	"" },
		{ "SiaZ",		"\u1831\u1822\u182D" },
		{ "MEdaiZ",		"\u182E\u1827\u1833\u1821\u182D" },
		{ "AaiZ",		"\u1821\u1829" },
		{ "Aoiky",		"\u1826\u182D\u1821\u1822" },
		{ "kjw",		"\u182D\u1821\u1835\u1826" },
		{ "SoiiZ",		"\u1830\u1826\u182D" },
		{ "SoiroiZ",	"\u1830\u1826\u1837\u1826\u182D" },
		{ "SiiZ",		"\u1831\u1822\u182D" },
		{ "Siq",		"\u1831\u1822\u182D\u180B" }
	};

	private static Map<String,String> getMapDagabvri() {
		Map<String,String> map = new HashMap<String,String>();
		for (int i = 0; i < DAGABVRI_DATA.length; i++) {
			map.put(DAGABVRI_DATA[i][0], DAGABVRI_DATA[i][1]);
		}
		return map;
	}

	private static  Map<String,String> mapDagabvri = getMapDagabvri();

	static public String [] getSainBiligWords( String lineOfText ) {
		String [] words = null;
		Map<String,String> map = new HashMap<String,String>();
		List<String> list = new ArrayList<String>();

		String line = lineOfText.trim();
//		while ( line.indexOf( " \uE248" ) >= 0 ) {
//			line = line.replaceAll(" \uE248", "\uE248");
//		}
//		while ( line.indexOf( " \uE253" ) >= 0 ) {
//			line = line.replaceAll(" \uE253", "\uE253");
//		}
//		while ( line.indexOf( " \uE26E" ) >= 0 ) {
//			line = line.replaceAll(" \uE26E", "\uE26E");
//		}
//		while ( line.indexOf( " \uE294" ) >= 0 ) {
//			line = line.replaceAll(" \uE294", "\uE294");
//		}

		int len = line.length();
		char ch = ' ';
		char next = ' ';
		StringBuilder sb = new StringBuilder();
		for ( int i=0; i<len; i++) {
			ch = line.charAt(i);
			next = ' ';
			if( i < (len-1) ) {
				next = line.charAt(i+1);
			}
			if ( mapChar.containsKey( String.valueOf( ch ) ) ) {
				sb.append( ch );
			} else {
				if ( sb.length() > 0 ) {
					String word = sb.toString(); 
					if ( !map.containsKey( word ) ) {
						map.put(word, null);
						list.add( word );
					}
					sb = new StringBuilder("");
				}
			}
		}
		if ( sb.length() > 0 ) {
			String word = sb.toString(); 
			if ( !map.containsKey( word ) ) {
				map.put(word, null);
				list.add( word );
			}
			sb = new StringBuilder("");
		}

		words = new String[list.size()];
		list.toArray( words );

		return words;
	}

	public static String convertToMongol( String lineOfText, HasWordMap hasWordMap ) {
		
		hasWordMap.load(false);
		
		if( lineOfText == null ) {
			return lineOfText;
		}

		String line = lineOfText.trim();
		int len = line.length();
		char ch = ' ';
		char next = ' ';
		StringBuilder sbLine = new StringBuilder();
		StringBuilder sb = new StringBuilder();
		for ( int i=0; i<len; i++) {
			ch = line.charAt(i);
			next = ' ';
			if( i <(len-1) ) {
				next = line.charAt(i+1);
			}
			if ( mapChar.containsKey( String.valueOf( ch ) ) ) {
				sb.append( ch );
			} else {
				if ( sb.length() > 0 ) {
					sbLine.append( convertOneWord( sb.toString(),hasWordMap.map ) );
					sb = new StringBuilder("");
				}
				if( ch == '.' && next == '.') {
					sbLine.append("\u1803");
					i++;
				} else if( ch == '.' ) {
					sbLine.append("\u1802");
				} else if( ch == ',' ) {
				} else {
					sbLine.append(ch);
				}
			}
		}
		if ( sb.length() > 0 ) {
			sbLine.append( convertOneWord( sb.toString(), hasWordMap.map ) );
			sb = new StringBuilder("");
		}
		
		return sbLine.toString();
	}

	private static String convertOneWord( String word, Map<String,String> mapCorrection ) {
		if( word == null || word.trim().length() <= 0 ) {
			return word;
		}

		String tmp = word.trim();

		if( mapCorrection.containsKey(tmp) ) {
			return mapCorrection.get(tmp);
		}

		if( mapDagabvri.containsKey(tmp) ) {
			return mapDagabvri.get(tmp);
		}

		boolean isMale = false;
		if( tmp.indexOf("G") >= 0 || 
			tmp.indexOf("g") >= 0 || 
			tmp.indexOf("H") >= 0 || 
			tmp.indexOf("h") >= 0 || 
			tmp.indexOf("X") >= 0 || 
			tmp.indexOf("[") >= 0 || 
			tmp.indexOf("q") >= 0 ) {

			isMale = true;
		}

		boolean isFemale = false;
		if( tmp.indexOf("I") >= 0 || 
			tmp.indexOf("D") >= 0 || 
			tmp.indexOf("U") >= 0 || 
			tmp.indexOf("V") >= 0 || 
			tmp.indexOf("u") >= 0 || 
			tmp.indexOf("Q") >= 0 || 
			tmp.indexOf("T") >= 0 || 
			tmp.indexOf("'") >= 0 || 
			tmp.indexOf("]") >= 0 || 
			tmp.indexOf("D") >= 0 || 
			tmp.indexOf("k") >= 0 ) {

			isFemale = true;
		}

		int len = tmp.length()-1;
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < tmp.length(); i++) {
			String ch = tmp.substring( i, i+1 );
			String chU = " ";
			String prevPrev = " ";
			String prev = " ";
			String next = " ";
			String nextNext = " ";
			if( i > 1 ) {
				prevPrev = tmp.substring( i-2, i-1 );
			}
			if( i> 0 ) {
				prev = tmp.substring( i-1, i );
			}
			if ( i < len ) {
				next = tmp.substring( i+1, i+2 );
			}
			if ( i < ( len - 1 ) ) {
				nextNext = tmp.substring( i+2, i+3 );
			}

			if( "a".equals(ch) ) {
				if( "A".equals(prev) || "e".equals(prev)) {
					sb.deleteCharAt(sb.length()-1);
					chU = "\u1820";
				} else if( (
						"A".equals(prev) ||
						"e".equals(prev) ||
						"a".equals(prev) ||
						"e".equals(prev) ||
						"O".equals(prev) ||
						"o".equals(prev) ||
						"i".equals(prev) ||
						"B".equals(prev) ||
						"b".equals(prev) ||
						"K".equals(prev) ||
						"k".equals(prev) ||
						"T".equals(prev) ||
						"V".equals(prev) ||
						"#".equals(prev) ||
						"$".equals(prev) ||
						"^".equals(prev) ||
						"@".equals(prev) ||
						"{".equals(prev) ||
						"]".equals(prev)
					)  && "J".equals(next) ) {

					chU = "\u1829";
					i++;
				} else {
					chU = mapChar.get(ch);
				}
			} else if( "d".equals(ch) ) {
				chU = mapChar.get(ch);
				if(i == 0) {
					chU += "\u180B";
				}
			} else if( "i".equals(ch) ) {
				if( i == 0 ) {
					chU = "\u1835";
				} else if( "A".equals(prev) || "e".equals(prev)) {
					if( !"i".equals(next)) {
						sb.deleteCharAt(sb.length()-1);
						chU = "\u1822";
					} else {
						chU = mapChar.get(ch);
					}
				} else if( (
						"A".equals(prevPrev) ||
						"e".equals(prevPrev) ||
						"a".equals(prevPrev) ||
						"e".equals(prevPrev) ||
						"O".equals(prevPrev) ||
						"o".equals(prevPrev) ||
						"i".equals(prevPrev) ||
						"B".equals(prevPrev) ||
						"b".equals(prevPrev) ||
						"K".equals(prevPrev) ||
						"k".equals(prevPrev) ||
						"T".equals(prevPrev) ||
						"V".equals(prevPrev) ||
						"E".equals(prevPrev) ||
						"#".equals(prevPrev) ||
						"$".equals(prevPrev) ||
						"^".equals(prevPrev) ||
						"@".equals(prevPrev) ||
						"{".equals(prevPrev) ||
						"]".equals(prevPrev)
					) && "a".equals(prev) && "Z".equals(next)) {
					sb.deleteCharAt(sb.length()-1);
					chU = "\u1829";
					i++;
				} else if( (
						"A".equals(prev) ||
						"e".equals(prev) ||
						"a".equals(prev) ||
						"e".equals(prev) ||
						"O".equals(prev) ||
						"o".equals(prev) ||
						"i".equals(prev) ||
						"B".equals(prev) ||
						"b".equals(prev) ||
						"K".equals(prev) ||
						"k".equals(prev) ||
						"T".equals(prev) ||
						"V".equals(prev) ||
						"#".equals(prev) ||
						"$".equals(prev) ||
						"^".equals(prev) ||
						"@".equals(prev) ||
						"{".equals(prev) ||
						"]".equals(prev)
					) && "Z".equals(next)) {
					chU = "\u182D";
					i++;
				} else {
					chU = mapChar.get(ch);
				}
			} else if( "O".equals(ch) ) {
				if( "i".equals(next) && !"i".equals(nextNext)) {
					chU = "\u1826";
					i++;
				} else {
					chU = mapChar.get(ch);
				}
			} else if( "o".equals(ch) ) {
				if( "A".equals(prev) || "e".equals(prev)) {
					sb.deleteCharAt(sb.length()-1);
				}
				if( "i".equals(next) && !"i".equals(nextNext)) {
					chU = "\u1826";
					i++;
				} else if( (
						"a".equals(prev) ||
						"o".equals(prev) ||
						"i".equals(prev) ||
						"B".equals(prev) ||
						"b".equals(prev) ||
						"K".equals(prev) ||
						"k".equals(prev) ||
						"T".equals(prev) ||
						"V".equals(prev) ||
						"#".equals(prev) ||
						"$".equals(prev) ||
						"^".equals(prev) ||
						"@".equals(prev) ||
						"{".equals(prev) ||
						"]".equals(prev)
					)  && "z".equals(next) ) {

					chU = "\u1833";
					i++;
				} else {
					chU = mapChar.get(ch);
					if( i == len ) {
						chU = chU + "\u180B";
					}
				}
			} else if( "q".equals(ch) ) {
				if("x".equals(next)) {
					chU = "\u182C";
				} else {
					chU = mapChar.get(ch);
				}
			} else if( "t".equals(ch) ) {
				chU = mapChar.get(ch);
				if( i > 0 && i < len) {
					chU = "\u180B";
				}
			} else if( "J".equals(ch) ) {
				if( (	"a".equals(next) ||
						"o".equals(next)
							) ) {
					chU = mapChar.get(ch);
				} else {
					chU = "\u182D";
				}
			} else if( "J".equals(ch) ) {
				if( ("A".equals(prev) ||
					"e".equals(prev) ||
					"a".equals(prev) ||
					"e".equals(prev) ||
					"O".equals(prev) ||
					"o".equals(prev) ||
					"i".equals(prev) ||
					"B".equals(prev) ||
					"b".equals(prev) ||
					"K".equals(prev) ||
					"k".equals(prev) ||
					"T".equals(prev) ||
					"V".equals(prev) ||
					"#".equals(prev) ||
					"$".equals(prev) ||
					"^".equals(prev) ||
					"@".equals(prev) ||
					"{".equals(prev) ||
					"]".equals(prev)
					)  && !("A".equals(next) ||
							"e".equals(next) ||
							"a".equals(next) ||
							"e".equals(next) ||
							"O".equals(next) ||
							"o".equals(next) ||
							"i".equals(next) ||
							"B".equals(next) ||
							"b".equals(next) ||
							"K".equals(next) ||
							"k".equals(next) ||
							"T".equals(next) ||
							"V".equals(next) ||
							"#".equals(next) ||
							"$".equals(next) ||
							"^".equals(next) ||
							"@".equals(next) ||
							"{".equals(next) ||
							"]".equals(next)
							) ) {
					isFemale = true;
				}
				chU = mapChar.get(ch);
			} else if( "V".equals(ch) ) {
				if( "i".equals(next) && !"i".equals(nextNext)) {
					chU = "\u182D\u1826";
					i++;
				} else {
					chU = mapChar.get(ch);
				}
			} else if( "v".equals(ch) ) {
				if( "i".equals(next) && !"i".equals(nextNext)) {
					chU = "\u182A\u1826";
					i++;
				} else {
					chU = mapChar.get(ch);
				}
			} else if( "$".equals(ch) ) {
				if( "i".equals(next) && !"i".equals(nextNext)) {
					chU = "\u183A\u1826";
					i++;
				} else {
					chU = mapChar.get(ch);
				}
			} else if( "{".equals(ch) ) {
				if( "i".equals(next) && !"i".equals(nextNext)) {
					chU = "\u182B\u1826";
					i++;
				} else {
					chU = mapChar.get(ch);
				}
			} else if( "`".equals(ch) ) {
				if( "S".equals(next) || "s".equals(next)) {
					chU = "\u1831";
					i++;
				} else {
//					chU = mapChar.get(ch);
				}
			} else if( "~".equals(ch) ) {
				if( "F".equals(next) || "f".equals(next)) {
					chU = "\u1839";
					i++;
				} else if( "B".equals(next)) {
					chU = "\u1839\u1822";
					i++;
				} else if( "b".equals(next)) {
					chU = "\u1839\u1820";
					i++;
				} else if( "T".equals(next)) {
					chU = "\u1839\u1827";
					i++;
				} else if( "v".equals(next)) {
					chU = "\u1839\u1824";
					i++;
				} else if( "\"".equals(next)) {
					chU = "\u1839\u182F";
					i++;
				} else {
//					chU = mapChar.get(ch);
				}
			} else if( "z".equals(ch) ) {
				if("A".equals(prev) || "e".equals(prev)) {
					sb.deleteCharAt(sb.length()-1);
					chU = "\u1820";
				} else if( "A".equals(prev) ||
					"e".equals(prev) ||
					"a".equals(prev) ||
					"e".equals(prev) ||
					"O".equals(prev) ||
					"o".equals(prev) ||
					"i".equals(prev) ||
					"B".equals(prev) ||
					"b".equals(prev) ||
					"K".equals(prev) ||
					"k".equals(prev) ||
					"T".equals(prev) ||
					"V".equals(prev) ||
					"#".equals(prev) ||
					"$".equals(prev) ||
					"^".equals(prev) ||
					"@".equals(prev) ||
					"{".equals(prev) ||
					"]".equals(prev)
				) {

					chU = "\u1828";
				} else {
					chU = mapChar.get(ch);
				}
			} else if( "Z".equals(ch) ) {
				chU = "";
			} else if( ",".equals(ch) ) {
				chU = "";
			} else {
				if( mapChar.containsKey(ch) ) {
					chU = mapChar.get(ch);
				} else {
					chU = ch;
				}
			} // "`"

			sb.append( chU );
		}

		String result = sb.toString();
		if(isMale) {
			result = result.replaceAll("\u1821", "\u1820");
			result = result.replaceAll("\u1825", "\u1823");
			result = result.replaceAll("\u1826", "\u1824");
		}
		if(isFemale) {
			result = result.replaceAll("\u1820", "\u1821");
			result = result.replaceAll("\u1823", "\u1825");
			result = result.replaceAll("\u1824", "\u1826");
		}

		mapCorrection.put(word, result);
		
		return result;

	}

}
