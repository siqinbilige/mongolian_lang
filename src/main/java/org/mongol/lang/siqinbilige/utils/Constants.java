package org.mongol.lang.siqinbilige.utils;

import java.util.LinkedHashMap;
import java.util.Map;

public class Constants {

	public static int SELECT_LIMIT = 100;

	@SuppressWarnings("serial")
	public static final Map<String , String> DICTIONARY_TYPE_MAP = new LinkedHashMap<String , String>() {{
	    put("1",	"ᠮᠣᠩᠭᠤᠯ ᠬᠢᠲᠠᠳ ᠲᠣᠯᠢ" );
	    put("2",	"ᠬᠢᠲᠠᠳ ᠮᠣᠩᠭᠤᠯ ᠲᠣᠯᠢ" );
	    put("3",	"ᠬᠢᠲᠠᠳ ᠬᠡᠪᠰᠢᠮᠡᠯ ᠦᠭᠡ᠎ᠶᠢᠨ ᠲᠣᠯᠢ" );
	    put("4",	"ᠬᠢᠲᠠᠳ ᠨᠡᠷ᠎ᠡ ᠲᠣᠮᠢᠶᠠᠨ᠎ᠤ ᠲᠣᠯᠢ" );
	}};

	@SuppressWarnings("serial")
	public static final Map<String , String> AUTHORITY_MAP = new LinkedHashMap<String , String>() {{
	    // put("ROLE_ADMINISTRATOR",	" ᠰᠢᠰᠲ᠋ᠧᠮ ᠵᠣᠬᠢᠶᠠᠭᠴᠢ");
	    put("ROLE_MANAGER",	" ᠬᠠᠮᠢᠶᠠᠷᠤᠭᠴᠢ ");
	    put("ROLE_EDITOR",	" ᠨᠠᠢᠷᠠᠭᠤᠯᠤᠭᠴᠢ");
	    put("ROLE_SERVICE",	" ᠦᠢᠯᠡᠴᠢᠯᠡᠭᠡᠨ");
	    put("ROLE_USER",	" ᠬᠡᠷᠡᠭᠯᠡᠭᠴᠢ");
	    put("ROLE_DEMO",	" ᠵᠢᠱ᠌ᠢᠶ᠎ᠡ");
	}};
	
	@SuppressWarnings("serial")
	public static final Map<String , String> ENABLED_MAP = new LinkedHashMap<String , String>() {{
	    put("1",	"ᠠᠮᠢᠳᠤ");
	    put("0",	"ᠠᠮᠢᠳᠤ ᠪᠤᠰᠤ");
	}};
	
	public static final String CONVERT_TYPE_CYRILLIC	= "1";
	public static final String CONVERT_TYPE_MONGOLIAN	= "2";
	public static final String CONVERT_TYPE_MENKSOFT	= "3";
	public static final String CONVERT_TYPE_SAINBILIG	= "4";
	public static final String CONVERT_TYPE_HAS			= "5";
	public static final String CONVERT_TYPE_FANGZHENG	= "9";

	@SuppressWarnings("serial")
	public static final Map<String , String> CONVERT_MAP = new LinkedHashMap<String , String>() {{
	    put(CONVERT_TYPE_CYRILLIC,	" ᠺᠢᠷᠢᠯ");
	    put(CONVERT_TYPE_MONGOLIAN,	" ᠮᠣᠩᠭᠤᠯ");
	    put(CONVERT_TYPE_MENKSOFT,	" ᠮᠥᠩᠬᠡᠭᠠᠯ");
	    put(CONVERT_TYPE_SAINBILIG,	" ᠰᠠᠢᠨᠪᠢᠯᠢᠭ᠌");
//	    put(CONVERT_TYPE_FANGZHENG,	"方正");
	}};

	@SuppressWarnings("serial")
	public static final Map<String , String> CONVERT_MAP_MW = new LinkedHashMap<String , String>() {{
	    put(CONVERT_TYPE_MONGOLIAN,	"标准编码");
	    put(CONVERT_TYPE_MENKSOFT,	"蒙科立（旧）");
	    put(CONVERT_TYPE_SAINBILIG,	"赛因编码");
	    put(CONVERT_TYPE_HAS,		"哈斯");
//	    put(CONVERT_TYPE_FANGZHENG,	"方正");
	}};

	@SuppressWarnings("serial")
	public static final Map<String , String> CONVERT_MAP_FZ = new LinkedHashMap<String , String>() {{
	    put(CONVERT_TYPE_MONGOLIAN,	"标准编码");
	    put(CONVERT_TYPE_FANGZHENG,	"方正编码");
	}};

}
