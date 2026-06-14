package org.mongol.lang.siqinbilige.utils;

import java.util.HashMap;
import java.util.Map;

public class ConverterFangZhengXML {

	public static final char SPACE = 0x0020;

	public static final char NIRVGV = 0x180A;
	public static final char FVS1 = 0x180B;
	public static final char FVS2 = 0x180C;
	public static final char FVS3 = 0x180D;
	public static final char MVS = 0x180E;

	public static final char ZWNJ = 0x200C;
	public static final char ZWJ = 0x200D;
	public static final char NNBSP = 0x202F;

    public static Map<String,String> DAGABVRI_MAP = new HashMap<String,String>();

    public static String convertToFangZheng(String lineOfText) {

		if (lineOfText == null || lineOfText.trim().length() <= 0) {
			return lineOfText;
		}

    	if( DAGABVRI_MAP.size() <= 0 ) {
    		DAGABVRI_MAP = UtilsMongolianDagabvri.getDagabvriMap();
    	}

		StringBuffer sbLine = new StringBuffer();
		StringBuffer sb = new StringBuffer();
		int lastIndex = lineOfText.length() - 1;
		for (int i = 0; i <= lastIndex; i++) {
			char ch = lineOfText.charAt(i);
			if (UtilsMongolian.isMonglianCharacter(ch,true)) {
				if (ch == ZWJ) {
					sb.append(NIRVGV);
				} else if (ch == NNBSP) {
					sb.append(MVS);
				} else {
					sb.append(ch);
				}
			} else {
				if (sb.length() > 0) {
					String word = convertToFangZhengOneWord(sb.toString());
					if( word.startsWith( String.valueOf(NNBSP) ) ) {
						if( sbLine != null  && sbLine.length() > 0) {
							while ( sbLine.length() > 0 && sbLine.charAt(sbLine.length()-1) == SPACE ) {
								sbLine.setLength(sbLine.length() - 1);
							}
						}
					}
					sbLine.append(word);
				}
				sb = new StringBuffer("");

				sbLine.append(ch);
			}

		}

		if (sb.length() > 0) {
			String word = convertToFangZhengOneWord(sb.toString());
			if( word.startsWith( String.valueOf(NNBSP) ) ) {
				if( sbLine != null  && sbLine.length() > 0) {
					while ( sbLine.length() > 0 && sbLine.charAt(sbLine.length()-1) == SPACE ) {
						sbLine.setLength(sbLine.length() - 1);
					}
				}
			}
			sbLine.append(word);
		}
		sb = new StringBuffer("");
		
		return sbLine.toString();
	}

	private static String convertToFangZhengOneWord(String word) {
		StringBuffer sb = new StringBuffer();

		int lastIndex = word.length() - 1;
		for (int i = 0; i <= lastIndex; i++) {
			char prev = ' ';
			if (i > 0) {
				prev = word.charAt(i - 1);
			}
			char next = ' ';
			if (i < lastIndex) {
				next = word.charAt(i + 1);
			}
			char nextNext = ' ';
			if (i < ( lastIndex - 1 ) ) {
				nextNext = word.charAt(i + 2);
			}
			char ch = word.charAt(i);
			if (UtilsMongolian.isMonglianCharacter(ch,true)) {
				if (ch == 0x1822 ) {
					if ( ( prev == 0x1820 || prev == 0x1821 || prev == 0x1823 || prev == 0x1824 || prev == 0x1827 || ( i > 2 && prev == 0x1825 ) || ( i > 2 && prev == 0x1826 ) ) &&
							( i<lastIndex && next != MVS ) ) {
						sb.append('\u1836');
						sb.append(ch);
					} else if( i == 0 && next == FVS1 ) {
						sb.append('\u1836');
					} else if( i > 0 && next == FVS3 ) {
						sb.append(ch);
						i++;
					} else {
						sb.append(ch);
					}
				} else if ( ( ch == 0x1823 || ch == 0x1824 || ch == 0x1825 || ch == 0x1826 ) && next == MVS && ( nextNext == 0x1820 || nextNext == 0x1821 ) ) {
					sb.append('\u1838');
				} else if (ch == 0x182D && ( prev == 0x1830 || prev == 0x1833) ) {
					sb.append('\u182C');
				} else if (ch == 0x1831) {
					if (next == 0x1822 && lastIndex > 1) {
						sb.append('\u1830');
					} else if( next == FVS2 ) {
						sb.append(ch);
						i++;
					} else {
						sb.append(ch);
					}
				} else {
					sb.append(ch);
				}
			} else {
				sb.append(ch);
			}
		}

		String wordNew = sb.toString();

		if( MONGOL_TO_FZ_CAGANTQLVGAI_MAP.containsKey(wordNew) ) {
			wordNew = MONGOL_TO_FZ_CAGANTQLVGAI_MAP.get(wordNew);
		} else if( MONGOL_TO_FZ_DAGABVRI_MAP.containsKey(wordNew) ) {
			wordNew = MONGOL_TO_FZ_DAGABVRI_MAP.get(wordNew);
		} else {
			String words [] = UtilsMongolianDagabvri.splitWithDagabvri(wordNew); // FZ_TO_MONGOL_CAGANTQLVGAI_MAP
			sb = new StringBuffer();
			for (int j = 0; j < words.length; j++) {
				if( j > 0 && words[j].length() > 0 ) {
					if( DAGABVRI_MAP.containsKey(words[j]) && !UtilsMongolianDagabvri.EQE.equals(words[j]) ) {
						words[j] = NNBSP + words[j];
					} else {
						if( UtilsMongolianDagabvri.AQA.equals(words[j]) ) {
							words[j] = UtilsMongolianDagabvri.EQE;
						}
						words[j] = SPACE + words[j];
					}
				} else {
					if( MONGOL_TO_FZ_CAGANTQLVGAI_MAP.containsKey(words[j]) ) {
						words[j] = MONGOL_TO_FZ_CAGANTQLVGAI_MAP.get(words[j]);
					}
				}
			
				sb.append(words[j]);
			}
			wordNew = sb.toString();
		}

		return wordNew;
	}

	public static String convertToMongol(String lineOfText) {

    	if (lineOfText == null || lineOfText.trim().length() <= 0) {
			return lineOfText;
		}

    	if( DAGABVRI_MAP.size() <= 0 ) {
    		DAGABVRI_MAP = UtilsMongolianDagabvri.getDagabvriMap();
    	}

    	StringBuffer sbLine = new StringBuffer();
		StringBuffer sb = new StringBuffer();
		int lastIndex = lineOfText.length() - 1;
		for (int i = 0; i <= lastIndex; i++) {
			char ch = lineOfText.charAt(i);
			if (isMonglianCharacter(ch)) {
				if (ch == 0x181F) {
					sb.append(MVS);
				} else if (ch == 0x18AD) {
					sb.append(MVS);
				} else if (ch == ZWJ) {
					sb.append(NIRVGV);
				} else if (ch == NNBSP) {
					sb.append(MVS);
				} else {
					sb.append(ch);
				}
			} else {
				if (sb.length() > 0) {
					String word = convertToMongolOneWord(sb.toString());
					if( word.startsWith( String.valueOf(MVS) ) ) {
						if( sbLine != null  && sbLine.length() > 0) {
							while ( sbLine.length() > 0 && sbLine.charAt(sbLine.length()-1) == SPACE ) {
								sbLine.setLength(sbLine.length() - 1);
							}
						}
					}
					sbLine.append(word);
				}
				sb = new StringBuffer("");

				if ((ch >= 0x181A && ch <= 0x181F) || (ch >= 0x1843 && ch <= 0x18AF) ) {
					if( ch == 0x181A ) {
						sbLine.append(ch);
					} else if( ch == 0x181E ) {
						sbLine.append("\u180A");
					} else if( ch == 0x181F ) {
						sbLine.append("\u180A");
					} else if( ch == 0x187A ) {
						sbLine.append("\uFF0D"); // －
					} else if( ch == 0x187B ) {
						sbLine.append("\u00B7"); // ·
					} else if( ch == 0x187C ) {
						sbLine.append("\uFF1F"); // ?
					} else if( ch == 0x187D ) {
						sbLine.append("\uFF01"); // !
					} else if( ch == 0x187E ) {
						sbLine.append("\u1803"); // ᠃
					} else if( ch == 0x18AE ) {
						sbLine.append("\u2048"); // ⁈
					} else if( ch == 0x18AF ) {
						sbLine.append("\u2049"); // ⁉
					} else {
						System.out.println("[" + String.valueOf(ch) + "]");
					}
				} else if (ch != 0xFEFF) {
					sbLine.append(ch);
				}
			}

		}

		if (sb.length() > 0) {
			String word = convertToMongolOneWord(sb.toString());
			if( word.startsWith( String.valueOf(MVS) ) ) {
				if( sbLine != null  && sbLine.length() > 0) {
					while ( sbLine.length() > 0 && sbLine.charAt(sbLine.length()-1) == SPACE ) {
						sbLine.setLength(sbLine.length() - 1);
					}
				}
			}
			sbLine.append(word);
		}
		sb = new StringBuffer("");
		
		return sbLine.toString();
	}

	private static String convertToMongolOneWord(String word) {
		StringBuffer sb = new StringBuffer();

		int lastIndex = word.length() - 1;
		for (int i = 0; i <= lastIndex; i++) {
			char prev = ' ';
			if (i > 0) {
				prev = word.charAt(i - 1);
			}
			char next = ' ';
			if (i < lastIndex) {
				next = word.charAt(i + 1);
			}
			char ch = word.charAt(i);
			if (isMonglianCharacter(ch)) {
				if (ch == 0x18AD) {
					sb.append(MVS);
				} else if (ch == 0x1822 ) {
					if (
						(
							prev == 0x1820 ||
							prev == 0x1821 ||
							prev == 0x1823 ||
							prev == 0x1824 ||
							prev == 0x1827 ||
							( i > 2 && prev == 0x1825 ) ||
							( i > 2 && prev == 0x1826 )
						)
						&& next == 0x1822 ) {
						sb.append(ch);
						i++;
					} else if ( ( prev == 0x1823 || prev == 0x1824 ) && next != 0x1822 && ( i==1 || i==2 ) ) {
						if (sb.length() > 0) {
							sb.setLength(sb.length() - 1);
						}
						sb.append("\u1826");
					} else {
						sb.append(ch);
					}
				} else if (ch == 0x182D && prev == 0x1828 && next > 0x1827 ) {
					if (sb.length() > 0) {
						sb.setLength(sb.length() - 1);
					}
					sb.append("\u1829");
				} else if (ch == 0x1836 ) {
					if( next == FVS1 && i > 0 ) {
						sb.append(ch);
						i++;
					} else if ((	prev == 0x1820 ||
									prev == 0x1821 ||
									prev == 0x1823 ||
									prev == 0x1824 ||
									prev == 0x1827 ||
									( i > 2 && prev == 0x1825 ) ||
									( i > 2 && prev == 0x1826 )
								) && next == 0x1822 ) {
					} else {
						sb.append(ch);
					}
				} else {
					sb.append(ch);
				}
			} else {
				sb.append(ch);
			}
		}

		String wordNew = sb.toString();

		if( FZ_TO_MONGOL_CAGANTQLVGAI_MAP.containsKey(wordNew) ) {
			wordNew = FZ_TO_MONGOL_CAGANTQLVGAI_MAP.get(wordNew);
		} else if( FZ_TO_MONGOL_DAGABVRI_MAP.containsKey(wordNew) ) {
			wordNew = FZ_TO_MONGOL_DAGABVRI_MAP.get(wordNew);
		} else {
			String words [] = UtilsMongolianDagabvri.splitWithDagabvri(wordNew); // FZ_TO_MONGOL_CAGANTQLVGAI_MAP
			sb = new StringBuffer();
			for (int j = 0; j < words.length; j++) {
				if( FZ_TO_MONGOL_DAGABVRI_MAP.containsKey(words[j]) ) {
					words[j] = FZ_TO_MONGOL_DAGABVRI_MAP.get( words[j] );
				} else if( FZ_TO_MONGOL_CAGANTQLVGAI_MAP.containsKey(words[j]) ) {
					words[j] = FZ_TO_MONGOL_CAGANTQLVGAI_MAP.get( words[j] );
				}
				if( j > 0 && words[j].length() > 0 && words[j].charAt(0) != MVS ) {
					words[j] = MVS + words[j];
				}
				sb.append(words[j]);
			}
			wordNew = sb.toString();
		}

		return wordNew;
	}

	private static boolean isMonglianCharacter(char character) {
		boolean result = false;

		if (character == NIRVGV) {
			result = true;
		} else if (character == MVS) {
			result = true;
		} else if (character == FVS1 || character == FVS2 || character == FVS3) {
			result = true;
		} else if ((character >= 0x1820) && (character <= 0x1842)) {
			result = true;
		} else if (character == ZWJ) {
			result = true;
		} else if (character == 0x181E) {
			result = true;
		} else if (character == 0x181F) {
			result = true;
		} else if (character == 0x18AD) {
			result = true;
		} else if (character == NNBSP) {
			result = true;
		}

		return result;
	}

	@SuppressWarnings("serial")
	public static final Map<String , String> MONGOL_TO_FZ_CAGANTQLVGAI_MAP = new HashMap<String , String>() {{
		put("ᠨᠣ᠌","ᠨᠣ" );
		put("ᠨᠤ᠌","ᠨᠤ" );
		put("ᠨᠥ᠍","ᠨᠥ" );
		put("ᠨᠦ᠍","ᠨᠦ" );
		put("ᠮᠣ᠌","ᠮᠣ" );
		put("ᠮᠤ᠌","ᠮᠤ" );
		put("ᠮᠥ᠍","ᠮᠥ" );
		put("ᠮᠦ᠍","ᠮᠦ" );
		put("ᠯᠣ᠌","ᠯᠣ" );
		put("ᠯᠤ᠌","ᠯᠤ" );
		put("ᠯᠥ᠍","ᠯᠥ" );
		put("ᠯᠦ᠍","ᠯᠦ" );
		put("ᠰᠣ᠌","ᠰᠣ" );
		put("ᠰᠤ᠌","ᠰᠤ" );
		put("ᠰᠥ᠍","ᠰᠥ" );
		put("ᠰᠦ᠍","ᠰᠦ" );
		put("ᠱᠣ᠌","ᠱᠣ" );
		put("ᠱᠤ᠌","ᠱᠤ" );
		put("ᠱᠥ᠍","ᠱᠥ" );
		put("ᠱᠦ᠍","ᠱᠦ" );
		put("ᠲᠣ᠌","ᠲᠣ" );
		put("ᠲᠤ᠌","ᠲᠤ" );
		put("ᠲᠥ᠍","ᠲᠥ" );
		put("ᠲᠦ᠍","ᠲᠦ" );
		put("ᠳᠣ᠌","ᠳᠣ" );
		put("ᠳᠤ᠌","ᠳᠤ" );
		put("ᠳᠥ᠍","ᠳᠥ" );
		put("ᠳᠦ᠍","ᠳᠦ" );
		put("ᠴᠣ᠌","ᠴᠣ" );
		put("ᠴᠤ᠌","ᠴᠤ" );
		put("ᠴᠥ᠍","ᠴᠥ" );
		put("ᠴᠦ᠍","ᠴᠦ" );
		put("ᠵᠣ᠌","ᠵᠣ" );
		put("ᠵᠤ᠌","ᠵᠤ" );
		put("ᠵᠥ᠍","ᠵᠥ" );
		put("ᠵᠦ᠍","ᠵᠦ" );
		put("ᠶᠣ᠌","ᠶᠣ" );
		put("ᠶᠤ᠌","ᠶᠤ" );
		put("ᠶᠥ᠍","ᠶᠥ" );
		put("ᠶᠦ᠍","ᠶᠦ" );
		put("ᠷᠣ᠌","ᠷᠣ" );
		put("ᠷᠤ᠌","ᠷᠤ" );
		put("ᠷᠥ᠍","ᠷᠥ" );
		put("ᠷᠦ᠍","ᠷᠦ" );
		put("ᠸᠣ᠌","ᠸᠣ" );
		put("ᠸᠤ᠌","ᠸᠤ" );
		put("ᠸᠥ᠍","ᠸᠥ" );
		put("ᠸᠦ᠍","ᠸᠦ" );
		put("ᠼᠣ᠌","ᠼᠣ" );
		put("ᠼᠤ᠌","ᠼᠤ" );
		put("ᠼᠥ᠍","ᠼᠥ" );
		put("ᠼᠦ᠍","ᠼᠦ" );
		put("ᠽᠣ᠌","ᠽᠣ" );
		put("ᠽᠤ᠌","ᠽᠤ" );
		put("ᠽᠥ᠍","ᠽᠥ" );
		put("ᠽᠦ᠍","ᠽᠦ" );
		put("ᠾᠣ᠌","ᠾᠣ" );
		put("ᠾᠤ᠌","ᠾᠤ" );
		put("ᠾᠥ᠍","ᠾᠥ" );
		put("ᠾᠦ᠍","ᠾᠦ" );
		put("ᠿᠣ᠌","ᠿᠣ" );
		put("ᠿᠤ᠌","ᠿᠤ" );
		put("ᠿᠥ᠍","ᠿᠥ" );
		put("ᠿᠦ᠍","ᠿᠦ" );
		put("ᡀᠣ᠌","ᡀᠣ" );
		put("ᡀᠤ᠌","ᡀᠤ" );
		put("ᡀᠥ᠍","ᡀᠥ" );
		put("ᡀᠦ᠍","ᡀᠦ" );
		put("ᠪᠥ᠌","ᠪᠥ" );
		put("ᠪᠦ᠌","ᠪᠦ" );
		put("ᠫᠥ᠌","ᠫᠥ" );
		put("ᠫᠦ᠌","ᠫᠦ" );
		put("ᠬᠥ᠌","ᠬᠥ" );
		put("ᠬᠦ᠌","ᠬᠦ" );
		put("ᠭᠥ᠌","ᠭᠥ" );
		put("ᠭᠦ᠌","ᠭᠦ" );
		put("ᠹᠥ᠌","ᠹᠥ" );
		put("ᠹᠦ᠌","ᠹᠦ" );
		put("ᠺᠥ᠌","ᠺᠥ" );
		put("ᠺᠦ᠌","ᠺᠦ" );
		put("ᠻᠥ᠌","ᠻᠥ" );
		put("ᠻᠦ᠌","ᠻᠦ" );

		put("ᠨᠣ","ᠨᠣ᠋" );
		put("ᠨᠤ","ᠨᠤ᠋" );
		put("ᠨᠥ","ᠨᠥ᠋" );
		put("ᠨᠦ","ᠨᠦ᠋" );
		put("ᠮᠣ","ᠮᠣ᠋" );
		put("ᠮᠤ","ᠮᠤ᠋" );
		put("ᠮᠥ","ᠮᠥ᠋" );
		put("ᠮᠦ","ᠮᠦ᠋" );
		put("ᠯᠣ","ᠯᠣ᠋" );
		put("ᠯᠤ","ᠯᠤ᠋" );
		put("ᠯᠥ","ᠯᠥ᠋" );
		put("ᠯᠦ","ᠯᠦ᠋" );
		put("ᠰᠣ","ᠰᠣ᠋" );
		put("ᠰᠤ","ᠰᠤ᠋" );
		put("ᠰᠥ","ᠰᠥ᠋" );
		put("ᠰᠦ","ᠰᠦ᠋" );
		put("ᠱᠣ","ᠱᠣ᠋" );
		put("ᠱᠤ","ᠱᠤ᠋" );
		put("ᠱᠥ","ᠱᠥ᠋" );
		put("ᠱᠦ","ᠱᠦ᠋" );
		put("ᠲᠣ","ᠲᠣ᠋" );
		put("ᠲᠤ","ᠲᠤ᠋" );
		put("ᠲᠥ","ᠲᠥ᠋" );
		put("ᠲᠦ","ᠲᠦ᠋" );
		put("ᠳᠣ","ᠳᠣ᠋" );
		put("ᠳᠤ","ᠳᠤ᠋" );
		put("ᠳᠥ","ᠳᠥ᠋" );
		put("ᠳᠦ","ᠳᠦ᠋" );
		put("ᠴᠣ","ᠴᠣ᠋" );
		put("ᠴᠤ","ᠴᠤ᠋" );
		put("ᠴᠥ","ᠴᠥ᠋" );
		put("ᠴᠦ","ᠴᠦ᠋" );
		put("ᠵᠣ","ᠵᠣ᠋" );
		put("ᠵᠤ","ᠵᠤ᠋" );
		put("ᠵᠥ","ᠵᠥ᠋" );
		put("ᠵᠦ","ᠵᠦ᠋" );
		put("ᠶᠣ","ᠶᠣ᠋" );
		put("ᠶᠤ","ᠶᠤ᠋" );
		put("ᠶᠥ","ᠶᠥ᠋" );
		put("ᠶᠦ","ᠶᠦ᠋" );
		put("ᠷᠣ","ᠷᠣ᠋" );
		put("ᠷᠤ","ᠷᠤ᠋" );
		put("ᠷᠥ","ᠷᠥ᠋" );
		put("ᠷᠦ","ᠷᠦ᠋" );
		put("ᠸᠣ","ᠸᠣ᠋" );
		put("ᠸᠤ","ᠸᠤ᠋" );
		put("ᠸᠥ","ᠸᠥ᠋" );
		put("ᠸᠦ","ᠸᠦ᠋" );
		put("ᠼᠣ","ᠼᠣ᠋" );
		put("ᠼᠤ","ᠼᠤ᠋" );
		put("ᠼᠥ","ᠼᠥ᠋" );
		put("ᠼᠦ","ᠼᠦ᠋" );
		put("ᠽᠣ","ᠽᠣ᠋" );
		put("ᠽᠤ","ᠽᠤ᠋" );
		put("ᠽᠥ","ᠽᠥ᠋" );
		put("ᠽᠦ","ᠽᠦ᠋" );
		put("ᠾᠣ","ᠾᠣ᠋" );
		put("ᠾᠤ","ᠾᠤ᠋" );
		put("ᠾᠥ","ᠾᠥ᠋" );
		put("ᠾᠦ","ᠾᠦ᠋" );
		put("ᠿᠣ","ᠿᠣ᠋" );
		put("ᠿᠤ","ᠿᠤ᠋" );
		put("ᠿᠥ","ᠿᠥ᠋" );
		put("ᠿᠦ","ᠿᠦ᠋" );
		put("ᡀᠣ","ᡀᠣ᠋" );
		put("ᡀᠤ","ᡀᠤ᠋" );
		put("ᡀᠥ","ᡀᠥ᠋" );
		put("ᡀᠦ","ᡀᠦ᠋" );
		put("ᠪᠥ","ᠪᠥ᠋" );
		put("ᠪᠦ","ᠪᠦ᠋" );
		put("ᠫᠥ","ᠫᠥ᠋" );
		put("ᠫᠦ","ᠫᠦ᠋" );
		put("ᠬᠥ","ᠬᠥ᠋" );
		put("ᠬᠦ","ᠬᠦ᠋" );
		put("ᠭᠥ","ᠭᠥ᠋" );
		put("ᠭᠦ","ᠭᠦ᠋" );
		put("ᠹᠥ","ᠹᠥ᠋" );
		put("ᠹᠦ","ᠹᠦ᠋" );
		put("ᠺᠥ","ᠺᠥ᠋" );
		put("ᠺᠦ","ᠺᠦ᠋" );
		put("ᠻᠥ","ᠻᠥ᠋" );
		put("ᠻᠦ","ᠻᠦ᠋" );

	}};

	@SuppressWarnings("serial")
	public static final Map<String , String> MONGOL_TO_FZ_DAGABVRI_MAP = new HashMap<String , String>() {{
		put("ᠡᠴᠡ",	MVS + UtilsMongolianDagabvri.EQE);
	}};

	@SuppressWarnings("serial")
	public static final Map<String , String> FZ_TO_MONGOL_CAGANTQLVGAI_MAP = new HashMap<String , String>() {{
		put("ᠨᠣ","ᠨᠣ᠌" );
		put("ᠨᠤ","ᠨᠤ᠌" );
		put("ᠨᠥ","ᠨᠥ᠍" );
		put("ᠨᠦ","ᠨᠦ᠍" );
		put("ᠮᠣ","ᠮᠣ᠌" );
		put("ᠮᠤ","ᠮᠤ᠌" );
		put("ᠮᠥ","ᠮᠥ᠍" );
		put("ᠮᠦ","ᠮᠦ᠍" );
		put("ᠯᠣ","ᠯᠣ᠌" );
		put("ᠯᠤ","ᠯᠤ᠌" );
		put("ᠯᠥ","ᠯᠥ᠍" );
		put("ᠯᠦ","ᠯᠦ᠍" );
		put("ᠰᠣ","ᠰᠣ᠌" );
		put("ᠰᠤ","ᠰᠤ᠌" );
		put("ᠰᠥ","ᠰᠥ᠍" );
		put("ᠰᠦ","ᠰᠦ᠍" );
		put("ᠱᠣ","ᠱᠣ᠌" );
		put("ᠱᠤ","ᠱᠤ᠌" );
		put("ᠱᠥ","ᠱᠥ᠍" );
		put("ᠱᠦ","ᠱᠦ᠍" );
		put("ᠲᠣ","ᠲᠣ᠌" );
		put("ᠲᠤ","ᠲᠤ᠌" );
		put("ᠲᠥ","ᠲᠥ᠍" );
		put("ᠲᠦ","ᠲᠦ᠍" );
		put("ᠳᠣ","ᠳᠣ᠌" );
		put("ᠳᠤ","ᠳᠤ᠌" );
		put("ᠳᠥ","ᠳᠥ᠍" );
		put("ᠳᠦ","ᠳᠦ᠍" );
		put("ᠴᠣ","ᠴᠣ᠌" );
		put("ᠴᠤ","ᠴᠤ᠌" );
		put("ᠴᠥ","ᠴᠥ᠍" );
		put("ᠴᠦ","ᠴᠦ᠍" );
		put("ᠵᠣ","ᠵᠣ᠌" );
		put("ᠵᠤ","ᠵᠤ᠌" );
		put("ᠵᠥ","ᠵᠥ᠍" );
		put("ᠵᠦ","ᠵᠦ᠍" );
		put("ᠶᠣ","ᠶᠣ᠌" );
		put("ᠶᠤ","ᠶᠤ᠌" );
		put("ᠶᠥ","ᠶᠥ᠍" );
		put("ᠶᠦ","ᠶᠦ᠍" );
		put("ᠷᠣ","ᠷᠣ᠌" );
		put("ᠷᠤ","ᠷᠤ᠌" );
		put("ᠷᠥ","ᠷᠥ᠍" );
		put("ᠷᠦ","ᠷᠦ᠍" );
		put("ᠸᠣ","ᠸᠣ᠌" );
		put("ᠸᠤ","ᠸᠤ᠌" );
		put("ᠸᠥ","ᠸᠥ᠍" );
		put("ᠸᠦ","ᠸᠦ᠍" );
		put("ᠼᠣ","ᠼᠣ᠌" );
		put("ᠼᠤ","ᠼᠤ᠌" );
		put("ᠼᠥ","ᠼᠥ᠍" );
		put("ᠼᠦ","ᠼᠦ᠍" );
		put("ᠽᠣ","ᠽᠣ᠌" );
		put("ᠽᠤ","ᠽᠤ᠌" );
		put("ᠽᠥ","ᠽᠥ᠍" );
		put("ᠽᠦ","ᠽᠦ᠍" );
		put("ᠾᠣ","ᠾᠣ᠌" );
		put("ᠾᠤ","ᠾᠤ᠌" );
		put("ᠾᠥ","ᠾᠥ᠍" );
		put("ᠾᠦ","ᠾᠦ᠍" );
		put("ᠿᠣ","ᠿᠣ᠌" );
		put("ᠿᠤ","ᠿᠤ᠌" );
		put("ᠿᠥ","ᠿᠥ᠍" );
		put("ᠿᠦ","ᠿᠦ᠍" );
		put("ᡀᠣ","ᡀᠣ᠌" );
		put("ᡀᠤ","ᡀᠤ᠌" );
		put("ᡀᠥ","ᡀᠥ᠍" );
		put("ᡀᠦ","ᡀᠦ᠍" );
		put("ᠪᠥ","ᠪᠥ᠌" );
		put("ᠪᠦ","ᠪᠦ᠌" );
		put("ᠫᠥ","ᠫᠥ᠌" );
		put("ᠫᠦ","ᠫᠦ᠌" );
		put("ᠬᠥ","ᠬᠥ᠌" );
		put("ᠬᠦ","ᠬᠦ᠌" );
		put("ᠭᠥ","ᠭᠥ᠌" );
		put("ᠭᠦ","ᠭᠦ᠌" );
		put("ᠹᠥ","ᠹᠥ᠌" );
		put("ᠹᠦ","ᠹᠦ᠌" );
		put("ᠺᠥ","ᠺᠥ᠌" );
		put("ᠺᠦ","ᠺᠦ᠌" );
		put("ᠻᠥ","ᠻᠥ᠌" );
		put("ᠻᠦ","ᠻᠦ᠌" );

		put("ᠨᠣ᠋","ᠨᠣ" );
		put("ᠨᠤ᠋","ᠨᠤ" );
		put("ᠨᠥ᠋","ᠨᠥ" );
		put("ᠨᠦ᠋","ᠨᠦ" );
		put("ᠮᠣ᠋","ᠮᠣ" );
		put("ᠮᠤ᠋","ᠮᠤ" );
		put("ᠮᠥ᠋","ᠮᠥ" );
		put("ᠮᠦ᠋","ᠮᠦ" );
		put("ᠯᠣ᠋","ᠯᠣ" );
		put("ᠯᠤ᠋","ᠯᠤ" );
		put("ᠯᠥ᠋","ᠯᠥ" );
		put("ᠯᠦ᠋","ᠯᠦ" );
		put("ᠰᠣ᠋","ᠰᠣ" );
		put("ᠰᠤ᠋","ᠰᠤ" );
		put("ᠰᠥ᠋","ᠰᠥ" );
		put("ᠰᠦ᠋","ᠰᠦ" );
		put("ᠱᠣ᠋","ᠱᠣ" );
		put("ᠱᠤ᠋","ᠱᠤ" );
		put("ᠱᠥ᠋","ᠱᠥ" );
		put("ᠱᠦ᠋","ᠱᠦ" );
		put("ᠲᠣ᠋","ᠲᠣ" );
		put("ᠲᠤ᠋","ᠲᠤ" );
		put("ᠲᠥ᠋","ᠲᠥ" );
		put("ᠲᠦ᠋","ᠲᠦ" );
		put("ᠳᠣ᠋","ᠳᠣ" );
		put("ᠳᠤ᠋","ᠳᠤ" );
		put("ᠳᠥ᠋","ᠳᠥ" );
		put("ᠳᠦ᠋","ᠳᠦ" );
		put("ᠴᠣ᠋","ᠴᠣ" );
		put("ᠴᠤ᠋","ᠴᠤ" );
		put("ᠴᠥ᠋","ᠴᠥ" );
		put("ᠴᠦ᠋","ᠴᠦ" );
		put("ᠵᠣ᠋","ᠵᠣ" );
		put("ᠵᠤ᠋","ᠵᠤ" );
		put("ᠵᠥ᠋","ᠵᠥ" );
		put("ᠵᠦ᠋","ᠵᠦ" );
		put("ᠶᠣ᠋","ᠶᠣ" );
		put("ᠶᠤ᠋","ᠶᠤ" );
		put("ᠶᠥ᠋","ᠶᠥ" );
		put("ᠶᠦ᠋","ᠶᠦ" );
		put("ᠷᠣ᠋","ᠷᠣ" );
		put("ᠷᠤ᠋","ᠷᠤ" );
		put("ᠷᠥ᠋","ᠷᠥ" );
		put("ᠷᠦ᠋","ᠷᠦ" );
		put("ᠸᠣ᠋","ᠸᠣ" );
		put("ᠸᠤ᠋","ᠸᠤ" );
		put("ᠸᠥ᠋","ᠸᠥ" );
		put("ᠸᠦ᠋","ᠸᠦ" );
		put("ᠼᠣ᠋","ᠼᠣ" );
		put("ᠼᠤ᠋","ᠼᠤ" );
		put("ᠼᠥ᠋","ᠼᠥ" );
		put("ᠼᠦ᠋","ᠼᠦ" );
		put("ᠽᠣ᠋","ᠽᠣ" );
		put("ᠽᠤ᠋","ᠽᠤ" );
		put("ᠽᠥ᠋","ᠽᠥ" );
		put("ᠽᠦ᠋","ᠽᠦ" );
		put("ᠾᠣ᠋","ᠾᠣ" );
		put("ᠾᠤ᠋","ᠾᠤ" );
		put("ᠾᠥ᠋","ᠾᠥ" );
		put("ᠾᠦ᠋","ᠾᠦ" );
		put("ᠿᠣ᠋","ᠿᠣ" );
		put("ᠿᠤ᠋","ᠿᠤ" );
		put("ᠿᠥ᠋","ᠿᠥ" );
		put("ᠿᠦ᠋","ᠿᠦ" );
		put("ᡀᠣ᠋","ᡀᠣ" );
		put("ᡀᠤ᠋","ᡀᠤ" );
		put("ᡀᠥ᠋","ᡀᠥ" );
		put("ᡀᠦ᠋","ᡀᠦ" );
		put("ᠪᠥ᠋","ᠪᠥ" );
		put("ᠪᠦ᠋","ᠪᠦ" );
		put("ᠫᠥ᠋","ᠫᠥ" );
		put("ᠫᠦ᠋","ᠫᠦ" );
		put("ᠬᠥ᠋","ᠬᠥ" );
		put("ᠬᠦ᠋","ᠬᠦ" );
		put("ᠭᠥ᠋","ᠭᠥ" );
		put("ᠭᠦ᠋","ᠭᠦ" );
		put("ᠹᠥ᠋","ᠹᠥ" );
		put("ᠹᠦ᠋","ᠹᠦ" );
		put("ᠺᠥ᠋","ᠺᠥ" );
		put("ᠺᠦ᠋","ᠺᠦ" );
		put("ᠻᠥ᠋","ᠻᠥ" );
		put("ᠻᠦ᠋","ᠻᠦ" );

	    put("ᠢᠢ",	UtilsMongolianDagabvri.YI);
	    put("ᠢᠢᠨ",	UtilsMongolianDagabvri.YIN);

	    put("᠊ᠣᠣᠨ",	MVS + UtilsMongolianDagabvri.VD);
	    put("᠊ᠤᠤᠨ",	MVS + UtilsMongolianDagabvri.VD);
	    put("᠊ᠥᠥᠨ",	MVS + UtilsMongolianDagabvri.UD);
	    put("᠊ᠦᠦᠨ",	MVS + UtilsMongolianDagabvri.UD);

	    put("ᠳ᠋ᠡᠬᠡᠨ",	MVS + UtilsMongolianDagabvri.DEGEN);
	    put("ᠳ᠋ᠡᠭᠡᠨ",	MVS + UtilsMongolianDagabvri.DEGEN);

	    put("ᠳᠣᠭᠠᠷ",	"ᠳ᠋ᠤᠭᠠᠷ");
	    put("ᠳᠤᠭᠠᠷ",	"ᠳ᠋ᠤᠭᠠᠷ");
	    put("ᠳᠣᠭᠡᠷ",	"ᠳ᠋ᠦ᠍ᠭᠡᠷ");
	    put("ᠳᠤᠭᠡᠷ",	"ᠳ᠋ᠦ᠍ᠭᠡᠷ");

	    put("᠊ᠳᠣᠭᠠᠷ",	"ᠳ᠋ᠤᠭᠠᠷ");
	    put("᠊ᠳᠤᠭᠠᠷ",	"ᠳ᠋ᠤᠭᠠᠷ");
	    put("᠊ᠳᠣᠭᠡᠷ",	"ᠳ᠋ᠦ᠍ᠭᠡᠷ");
	    put("᠊ᠳᠤᠭᠡᠷ",	"ᠳ᠋ᠦ᠍ᠭᠡᠷ");
	    put("᠊ᠳᠥᠭᠡᠷ",	"ᠳ᠋ᠦ᠍ᠭᠡᠷ");
	    put("᠊ᠳᠦᠭᠡᠷ",	"ᠳ᠋ᠦ᠍ᠭᠡᠷ");

	    put("ᠳᠥᠩ",	"ᠳ᠋ᠦᠩ");
	    put("ᠳᠦᠩ",	"ᠳ᠋ᠦᠩ");

	    put("᠎ᠶ᠎ᠠ",	"᠎ᠵ᠎ᠠ");
	    put("᠎᠊ᠶ᠎ᠠ",	"᠎ᠵ᠎ᠠ");
	    put("ᠪᠤᠢ᠎ᠶ᠎ᠠ",	"ᠪᠤᠢ᠎ᠵ᠎ᠠ");
	}};

	public static final Map<String , String> FZ_TO_MONGOL_DAGABVRI_MAP = new HashMap<String , String>() {{
		put("ᠡᠴᠡ",	MVS + UtilsMongolianDagabvri.EQE);

		put("᠊ᠣ",		MVS + UtilsMongolianDagabvri.V);
		put("᠊ᠤ",		MVS + UtilsMongolianDagabvri.V);
		put("᠊ᠦ",		MVS + UtilsMongolianDagabvri.U);
		put("᠊ᠦ",		MVS + UtilsMongolianDagabvri.U);

		put("ᠬᠥ",		MVS + UtilsMongolianDagabvri.HU);
	    put("ᠬᠦ",		MVS + UtilsMongolianDagabvri.HU);

	    put("ᠴᠣ",	MVS + UtilsMongolianDagabvri.CV);
	    put("ᠴᠤ",	MVS + UtilsMongolianDagabvri.CV);
	    put("ᠴᠥ",	MVS + UtilsMongolianDagabvri.CU);
	    put("ᠴᠦ",	MVS + UtilsMongolianDagabvri.CU);
	    
	    put("᠊ᠢᠢᠨ",	MVS + UtilsMongolianDagabvri.YIN);
	    put("ᠵᠢᠨ",	MVS + UtilsMongolianDagabvri.YIN);
	    put("ᠵᠢ",		MVS + UtilsMongolianDagabvri.YI);
	    put("᠊ᠢᠢ",	MVS + UtilsMongolianDagabvri.YI);
	    put("ᠢ᠋",		MVS + UtilsMongolianDagabvri.I);
	    put("᠊ᠢ",		MVS + UtilsMongolianDagabvri.I);
	    put("᠊ᠶ",		MVS + UtilsMongolianDagabvri.I);

	    put("᠊ᠣᠨ",	MVS + UtilsMongolianDagabvri.VN);
	    put("᠊ᠤᠨ",	MVS + UtilsMongolianDagabvri.VN);
	    put("᠊ᠥᠨ",	MVS + UtilsMongolianDagabvri.UN);
	    put("᠊ᠦᠨ",	MVS + UtilsMongolianDagabvri.UN);

	    put("᠊ᠣᠣᠨ",	MVS + UtilsMongolianDagabvri.VD);
	    put("᠊ᠤᠤᠨ",	MVS + UtilsMongolianDagabvri.VD);
	    put("᠊ᠥᠥᠨ",	MVS + UtilsMongolianDagabvri.UD);
	    put("᠊ᠦᠦᠨ",	MVS + UtilsMongolianDagabvri.UD);

	    put("᠊ᠣᠳ",	MVS + UtilsMongolianDagabvri.VD);
	    put("᠊ᠤᠳ",	MVS + UtilsMongolianDagabvri.VD);
	    put("᠊ᠥᠳ",	MVS + UtilsMongolianDagabvri.UD);
	    put("᠊ᠥᠳ",	MVS + UtilsMongolianDagabvri.UD);

	    put("ᠵᠢᠨᠨ",	MVS + UtilsMongolianDagabvri.IYAN);
	    put("ᠵᠢᠨᠷ",	MVS + UtilsMongolianDagabvri.IYAR);
	    put("ᠵᠢᠡᠨ",	MVS + UtilsMongolianDagabvri.IYEN);
	    put("ᠵᠢᠡᠷ",	MVS + UtilsMongolianDagabvri.IYER);

	    put("ᠮᠢᠨᠢ",	MVS + UtilsMongolianDagabvri.MINI);
	    put("ᠴᠢᠨᠢ",	MVS + UtilsMongolianDagabvri.CINI);
	    put("ᠨᠢ",		MVS + UtilsMongolianDagabvri.NI);

	    put("ᠳᠠᠬᠢ",	MVS + UtilsMongolianDagabvri.DAHI);
	    put("ᠳ᠋ᠠᠬᠢ",	MVS + UtilsMongolianDagabvri.DAHI);
	    put("ᠳᠡᠬᠢ",	MVS + UtilsMongolianDagabvri.DEHI);
	    put("ᠳ᠋ᠡᠬᠢ",	MVS + UtilsMongolianDagabvri.DEHI);
	    
	    put("ᠳ᠋ᠣ",	MVS + UtilsMongolianDagabvri.DV);
	    put("ᠳ᠋ᠤ",	MVS + UtilsMongolianDagabvri.DV);
	    put("ᠳᠣ᠌",	MVS + UtilsMongolianDagabvri.DV);
	    put("ᠳᠣ",	MVS + UtilsMongolianDagabvri.DV);
	    put("ᠳ᠋ᠥ",	MVS + UtilsMongolianDagabvri.DU);
	    put("ᠳᠥ",	MVS + UtilsMongolianDagabvri.DU);
	    put("ᠳ᠋ᠦ",	MVS + UtilsMongolianDagabvri.DU);
	    put("ᠳᠦ",	MVS + UtilsMongolianDagabvri.DU);

	    put("ᠳᠣᠨᠢ",	MVS + UtilsMongolianDagabvri.DVNI);
	    put("ᠳ᠋ᠣᠨᠢ",	MVS + UtilsMongolianDagabvri.DVNI);
	    put("ᠳᠤᠨᠢ",	MVS + UtilsMongolianDagabvri.DVNI);
	    put("ᠳ᠋ᠤᠨᠢ",	MVS + UtilsMongolianDagabvri.DVNI);
	    put("ᠳᠦᠨᠢ",	MVS + UtilsMongolianDagabvri.DUNI);

	    put("ᠲᠣ",	MVS + UtilsMongolianDagabvri.TV);
	    put("ᠲᠤ",	MVS + UtilsMongolianDagabvri.TV);
	    put("ᠲᠥ",	MVS + UtilsMongolianDagabvri.TU);
	    put("ᠲᠦ",	MVS + UtilsMongolianDagabvri.TU);

	    put("ᠯᠣᠭ᠎ᠠ",	MVS + UtilsMongolianDagabvri.LVGA);
	    put("ᠯᠤᠭ᠎ᠠ",	MVS + UtilsMongolianDagabvri.LVGA);
	    put("ᠯᠥᠭᠡ",	MVS + UtilsMongolianDagabvri.LUGE);
	    put("ᠯᠦᠭᠡ",	MVS + UtilsMongolianDagabvri.LUGE);

	    put("᠊ᠣᠣ",	MVS + UtilsMongolianDagabvri.VV);
	    put("᠊ᠤᠤ",	MVS + UtilsMongolianDagabvri.VV);
	    put("᠊ᠥᠥ",	MVS + UtilsMongolianDagabvri.UU);
	    put("᠊ᠦᠦ",	MVS + UtilsMongolianDagabvri.UU);

	    put("ᠳ᠋ᠠᠭᠠᠨ",	MVS + UtilsMongolianDagabvri.DAGAN);

	    put("ᠣᠣᠨ",	MVS + UtilsMongolianDagabvri.VD);
	    put("ᠤᠤᠨ",	MVS + UtilsMongolianDagabvri.VD);
	    put("ᠥᠥᠨ",	MVS + UtilsMongolianDagabvri.UD);
	    put("ᠦᠦᠨ",	MVS + UtilsMongolianDagabvri.UD);

	}};

}
