package org.mongol.lang.siqinbilige.utils;

import java.text.CharacterIterator;
import java.text.StringCharacterIterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UtilsManchu {

	public static final String I	= "\u1873";

	public static final String [][] ROMAN_MANCHU_TABLE = {
		{"*","\u180A"}, 
		{"+","\u180B"},
		{",","\u180C"},
		{"-","\u180D"},
		{".","\u180E"},
		{"0","\u202F"},

		{"1","\u1820"},
		{"2","\u185D"},
		{"3","\u1873"},
		{"4","\u1823"},
		{"5","\u1860"},
		{"6","\u1861"},

		{"7","\u1828"},
		{"8","\u1829"},
		{"9","\u182A"},
		{"a","\u1866"},
		{"b","\u1830"},
		{"c","\u1867"},
		{"d","\u1874"},
		{"e","\u1864"},
		{"f","\u1865"},
		{"g","\u182E"},
		{"h","\u182F"},
		{"i","\u1868"},
		{"j","\u1869"},
		{"k","\u186E"},
		{"l","\u1834"},
		{"m","\u1835"},
		{"n","\u1836"},
		{"o","\u1875"},
		{"p","\u1838"},
		{"q","\u1876"},
		{"r","\u183A"},
		{"s","\u186C"},
		{"t","\u186D"},
		{"u","\u1877"},
		{"v","\u1871"},
		{"w","\u1870"},
		{"x","\u186F"}
//		{"y","\u1841"},
//		{"z","\u1842"}
	};

	public static boolean isManchuCharacter( char character, boolean include200D202F ) {
		boolean result = false;

		switch (character) {
		case 0x180A :
		case 0x180B :
		case 0x180C :
		case 0x180D :
		case 0x180E :

		case 0x1820 :
		case 0x185D :
		case 0x1873 :
		case 0x1823 :
		case 0x1860 :
		case 0x1861 :

		case 0x1828 :
		case 0x1829 :
		case 0x182A :
		case 0x1866 :
		case 0x1830 :
		case 0x1867 :
		case 0x1874 :
		case 0x1864 :
		case 0x1865 :
		case 0x182E :
		case 0x182F :
		case 0x1868 :
		case 0x1869 :
		case 0x186E :
		case 0x1834 :
		case 0x1835 :
		case 0x1836 :
		case 0x1875 :
		case 0x1838 :
		case 0x1876 :
		case 0x183A :
		case 0x186C :
		case 0x186D :
		case 0x1877 :
		case 0x1871 :
		case 0x1870 :
		case 0x186F :
			result = true;
			break;

		case 0x202F :
			if ( include200D202F ) {
				result = true;
			}
			break;
		default:
			break;
		}

		return result;
	}

	public static String convertManchuToIme( Map<String,String> rtMap, String text ) {
		if ( null == text || text.trim().length() <=0 ) {
			return text;
		}

		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < text.length(); i++) {
			String ch = text.substring( i, i+1 );
			if( rtMap.containsKey(ch) ) {
				sb.append(rtMap.get(ch));
			} else {
				sb.append(ch);
			}
		}

		return sb.toString();
	}


	static public String [] getManchuWords( String lineOfText ) {
		String [] words = null;
		Map<String,String> map = new HashMap<String,String>();
		List<String> list = new ArrayList<String>();

		CharacterIterator it = new StringCharacterIterator(lineOfText);
		StringBuilder sb = new StringBuilder();
		for (char ch=it.first(); ch != CharacterIterator.DONE; ch=it.next()) {
			if ( isManchuCharacter( ch,false ) ) {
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
}
