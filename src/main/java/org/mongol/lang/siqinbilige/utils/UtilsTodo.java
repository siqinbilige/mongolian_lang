package org.mongol.lang.siqinbilige.utils;

import java.text.CharacterIterator;
import java.text.StringCharacterIterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class UtilsTodo {

	public static final String [][] ROMAN_TODO_TABLE = {
		{"*","\u180A"}, 
		{"+","\u180B"},
		{",","\u180C"},
		{"-","\u180D"},
		{".","\u202F"},
		{"0","\u1820"},

		{"1","\u1844"},
		{"2","\u1845"},
		{"3","\u1846"},
		{"4","\u1847"},
		{"5","\u1848"},
		{"6","\u1849"},
		{"7","\u1843"},
		{"8","\u1828"},

		{"9","\u184A"},
		{"a","\u184B"},
		{"b","\u184C"},
		{"c","\u184D"},
		{"d","\u184E"},
		{"e","\u182F"},
		{"f","\u184F"},
		{"g","\u1830"},
		{"h","\u1831"},
		{"i","\u1850"},
		{"j","\u1851"},
		{"k","\u1852"},
		{"l","\u1834"},
		{"m","\u1853"},
		{"n","\u1854"},
		{"o","\u1855"},
		{"p","\u1837"},

		{"q","\u1856"},
		{"r","\u1838"},
		{"s","\u1857"},
		{"t","\u1858"},
		{"u","\u1859"},
		{"v","\u185A"},
		{"w","\u185C"},
		{"x","\u183B"},
		{"y","\u185C"},
		{"z","\u1840"}
	};

	public static final String ECE		= "ᡄᡔᡄ";
	public static final String IN		= "ᡅᠨ";
	public static final String GIN		= "ᡎᡅᡅ᠋ᠨ";
	public static final String NI		= "ᠨᡅ";
	public static final String DV		= "ᡑᡇ";
	public static final String DU		= "ᡑᡉ";
	public static final String TV		= "ᡐᡇ";
	public static final String TU		= "ᡐᡉ";
	public static final String BEN		= "ᡋᡄᡃᠨ";
	public static final String YEN		= "ᡕᡄᡃᠨ";
	public static final String BER		= "ᡋᡄᡃᠷ";
	public static final String YER		= "ᡕᡄᡃᠷ";
	public static final String IGI		= "ᡅᡎᡅ";
	public static final String GI		= "ᡎᡅ";
	public static final String LVGA		= "ᠯᡇᡎᠠᡃ";
	public static final String LUGE		= "ᠯᡉᡎᡄᡃ";
	public static final String TAI		= "ᡐᠠᡅ";
	public static final String TEI		= "ᡐᡄᡅ";

	public static Map<String,String> getDagabvriMap() {
		Map<String,String> map = new HashMap<String,String>();
		map.put( ECE,	null) ;
		map.put( IN,	null) ;
		map.put( GIN,	null) ;
		map.put( NI,	null) ;
		map.put( DV,	null) ;
		map.put( DU,	null) ;
		map.put( TV,	null) ;
		map.put( TU,	null) ;
		map.put( BEN,	null) ;
		map.put( YEN,	null) ;
		map.put( BER,	null) ;
		map.put( YER,	null) ;
		map.put( IGI,	null) ;
		map.put( GI,	null) ;
		map.put( LVGA,	null) ;
		map.put( LUGE,	null) ;
		map.put( TAI,	null) ;
		map.put( TEI,	null) ;
		return map;
	}

	public static boolean isTodoCharacter( char character, boolean include200D202F ) {
		boolean result = false;

		switch (character) {
		case 0x180A :
		case 0x180B :
		case 0x180C :
		case 0x180D :
		case 0x1820 :
		case 0x1828 :
		case 0x182F :
		case 0x1830 :
		case 0x1831 :
		case 0x1834 :
		case 0x1837 :
		case 0x1838 :
		case 0x1840 :
		case 0x1843 :
		case 0x1844 :
		case 0x1845 :
		case 0x1846 :
		case 0x1847 :
		case 0x1848 :
		case 0x1849 :
		case 0x184A :
		case 0x184B :
		case 0x184C :
		case 0x184D :
		case 0x184E :
		case 0x184F :
		case 0x1850 :
		case 0x1851 :
		case 0x1852 :
		case 0x1853 :
		case 0x1854 :
		case 0x1855 :
		case 0x1856 :
		case 0x1857 :
		case 0x1858 :
		case 0x1859 :
		case 0x185A :
		case 0x185B :
		case 0x185C :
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

	public static String convertTodoToIme( Map<String,String> rtMap, String text ) {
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

	static public String [] getTodoWords( String lineOfText ) {
		String [] words = null;
		Map<String,String> map = new HashMap<String,String>();
		List<String> list = new ArrayList<String>();

		String line = lineOfText;

		CharacterIterator it = new StringCharacterIterator(line);
		StringBuilder sb = new StringBuilder();
		for (char ch=it.first(); ch != CharacterIterator.DONE; ch=it.next()) {
			if ( isTodoCharacter( ch, false ) ) {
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
