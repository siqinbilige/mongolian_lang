package org.mongol.lang.siqinbilige.utils;

import java.text.CharacterIterator;
import java.text.StringCharacterIterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UtilsSibe {

	public static final String I	= "\u185E";

	public static final String [][] ROMAN_SIBE_TABLE = {
		{"*","\u180A"}, 
		{"+","\u180B"},
		{",","\u180C"},
		{"-","\u180D"},
		{".","\u180E"},
		{"0","\u202F"},

		{"1","\u1820"},
		{"2","\u185D"},
		{"3","\u185E"},
		{"4","\u1823"},
		{"5","\u1860"},
		{"6","\u1861"},

		{"7","\u1828"},
		{"8","\u1829"},
		{"9","\u182A"},
		{"a","\u1866"},
		{"b","\u1863"},
		{"c","\u1864"},
		{"d","\u1865"},
		{"e","\u1830"},
		{"f","\u1867"},
		{"g","\u1868"},
		{"h","\u1869"},
		{"i","\u182F"},
		{"j","\u182E"},
		{"k","\u1834"},
		{"l","\u186A"},
		{"m","\u1836"},
		{"n","\u183A"},
		{"o","\u186C"},
		{"p","\u186D"},
		{"q","\u1837"},
		{"r","\u1838"},
		{"s","\u186B"},
		{"t","\u186E"},
		{"u","\u186F"},
		{"v","\u1870"},
		{"w","\u1871"},
		{"x","\u1877"}
//		{"y","\u1841"},
//		{"z","\u1842"}
	};

	public static boolean isSibeCharacter( char character, boolean include200D202F ) {
		boolean result = false;

		switch (character) {
		case 0x180A :
		case 0x180B :
		case 0x180C :
		case 0x180D :
		case 0x180E :

		case 0x1820 :
		case 0x185D :
		case 0x185E :
		case 0x1823 :
		case 0x1860 :
		case 0x1861 :

		case 0x1828 :
		case 0x1829 :
		case 0x182A :
		case 0x1866 :
		case 0x1863 :
		case 0x1864 :
		case 0x1865 :
		case 0x1830 :
		case 0x1867 :
		case 0x1868 :
		case 0x1869 :
		case 0x182F :
		case 0x182E :
		case 0x1834 :
		case 0x186A :
		case 0x1836 :
		case 0x183A :
		case 0x186C :
		case 0x186D :
		case 0x1837 :
		case 0x1838 :
		case 0x186B :
		case 0x186E :
		case 0x186F :
		case 0x1870:
		case 0x1871 :
		case 0x1877 :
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

	public static String convertSibeToIme( Map<String,String> rtMap, String text ) {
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


	static public String [] getSibeWords( String lineOfText ) {
		String [] words = null;
		Map<String,String> map = new HashMap<String,String>();
		List<String> list = new ArrayList<String>();

		CharacterIterator it = new StringCharacterIterator(lineOfText);
		StringBuilder sb = new StringBuilder();
		for (char ch=it.first(); ch != CharacterIterator.DONE; ch=it.next()) {
			if ( isSibeCharacter( ch,false ) ) {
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
