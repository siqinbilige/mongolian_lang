package org.mongol.lang.siqinbilige.utils;

import java.util.HashMap;
import java.util.Map;

public class ConverterSainBilig {

    public static final Map<String, String> MONGOL_PUNCTUATION_MAP = new HashMap<String, String>();
    static
    {
    	MONGOL_PUNCTUATION_MAP.put( "\uE234" , "\u1800" );
    	MONGOL_PUNCTUATION_MAP.put( "\uE235" , "\uFE15" );
    	MONGOL_PUNCTUATION_MAP.put( "\uE236" , "\u00B7" );
    	MONGOL_PUNCTUATION_MAP.put( "\uE237" , "\u1801" );
    	MONGOL_PUNCTUATION_MAP.put( "\uE238" , "\u1802" );
    	MONGOL_PUNCTUATION_MAP.put( "\uE239" , "\u1803" );
    	MONGOL_PUNCTUATION_MAP.put( "\uE23A" , "\u1804" );
    	MONGOL_PUNCTUATION_MAP.put( "\uE23B" , "\uFE10" );
    	MONGOL_PUNCTUATION_MAP.put( "\uE23C" , "\uFE14" );
    	MONGOL_PUNCTUATION_MAP.put( "\uE23D" , "\uFE16" );
    	MONGOL_PUNCTUATION_MAP.put( "\uE23E" , "\u2048" );
    	MONGOL_PUNCTUATION_MAP.put( "\uE23F" , "\u2049" );
		MONGOL_PUNCTUATION_MAP.put( "\uE240" , "\u2103" );
		MONGOL_PUNCTUATION_MAP.put( "\uE241" , "\u0025" );
		MONGOL_PUNCTUATION_MAP.put( "\uE242" , "\u0089" );
		MONGOL_PUNCTUATION_MAP.put( "\uE243" , "\uFE31" );
		MONGOL_PUNCTUATION_MAP.put( "\uE245" , "" );
		MONGOL_PUNCTUATION_MAP.put( "\uE2F2" , "\uFE35" );
		MONGOL_PUNCTUATION_MAP.put( "\uE2F3" , "\uFE36" );
		MONGOL_PUNCTUATION_MAP.put( "\uE2F4" , "\uFE3D" );
		MONGOL_PUNCTUATION_MAP.put( "\uE2F5" , "\uFE3E" );
		MONGOL_PUNCTUATION_MAP.put( "\uE2F6" , "\uFE3F" );
		MONGOL_PUNCTUATION_MAP.put( "\uE2F7" , "\uFE40" );
		MONGOL_PUNCTUATION_MAP.put( "\uE2F8" , "\uFE41" );
		MONGOL_PUNCTUATION_MAP.put( "\uE2F9" , "\uFE42" );
		MONGOL_PUNCTUATION_MAP.put( "\uE2FA" , "\uFE43" );
		MONGOL_PUNCTUATION_MAP.put( "\uE2FB" , "\uFE44" );
		MONGOL_PUNCTUATION_MAP.put( "\uE2FC" , "\uFE44" );
		MONGOL_PUNCTUATION_MAP.put( "\uE2FD" , "\uFE45" );
		MONGOL_PUNCTUATION_MAP.put( "\uE2FE" , "\u201B" );
		MONGOL_PUNCTUATION_MAP.put( "\uE2FF" , "\u1806" );
		MONGOL_PUNCTUATION_MAP.put( "\uE301" , "\uFE12" );
		MONGOL_PUNCTUATION_MAP.put( "\uE302" , "\uFE11" );
		MONGOL_PUNCTUATION_MAP.put( "\uE305" , "" );
    };

    public static final Map<String, String> MONGOL_CHAR_MAP = new HashMap<String, String>();
    static
    {
		MONGOL_CHAR_MAP.put( "\uE244" , "\u180A" );
		MONGOL_CHAR_MAP.put( "\uE245" , "" );
		MONGOL_CHAR_MAP.put( "\uE246" , "\u1820" );
		MONGOL_CHAR_MAP.put( "\uE247" , "\u1820" );
		MONGOL_CHAR_MAP.put( "\uE248" , "\u1820" );
		MONGOL_CHAR_MAP.put( "\uE249" , "\u1820" );
		MONGOL_CHAR_MAP.put( "\uE24A" , "\u1821" );
		MONGOL_CHAR_MAP.put( "\uE24B" , "\u1827" );
		MONGOL_CHAR_MAP.put( "\uE24C" , "\u1822" );
		MONGOL_CHAR_MAP.put( "\uE24D" , "\u1822" );
		MONGOL_CHAR_MAP.put( "\uE24E" , "\u1824" );
		MONGOL_CHAR_MAP.put( "\uE24F" , "\u1824" );
		MONGOL_CHAR_MAP.put( "\uE250" , "\u182A" );
		MONGOL_CHAR_MAP.put( "\uE251" , "\u1828" );
		MONGOL_CHAR_MAP.put( "\uE252" , "\u1828" );
		MONGOL_CHAR_MAP.put( "\uE253" , "\u180E\u1820" );
		MONGOL_CHAR_MAP.put( "\uE254" , "\u1829" );
		MONGOL_CHAR_MAP.put( "\uE255" , "\u1829" );
		MONGOL_CHAR_MAP.put( "\uE256" , "\u182A" );
		MONGOL_CHAR_MAP.put( "\uE257" , "\u182A\u1820" );
		MONGOL_CHAR_MAP.put( "\uE258" , "\u182A\u182F" );
		MONGOL_CHAR_MAP.put( "\uE259" , "\u182A\u182E" );
		MONGOL_CHAR_MAP.put( "\uE25A" , "\u182A\u1827" );
		MONGOL_CHAR_MAP.put( "\uE25B" , "\u182A\u1822" );
		MONGOL_CHAR_MAP.put( "\uE25C" , "\u182A\u1824" );
		MONGOL_CHAR_MAP.put( "\uE25D" , "\u182B" );
		MONGOL_CHAR_MAP.put( "\uE25E" , "\u182B\u1820" );
		MONGOL_CHAR_MAP.put( "\uE25F" , "\u182B\u1827" );
		MONGOL_CHAR_MAP.put( "\uE260" , "\u182B\u1822" );
		MONGOL_CHAR_MAP.put( "\uE261" , "\u182B\u1824" );
		MONGOL_CHAR_MAP.put( "\uE262" , "\u182B" );
		MONGOL_CHAR_MAP.put( "\uE263" , "\u182C" );
		MONGOL_CHAR_MAP.put( "\uE264" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE265" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE266" , "\u182D\u1821" );
		MONGOL_CHAR_MAP.put( "\uE267" , "\u182D\u182F" );
		MONGOL_CHAR_MAP.put( "\uE268" , "\u182D\u182E" );
		MONGOL_CHAR_MAP.put( "\uE269" , "\u182D\u1827" );
		MONGOL_CHAR_MAP.put( "\uE26A" , "\u182D\u1822" );
		MONGOL_CHAR_MAP.put( "\uE26B" , "\u182D\u1826" );
		MONGOL_CHAR_MAP.put( "\uE26C" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE26D" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE26E" , "\u180E\u1820" );
		MONGOL_CHAR_MAP.put( "\uE26F" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE270" , "\u182D" );
		MONGOL_CHAR_MAP.put( "\uE271" , "\u182E" );
		MONGOL_CHAR_MAP.put( "\uE272" , "\u182E" );
		MONGOL_CHAR_MAP.put( "\uE273" , "\u182E" );
		MONGOL_CHAR_MAP.put( "\uE274" , "\u182F" );
		MONGOL_CHAR_MAP.put( "\uE275" , "\u182F" );
		MONGOL_CHAR_MAP.put( "\uE276" , "\u182F" );
		MONGOL_CHAR_MAP.put( "\uE277" , "\u1830" );
		MONGOL_CHAR_MAP.put( "\uE278" , "\u1830" );
		MONGOL_CHAR_MAP.put( "\uE279" , "\u1830" );
		MONGOL_CHAR_MAP.put( "\uE27A" , "\u1831" );
		MONGOL_CHAR_MAP.put( "\uE27B" , "\u1831" );
		MONGOL_CHAR_MAP.put( "\uE27C" , "\u1831" );
		MONGOL_CHAR_MAP.put( "\uE27D" , "\u1832" );
		MONGOL_CHAR_MAP.put( "\uE27E" , "\u1833" );
		MONGOL_CHAR_MAP.put( "\uE27F" , "\u1834" );
		MONGOL_CHAR_MAP.put( "\uE280" , "\u1835" );
		MONGOL_CHAR_MAP.put( "\uE281" , "\u1836" );
		MONGOL_CHAR_MAP.put( "\uE282" , "\u183F" );
		MONGOL_CHAR_MAP.put( "\uE283" , "\u1837" );
		MONGOL_CHAR_MAP.put( "\uE284" , "\u1837" );
		MONGOL_CHAR_MAP.put( "\uE285" , "\u183C" );
		MONGOL_CHAR_MAP.put( "\uE286" , "\u183D" );
		MONGOL_CHAR_MAP.put( "\uE287" , "\u1841" );
		MONGOL_CHAR_MAP.put( "\uE288" , "\u1839" );
		MONGOL_CHAR_MAP.put( "\uE289" , "\u1839" );
		MONGOL_CHAR_MAP.put( "\uE28A" , "\u1839\u1820" );
		MONGOL_CHAR_MAP.put( "\uE28B" , "\u1839\u1827" );
		MONGOL_CHAR_MAP.put( "\uE28C" , "\u1839\u1822" );
		MONGOL_CHAR_MAP.put( "\uE28D" , "\u1839\u1824" );
		MONGOL_CHAR_MAP.put( "\uE28E" , "\u183A" );
		MONGOL_CHAR_MAP.put( "\uE28F" , "\u183A" );
		MONGOL_CHAR_MAP.put( "\uE290" , "\u183A\u1820" );
		MONGOL_CHAR_MAP.put( "\uE291" , "\u183A\u1827" );
		MONGOL_CHAR_MAP.put( "\uE292" , "\u183A\u1822" );
		MONGOL_CHAR_MAP.put( "\uE293" , "\u183A\u1823" );
		MONGOL_CHAR_MAP.put( "\uE294" , "\u180E\u1820" );
		MONGOL_CHAR_MAP.put( "\uE305" , "" );
		MONGOL_CHAR_MAP.put( "\uE306" , "\u1820" );
		MONGOL_CHAR_MAP.put( "\uE307" , "\u1820" );
		MONGOL_CHAR_MAP.put( "\uE308" , "\u1820" );
		MONGOL_CHAR_MAP.put( "\uE334" , "\u182E" );
		MONGOL_CHAR_MAP.put( "\uE335" , "\u182E" );
		MONGOL_CHAR_MAP.put( "\uE336" , "\u182E" );
		MONGOL_CHAR_MAP.put( "\uE337" , "\u182F" );
		MONGOL_CHAR_MAP.put( "\uE338" , "\u182F" );
		MONGOL_CHAR_MAP.put( "\uE339" , "\u182F" );
		MONGOL_CHAR_MAP.put( "\uE33A" , "\u1830" );
		MONGOL_CHAR_MAP.put( "\uE33B" , "\u1830" );
		MONGOL_CHAR_MAP.put( "\uE33C" , "\u1830" );
		MONGOL_CHAR_MAP.put( "\uE33D" , "\u1831" );
		MONGOL_CHAR_MAP.put( "\uE33E" , "\u1831" );
		MONGOL_CHAR_MAP.put( "\uE33F" , "\u1831" );
		MONGOL_CHAR_MAP.put( "\uE347" , "\u1837" );
		MONGOL_CHAR_MAP.put( "\uE348" , "\u1837" );
		MONGOL_CHAR_MAP.put( "\uE349" , "\u1834" );
		MONGOL_CHAR_MAP.put( "\uE34F" , "\u1838" );
		MONGOL_CHAR_MAP.put( "\uE351" , "\u183A\u1820" );
		MONGOL_CHAR_MAP.put( "\uE352" , "\u183A\u1849" );
		MONGOL_CHAR_MAP.put( "\uE353" , "\u183A\u1848" );
		MONGOL_CHAR_MAP.put( "\uE354" , "\u1836" );
    };

	public static String convertToMongol(
			String lineOfText,
			SainbiligWordMap sainbiligWordMap ) {
		
		sainbiligWordMap.load(false);
		
		if( lineOfText == null ) {
			return lineOfText;
		}

		MongolMap mongolMap = new MongolMap();
		MongolMap mongolCorrectionMap = new MongolMap();
		Map<String,String> sainbiligWordMapNew = new HashMap<String,String>();
		
		return convertToMongol(
				lineOfText,
				sainbiligWordMap,
				mongolMap,
				mongolCorrectionMap,
				sainbiligWordMapNew );
	};

	public static String convertToMongol(
			String lineOfText,
			SainbiligWordMap sainbiligWordMap,
			MongolMap mongolMap,
			MongolMap mongolCorrectionMap,
			Map<String,String> sainbiligWordMapNew ) {
		
		sainbiligWordMap.load(false);
		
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
			if ( isSianBiligMonglianCharacter( String.valueOf( ch ) ) ) {
				sb.append( ch );
				if( isSianBiligMonglianLastCharacter(ch) &&
						next != 0xE248 &&
						next != 0xE253 &&
						next != 0xE26E &&
						next != 0xE294 ) {
					sbLine.append( convertOneWord( sb.toString(), sainbiligWordMap.map, mongolMap, mongolCorrectionMap,	sainbiligWordMapNew ) + " " );
					sb = new StringBuilder("");
				}
			} else {
				if ( sb.length() > 0 ) {
					sbLine.append( convertOneWord( sb.toString(),sainbiligWordMap.map, mongolMap, mongolCorrectionMap,	sainbiligWordMapNew ) );
					sb = new StringBuilder("");
				}
				if( MONGOL_CHAR_MAP.containsKey(String.valueOf(ch)) ) {
					sbLine.append( MONGOL_CHAR_MAP.get(String.valueOf(ch)) );
				} else {
					sbLine.append( String.valueOf(ch) );
				}
			}
		}
		if ( sb.length() > 0 ) {
			sbLine.append( convertOneWord( sb.toString(), sainbiligWordMap.map, mongolMap, mongolCorrectionMap,	sainbiligWordMapNew ) );
			sb = new StringBuilder("");
		}
		
		return sbLine.toString();
	}

	private static String convertOneWord(
			String word,
			Map<String,String> mapCorrection,
			MongolMap mongolMap,
			MongolMap mongolCorrectionMap,
			Map<String,String> menksoftWordMapNew ) {

		if( word == null || word.trim().length() <= 0 ) {
			return word;
		}

		String tmp = word.trim();

		if( mapCorrection.containsKey(tmp) ) {
			return mapCorrection.get(tmp);
		}
		
		boolean isFemale = false;
		int len = tmp.length()-1;
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < tmp.length(); i++) {
			String ch = tmp.substring( i, i+1 );
			String chU = " ";
			String prevprev = " ";
			String prev = " ";
			String next = " ";
			if( i > 1 ) {
				prevprev = tmp.substring( i-2, i-1 );
			}
			if( i> 0 ) {
				prev = tmp.substring( i-1, i );
			}
			if ( i < len ) {
				next = tmp.substring( i+1, i+2 );
			}

			if ( " ".equals( ch ) ) {
				if ( next.equals("\uE248") ||
						next.equals("\uE253") ||
						next.equals("\uE26E") ||
						next.equals("\uE294") ) {
					chU = "";
				} else {
					chU = " ";
				}
			} else if ( "\uE246".equals( ch ) ) {
				if( next.equals("\uE247") ) {
					chU = "\u1820";
					i++;
				} else if( next.equals("\uE24E") ) {
					chU = "\u1824";
					i++;
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE247".equals( ch ) ) {
				if( prev.equals("\uE247") && ( next.equals("\uE24E") || next.equals("\uE24F") || next.equals("E250") ) ) {
					sb.deleteCharAt(sb.length()-1);
					chU = "\u182C\u1824";
					i++;
				} else if( (prev.equals( "\uE247" ) ||
						prev.equals( "\uE24B" ) ||
						prev.equals( "\uE24C" ) ||
						prev.equals( "\uE24E" ) ||
						prev.equals( "\uE257" ) ||
						prev.equals( "\uE25B" ) ||
						prev.equals( "\uE25C" ) ||
						prev.equals( "\uE25E" ) ||
						prev.equals( "\uE260" ) ||
						prev.equals( "\uE261" ) ||
						prev.equals( "\uE266" ) ||
						prev.equals( "\uE26A" ) ||
						prev.equals( "\uE26B" ) ) && ( next.equals("\uE265" ) || next.equals("\uE26F" ) ) ) {
					chU = "\u1829";
					i++;
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE248".equals( ch ) ) {
				if( prev.equals("\uE249") ||
						prev.equals("\uE24D") ||
						prev.equals("\uE270") ||
						prev.equals("\uE273") ||
						prev.equals("\uE276") ||
						prev.equals("\uE279") ||
						prev.equals("\uE284") ) {
					chU = "\u180E\u1820";
				} else {
					if( prev.equals("\uE257") ||
							prev.equals("\uE25E") ||
							prev.equals("\uE266") ||
							prev.equals("\uE28A") ||
							prev.equals("\uE290") ) {
						chU = "";
					} else {
						chU = MONGOL_CHAR_MAP.get(ch);
					}
				}
			} else if ( "\uE249".equals( ch ) ) {
				if( prev.equals("\uE247") ||
						prev.equals("\uE24C") ||
						prev.equals("\uE257") ||
						prev.equals("\uE25A") ||
						prev.equals("\uE25B") ||
						prev.equals("\uE25C") ||
						prev.equals("\uE25C") ||
						prev.equals("\uE25E") ||
						prev.equals("\uE25F") ||
						prev.equals("\uE260") ||
						prev.equals("\uE261") ||
						prev.equals("\uE266") ||
						prev.equals("\uE269") ||
						prev.equals("\uE26A") ||
						prev.equals("\uE26B") ||
						prev.equals("\uE28A") ||
						prev.equals("\uE28B") ||
						prev.equals("\uE28C") ||
						prev.equals("\uE28D") ||
						prev.equals("\uE293") ||
						next.equals("\uE253") ||
						next.equals("\uE257") ||
						next.equals("\uE25A") ||
						next.equals("\uE25B") ||
						next.equals("\uE25C") ||
						next.equals("\uE25F") ||
						next.equals("\uE260") ||
						next.equals("\uE261") ||
						next.equals("\uE266") ||
						next.equals("\uE269") ||
						next.equals("\uE26A") ||
						next.equals("\uE26B") ||
						next.equals("\uE28A") ||
						next.equals("\uE28B") ||
						next.equals("\uE28C") ||
						next.equals("\uE28D") ||
						next.equals("\uE293") ) {
					chU = "\u1828";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE24A".equals( ch ) ) {
				if( next.equals("\uE247") ) {
					chU = "\u1820";
					i++;
				} else 	if( next.equals("\uE24E") ) {
						chU = "\u1824";
						i++;
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE24B".equals( ch ) ) {
				if( !isSianBiligMonglianCharacter(prev) || next.equals("\uE24B") ) {
					chU = "\u1838";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE24C".equals( ch ) ) {
				if( !isSianBiligMonglianCharacter(prev) ) {
					chU = "\u1835";
				} else if( ( prevprev.equals("\uE247") || prevprev.equals("\uE24C") || prevprev.equals("\uE24E") ) && prev.equals("\uE247") && next.equals("\uE248") ) {
					sb.deleteCharAt(sb.length()-1);
					chU = "\u1829";
					i++;
				} else if( next.equals("\uE248") ) {
					chU = "\u182D";
					i++;
					isFemale = true;
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
					if( next.equals("\uE24C") ) {
						i++;
					}
				}
			} else if ( "\uE24D".equals( ch ) ) {
				if( next.equals("\uE248") || next.equals("\uE294") ) {
					chU = "\u1836";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE24E".equals( ch ) ) {
				if( (prev.equals( "\uE247" ) ||
						prev.equals( "\uE24C" ) ||
						prev.equals( "\uE24E" ) ||
						prev.equals( "\uE257" ) ||
						prev.equals( "\uE25B" ) ||
						prev.equals( "\uE25C" ) ||
						prev.equals( "\uE25E" ) ||
						prev.equals( "\uE260" ) ||
						prev.equals( "\uE261" ) ||
						prev.equals( "\uE266" ) ||
						prev.equals( "\uE26A" ) ||
						prev.equals( "\uE26B" ) ) && (
								next.equals("\uE247") ||
								next.equals("\uE249") ) ) {
					chU = "\u1833";
					i++;
				} else if( next.equals("\uE248") ) {
					chU = "\u1824\u182D";
					i++;
				} else if( next.equals("\uE249") ) {
					chU = "\u1824\u1828";
					i++;
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE250".equals( ch ) ) {
				if( prev.equals("\uE264") ||
						prev.equals("\uE26D") ||
						prev.equals("\uE27E") ||
						prev.equals("\uE27F") ||
						prev.equals("\uE280") ) {
					chU = "\u1824";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE256".equals( ch ) ) {
				if( prev.equals("\uE264") ||
						prev.equals("\uE26D") ||
						prev.equals("\uE27E") ||
						prev.equals("\uE27F") ||
						prev.equals("\uE280") ) {
					chU = "\u1824";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE264".equals( ch ) ) {
				if( next.equals("\uE247") ||
						next.equals("\uE24E") ||
						next.equals("\uE24F") ||
						next.equals("\uE256") ) {
					chU = "\u182C";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE270".equals( ch ) ) {
				if( next.equals("\uE248") || next.equals("\uE294") ) {
					chU = "\u182C";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE277".equals( ch ) || "\uE278".equals( ch ) ) {
				if( next.equals("\uE24C") || next.equals("\uE24D") ) {
					chU = "\u1831";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE27A".equals( ch ) || "\uE27B".equals( ch ) ) {
				if( next.equals("\uE24C") || next.equals("\uE24D") ) {
					chU = "\u1831\u180C";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else if ( "\uE27E".equals( ch ) ) {
				if( prev.equals("\uE281") ) {
					chU = "\u1824\u1828";
				} else {
					chU = MONGOL_CHAR_MAP.get(ch);
				}
			} else {
				if( MONGOL_CHAR_MAP.containsKey(ch) ) {
					chU = MONGOL_CHAR_MAP.get(ch);
				} else {
					chU = ch;
				}
			}
			sb.append( chU );
		}

		String wordTemp = sb.toString();
		if( wordTemp.endsWith("\u182C") ) {
			sb.setLength(sb.length() - 1);
			sb.append("\u182D");
		} if( wordTemp.endsWith("\u1836") ) {
			sb.setLength(sb.length() - 1);
			sb.append("\u1822");
		}

		String wordMongol = sb.toString();
		if( tmp.indexOf( "\uE264" ) >= 0 ||
				tmp.indexOf( "\uE26C" ) >= 0 ||
				tmp.indexOf( "\uE26D" ) >= 0 ||
				tmp.indexOf( "\uE270" ) >= 0 ) {
			wordMongol = wordMongol.replaceAll("\u1821", "\u1820");
			wordMongol = wordMongol.replaceAll("\u1826", "\u1824");
		} else if ( isFemale || wordMongol.startsWith("\u1821") ||
				tmp.indexOf( "\uE265" ) >= 0 ||
				tmp.indexOf( "\uE266" ) >= 0 ||
				tmp.indexOf( "\uE267" ) >= 0 ||
				tmp.indexOf( "\uE268" ) >= 0 ||
				tmp.indexOf( "\uE26B" ) >= 0  ||
				tmp.indexOf( "\uE26F" ) >= 0 ) {
			wordMongol = wordMongol.replaceAll("\u1820", "\u1821");
			wordMongol = wordMongol.replaceAll("\u1824", "\u1826");
		}

		if( mongolMap.containsKey( wordMongol ) ) {
			if( tmp.length() > 4 ) {
				// menksoftWordMapNew.put(tmp, wordMongol + ",99");
			} else {
				menksoftWordMapNew.put(tmp, wordMongol + ",0");
			}
		} else if( mongolCorrectionMap.containsKey( wordMongol ) ) {
			wordMongol = mongolCorrectionMap.get( wordMongol );
			if( tmp.length() > 4 ) {
				// menksoftWordMapNew.put(tmp, wordMongol + ",90");
			} else {
				menksoftWordMapNew.put(tmp, wordMongol + ",0");
			}
		} else {
			menksoftWordMapNew.put(tmp, wordMongol + ",0");
		}

		mapCorrection.put(word, wordMongol);
		
		return wordMongol;

	}

	private static boolean isSianBiligMonglianCharacter( String character ) {
		boolean result = false;

		if ( MONGOL_CHAR_MAP.containsKey(character) ) {
			result = true;
		}

		return result;
	}

	private static boolean isSianBiligMonglianLastCharacter( char ch ) {
		boolean result = false;

		if( ch == 0xE245 ||
			ch == 0xE248 ||
			ch == 0xE249 ||
			ch == 0xE24D ||
			ch == 0xE24F ||
			ch == 0xE250 ||
			ch == 0xE253 ||
			ch == 0xE255 ||
			ch == 0xE262 ||
			ch == 0xE265 ||
			ch == 0xE26E ||
			ch == 0xE270 ||
			ch == 0xE273 ||
			ch == 0xE276 ||
			ch == 0xE279 ||
			ch == 0xE27C ||
			ch == 0xE284 ||
			ch == 0xE289 ||
			ch == 0xE28F ||
			ch == 0xE294 ) {
			result = true;
		}

		return result;
	}

}
