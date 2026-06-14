package org.mongol.lang.siqinbilige.utils;

import java.text.CharacterIterator;
import java.text.StringCharacterIterator;
import java.util.HashMap;
import java.util.Map;

public class ConverterFangZheng {

	private static final char[] hexArray = "0123456789ABCDEF".toCharArray();

	public static String convertToMongol( byte[] fileContents, boolean includeCommand ) {
		Map<String,String> map = getGB2312ToUnicodeMap();
		StringBuilder sb = new StringBuilder();
		String hex = "";
		for (int i = 0; i < fileContents.length; i++) {
			int chFirst = -1;
			int chLast = -1;
			hex = "";
			int ch = (int)0xFF&fileContents[i];
			int chnext = -1;
			if ( i < (fileContents.length-1) ) {
				chnext = (int)0xFF&fileContents[i+1];
			}
			if( ch == 0x0D && chnext == 0x0A ) {
				i++;
			} else if( ch == 0x0E ) {
				i += 6;
			} else if( ch == 0xAA && chnext == 0xA4 ) {
				i++;
				sb.append( "\r\n" );
			} else if( ch == 0xAA && chnext == 0xA5 ) {
				i++;
				sb.append( "\r\n" );
			} else if( ch == 0x18 ) {
				hex = bytesToHex(new byte[]{fileContents[i],new Integer((fileContents[i+1]-0x20)).byteValue()});
				if ( "18AD".equals(hex) || "180F".equals(hex) ) {
					hex = "202F";
				} else if ( "181F".equals(hex) ) {
					hex = "180A";
				} else if ( "187A".equals(hex) ) {
					hex = "FE31";
				} else if ( "187B".equals(hex) ) {
					hex = "00B7";
				} else if ( "187C".equals(hex) ) {
					hex = "FE16";
				} else if ( "187D".equals(hex) ) {
					hex = "FE15";
				} else if ( "187E".equals(hex) ) {
					hex = "FE14";
				} else if ( "18AE".equals(hex) ) {
					hex = "2048";
				} else if ( "18AF".equals(hex) ) {
					hex = "2049";
				}
				i++;
				i++;
			} else if( ch == 0xA1 && chnext == 0xBC ) {
				if( !includeCommand ) {
					i++;i++;
					chFirst = (int)0xFF&fileContents[i];
					chLast = (int)0xFF&fileContents[i+1];
					while( true ) {
						if( chFirst == 0xA1 && chLast == 0xBD ) {
							break;
						}
						i++;
						chFirst = (int)0xFF&fileContents[i];
						chLast = (int)0xFF&fileContents[i+1];
					}
					i++;
				} else {
					hex = bytesToHex(new byte[]{fileContents[i],fileContents[i+1]});
					if( map.containsKey(hex) ) {
						hex = map.get(hex);
					} else {
						hex = "";
					}
					i++;
				}
			} else if( ch == 0xA1 && chnext == 0xFE ) {
				i++;
				sb.append( " " );
			} else if( ch == 0xAA && chnext == 0xA1 ) {
				i++;i++;
				chFirst = (int)0xFF&fileContents[i];
				chLast = (int)0xFF&fileContents[i+1];
				boolean existJ = false;
				boolean existc = false;
				while( true ) {
					if( chFirst == 'J' ) {
						existJ = true;
					}
					if( chFirst == 'c' ) {
						existc = true;
					}
					if( chFirst == 0xAA && chLast == 0xA3 ) {
						break;
					}
					i++;
					chFirst = (int)0xFF&fileContents[i];
					chLast = (int)0xFF&fileContents[i+1];
				}
				if( existJ ) {
					hex = "01F0";
				} else if( existc ) {
					hex = "010D";
				}
				i++;
			/*
			} else if( ch == 0xAA && chnext == 0xAC ) {
				i++;i++;
				chFirst = (int)0xFF&fileContents[i];
				chLast = (int)0xFF&fileContents[i+1];
				boolean existj = false;
				while( true ) {
					if( ch == 0x2A ) {
						break;
					}
					if( chFirst == 'j' ) {
						existj = true;
					}
					if( chFirst == 0xAD && chLast == 0xBB ) {
						break;
					}
					if( ch == 0x0D && chnext == 0x0A ) {
						i++;
						i++;
						break;
					}
					if( i<(fileContents.length-1) ) {
						i++;
						chFirst = (int)0xFF&fileContents[i];
						if( i<(fileContents.length-2) ) {
							chLast = (int)0xFF&fileContents[i+1];
						} else {
							break;
						}
					} else {
						break;
					}
				}
				if( existj ) {
					hex = "026A";
				}
				i++;
			*/
			} else if( ch >= 0xA1 && ch <= 0xFE && chnext != -1 ) {
				hex = bytesToHex(new byte[]{fileContents[i],fileContents[i+1]});
				if( map.containsKey(hex) ) {
					hex = map.get(hex);
				} else {
					System.out.println(hex);
					hex = "231A";
				}
				i++;
			} else if( ch == 0x20 && chnext != 0x18 ) {
				hex = "0020";
			} else if( ch == 0x5B ) {
				i++;
				chFirst = (int)0xFF&fileContents[i];
				while( chFirst != 0x5D ) {
					i++;
					chFirst = (int)0xFF&fileContents[i];
					chLast = (int)0xFF&fileContents[i+1];
				}
				i++;
			} else if( ch >= 0x22 && ch <= 0x7E ) {
				hex = "00" + bytesToHex(new byte[]{fileContents[i]});
			}

			if( hex.length() == 0 ) {
				continue;
			}
			sb.append( (char) Integer.parseInt(hex, 16) );
		}

		return sb.toString();
	}

	static public String convertFangZhengLocalToMongolian( String fangZhengText ) {
		StringBuilder sb = new StringBuilder();
		fangZhengText = fangZhengText.replaceAll("@", "");
		fangZhengText = fangZhengText.replaceAll("\uE40B", "");
		int len = fangZhengText.length();
		for (int i = 0; i < len; i++) {

			String ch = fangZhengText.substring( i, i+1 );

			String next = " ";
			if ( i < (len-1) ) {
				next = fangZhengText.substring( i+1, i+2 );
			}

			String prev = " ";
			if ( i > 0 ) {
				prev = fangZhengText.substring( i-1, i );
			}

			if ( "\u187A".equals( ch ) ) {
				ch = "\uFE31";
			} else if ( "\u187B".equals( ch ) ) {
				ch = "\u00B7";
			} else if ( "\u187C".equals( ch ) ) {
				ch = "\uFE16";
			} else if ( "\u187D".equals( ch ) ) {
				ch = "\uFE15";
			} else if ( "\u187E".equals( ch ) ) {
				ch = "\uFE14";
			} else if ( "\u1889".equals( ch ) ) {
				ch = "\u182D";
			} else if ( "\u51F9".equals( ch ) ) {
				ch = "\u00B7";
			} else if ( "\u5821".equals( ch ) ) {
				ch = "";
			} else if ( "\u5E2E".equals( ch ) ) {
				ch = "\u2048";
			} else if ( "\u6556".equals( ch ) ) {
				ch = "\uFE16";
			} else if ( "\u6886".equals( ch ) ) {
				ch = "\u2049";
			} else if ( "\u71AC".equals( ch ) ) {
				ch = "\uFE15";
			} else if ( "\u7646".equals( ch ) ) {
				ch = "\u1801";
			} else if ( "\u7647".equals( ch ) ) {
				ch = "\u1802";
			} else if ( "\u7648".equals( ch ) ) {
				ch = "\u1803";
			} else if ( "\u7649".equals( ch ) ) {
				ch = "\u1804";
			} else if ( "\u7651".equals( ch ) ) {
				ch = "\u00B7";
			} else if ( "\u766D".equals( ch ) ) {
				ch = "\u1820";
			} else if ( "\u766E".equals( ch ) ) {
				ch = "\u1821";
			} else if ( "\u7670".equals( ch ) ) {
				ch = "\u1822";
			} else if ( "\u7671".equals( ch ) ) {
				ch = "\u1823";
			} else if ( "\u7672".equals( ch ) ) {
				ch = "\u1824";
			} else if ( "\u7673".equals( ch ) ) {
				ch = "\u1825";
			} else if ( "\u7674".equals( ch ) ) {
				ch = "\u1826";
			} else if ( "\u7675".equals( ch ) ) {
				ch = "\u1827";
			} else if ( "\u7676".equals( ch ) ) {
				ch = "\u1828";
			} else if ( "\u7677".equals( ch ) ) {
				ch = "\u1829";
			} else if ( "\u7679".equals( ch ) ) {
				ch = "\u182A";
			} else if ( "\u767A".equals( ch ) ) {
				ch = "\u182B";
			} else if ( "\u767C".equals( ch ) ) {
				ch = "\u182C";
			} else if ( "\u767F".equals( ch ) ) {
				ch = "\u182D";
			} else if ( "\u7680".equals( ch ) ) {
				ch = "\u182E";
			} else if ( "\u7681".equals( ch ) ) {
				ch = "\u182F";
			} else if ( "\u7683".equals( ch ) ) {
				ch = "\u1830";
			} else if ( "\u7685".equals( ch ) ) {
				ch = "\u1831";
			} else if ( "\u7689".equals( ch ) ) {
				if( prev.equals(" ") ) {
					ch = "\u1832";
				} else {
					ch = "\u1832\u180B";
				}
			} else if ( "\u768A".equals( ch ) ) {
				ch = "\u1833";
			} else if ( "\u768C".equals( ch ) ) {
				ch = "\u1834";
			} else if ( "\u768D".equals( ch ) ) {
				if ( prev.equals(" ") ) {
					if( next.equals("\u768D") ) {
						ch = "\u1835\u1822";
						i++;
					} else {
						ch = "\u1835";
					}
				} else {
					if( !prev.equals("\u768D") ) {
						ch = "\u1822";
					} else {
						ch="";
					}
				}
			} else if ( "\u768F".equals( ch ) ) {
				ch = "\u1836";
			} else if ( "\u7690".equals( ch ) ) {
				ch = "\u1837";
			} else if ( "\u7692".equals( ch ) ) {
				ch = "\u1838";
			} else if ( "\u7694".equals( ch ) ) {
				ch = "\u1839";
			} else if ( "\u7695".equals( ch ) ) {
				ch = "\u183A";
			} else if ( "\u7697".equals( ch ) ) {
				ch = "\u183B";
			} else if ( "\u7698".equals( ch ) ) {
				ch = "\u183C";
			} else if ( "\u769A".equals( ch ) ) {
				ch = "\u183D";
			} else if ( "\u769B".equals( ch ) ) {
				ch = "\u183E";
			} else if ( "\u769C".equals( ch ) ) {
				ch = "\u183F";
			} else if ( "\u769D".equals( ch ) ) {
				ch = "\u1840";
			} else if ( "\u769E".equals( ch ) ) {
				ch = "\u1841";
			} else if ( "\u769F".equals( ch ) ) {
				ch = "\u1842";
			} else if ( "\u76A7".equals( ch ) ) {
				ch = "\u1826";
			} else if ( "\u76C1".equals( ch ) ) {
				ch = "\u1822";
			} else if ( "\u76CC".equals( ch ) ) {
				ch = "\u1820";
			} else if ( "\u76CE".equals( ch ) ) {
				ch = "\uFE31";
			} else if ( "\u76D3".equals( ch ) ) {
				if( prev.equals("\u76D3") && ( next.equals("\u76FA") || next.equals("\u76FB") ) ) {
					ch = "\u1829";
					i++;
				} else if( prev.equals("\u76D3") || prev.equals("\u76E0") || (prev.equals("\u768D") && !prev.equals(" " ) ) ) {
					ch = "\u1828";
				} else {
					ch = "\u1820";
				}
			} else if ( "\u76D5".equals( ch ) ) {
				ch = "\u182C";
			} else if ( "\u76D9".equals( ch ) ) {
				ch = "\u1821";
			} else if ( "\u76DA".equals( ch ) ) {
				if( prev.equals("\u76D3") || prev.equals("\u76E0") ) {
					ch = "\u1828";
				} else {
					ch = "\u1820";
				}
			} else if ( "\u76DC".equals( ch ) ) {
				if( !prev.equals("\u775D") &&
						!prev.equals("\u776F") &&
						!prev.equals("\u777A") &&
						!prev.equals("\u778A") &&
						!prev.equals("\u7799") &&
						!prev.equals("\u77A8")  ) {
					if( prev.equals("\u76F3") ||
							prev.equals("\u76F7") ||
							prev.equals("\u76FF") ||
							prev.equals("\u7702") ||
							prev.equals("\u76DE") ||
							prev.equals("\u76EA") ||
							prev.equals("\u7718") ||
							prev.equals("\u76E2") ||
							prev.equals("\u76F7") ) {
						ch = "\u180E\u1820";
					} else {
						ch = "\u1820";
					}
				} else {
					ch="";
				}
			} else if ( "\u76DD".equals( ch ) ) {
				ch = "\u1822";
			} else if ( "\u76DE".equals( ch ) ) {
				ch = "\u1822";
			} else if ( "\u76E0".equals( ch ) ) {
				ch = "\u1824";
			} else if ( "\u76E1".equals( ch ) ) {
				ch = "\u1824\u180B";
			} else if ( "\u76E2".equals( ch ) ) {
				ch = "\u1824";
			} else if ( "\u76E3".equals( ch ) ) {
				ch = "\u1824\u180B";
			} else if ( "\u76E4".equals( ch ) ) {
				ch = "\u1826\u180B";
			} else if ( "\u76E6".equals( ch ) ) {
				ch = "\u1826\u180B";
			} else if ( "\u76E7".equals( ch ) ) {
				ch = "\u1827";
			} else if ( "\u76E8".equals( ch ) ) {
				ch = "\u1827";
			} else if ( "\u76E9".equals( ch ) ) {
				ch = "\u1828";
			} else if ( "\u76EA".equals( ch ) ) {
				ch = "\u1828\u180E";
			} else if ( "\u76EC".equals( ch ) ) {
				ch = "\u1829";
			} else if ( "\u76ED".equals( ch ) ) {
				ch = "\u182A";
			} else if ( "\u76F0".equals( ch ) ) {
				ch = "\u182B";
			} else if ( "\u76F3".equals( ch ) ) {
				if( next.equals("76DC") ) {
					ch = "\u182C";
				} else {
					ch = "\u182D";
				}
			} else if ( "\u76F5".equals( ch ) ) {
				ch = "\u182D\u180C";
			} else if ( "\u76F6".equals( ch ) ) {
				ch = "\u182D";
			} else if ( "\u76F7".equals( ch ) ) {
				ch = "\u182D";
			} else if ( "\u76FA".equals( ch ) ) {
				ch = "\u182D";
			} else if ( "\u76FB".equals( ch ) ) {
				ch = "\u182D";
			} else if ( "\u76FD".equals( ch ) ) {
				ch = "\u182E";
			} else if ( "\u76FF".equals( ch ) ) {
				ch = "\u182E";
			} else if ( "\u7700".equals( ch ) ) {
				ch = "\u182F";
			} else if ( "\u7702".equals( ch ) ) {
				ch = "\u182F";
			} else if ( "\u7703".equals( ch ) ) {
				ch = "\u1830";
			} else if ( "\u7705".equals( ch ) ) {
				ch = "\u1830";
			} else if ( "\u7706".equals( ch ) ) {
				ch = "\u1830";
			} else if ( "\u770C".equals( ch ) ) {
				ch = "\u1831";
			} else if ( "\u770E".equals( ch ) ) {
				ch = "\u1831";
			} else if ( "\u770F".equals( ch ) ) {
				if( prev.equals(" ") ) {
					ch = "\u1832";
				} else {
					ch = "\u1832\u180B";
				}
			} else if ( "\u7710".equals( ch ) ) {
				ch = "\u1832\u180C";
			} else if ( "\u7711".equals( ch ) ) {
				ch = "\u1833";
			} else if ( "\u7712".equals( ch ) ) {
				ch = "\u1833";
			} else if ( "\u7713".equals( ch ) ) {
				ch = "\u1833\u180B";
			} else if ( "\u7714".equals( ch ) ) {
				ch = "\u1834";
			} else if ( "\u7715".equals( ch ) ) {
				ch = "\u1834";
			} else if ( "\u7716".equals( ch ) ) {
				ch = "\u1835";
			} else if ( "\u7717".equals( ch ) ) {
				ch = "\u1835";
			} else if ( "\u7718".equals( ch ) ) {
				ch = "\u1837";
			} else if ( "\u771B".equals( ch ) ) {
				ch = "\u1839";
			} else if ( "\u771C".equals( ch ) ) {
				ch = "\u183A";
			} else if ( "\u771D".equals( ch ) ) {
				ch = "\u183B";
			} else if ( "\u771E".equals( ch ) ) {
				ch = "\u183C";
			} else if ( "\u7721".equals( ch ) ) {
				ch = "\u183C";
			} else if ( "\u7723".equals( ch ) ) {
				ch = "\u183D";
			} else if ( "\u7724".equals( ch ) ) {
				ch = "\u183D";
			} else if ( "\u7725".equals( ch ) ) {
				ch = "\u183E";
			} else if ( "\u7727".equals( ch ) ) {
				ch = "\u183F";
			} else if ( "\u772A".equals( ch ) ) {
				ch = "\u1840";
			} else if ( "\u775D".equals( ch ) ) {
				ch = "\u182A\u1820";
			} else if ( "\u775E".equals( ch ) ) {
				ch = "\u182A\u1820";
			} else if ( "\u775F".equals( ch ) ) {
				ch = "\u182A\u1822";
			} else if ( "\u7760".equals( ch ) ) {
				ch = "\u182A\u1822";
			} else if ( "\u7764".equals( ch ) ) {
				ch = "\u182A\u1824";
			} else if ( "\u7767".equals( ch ) ) {
				ch = "\u182A\u1824";
			} else if ( "\u7769".equals( ch ) ) {
				ch = "\u182A\u1826";
			} else if ( "\u776A".equals( ch ) ) {
				ch = "\u182A\u1826\u180B";
			} else if ( "\u776D".equals( ch ) ) {
				ch = "\u182A\u1827";
			} else if ( "\u776E".equals( ch ) ) {
				ch = "\u182A\u1827";
			} else if ( "\u776F".equals( ch ) ) {
				ch = "\u182B\u1820";
			} else if ( "\u7770".equals( ch ) ) {
				ch = "\u182B\u1820";
			} else if ( "\u7771".equals( ch ) ) {
				ch = "\u182B\u1822";
			} else if ( "\u7772".equals( ch ) ) {
				ch = "\u182B\u1822";
			} else if ( "\u7773".equals( ch ) ) {
				ch = "\u182B\u1824";
			} else if ( "\u7774".equals( ch ) ) {
				ch = "\u182B\u1824";
			} else if ( "\u7775".equals( ch ) ) {
				ch = "\u182B\u1826";
			} else if ( "\u7776".equals( ch ) ) {
				ch = "\u182B\u1826";
			} else if ( "\u7777".equals( ch ) ) {
				ch = "\u182B\u1827";
			} else if ( "\u7778".equals( ch ) ) {
				ch = "\u182B\u1827";
			} else if ( "\u777A".equals( ch ) ) {
				ch = "\u182D\u1821";
			} else if ( "\u777B".equals( ch ) ) {
				ch = "\u182D\u1821";
			} else if ( "\u777C".equals( ch ) ) {
				ch = "\u182D\u1822";
			} else if ( "\u7781".equals( ch ) ) {
				ch = "\u182D\u1822";
			} else if ( "\u7782".equals( ch ) ) {
				ch = "\u182D\u1826";
			} else if ( "\u7783".equals( ch ) ) {
				if( prev.equals(" ") && next.equals("\u768D") ) {
					i++;
				}
				ch = "\u182D\u1826";
			} else if ( "\u7785".equals( ch ) ) {
				ch = "\u182D\u1821";
			} else if ( "\u7786".equals( ch ) ) {
				ch = "\u182D\u1826";
			} else if ( "\u7787".equals( ch ) ) {
				ch = "\u182D\u1826";
			} else if ( "\u7788".equals( ch ) ) {
				ch = "\u182D\u1827";
			} else if ( "\u7789".equals( ch ) ) {
				ch = "\u182D\u1827";
			} else if ( "\u778A".equals( ch ) ) {
				ch = "\u182D\u180C\u1821";
			} else if ( "\u778B".equals( ch ) ) {
				ch = "\u182D\u180C\u1821";
			} else if ( "\u778F".equals( ch ) ) {
				ch = "\u182D\u180C\u1822";
			} else if ( "\u7790".equals( ch ) ) {
				ch = "\u182D\u180C\u1822";
			} else if ( "\u7793".equals( ch ) ) {
				ch = "\u182D\u180C\u1826";
			} else if ( "\u7794".equals( ch ) ) {
				ch = "\u182D\u180C\u1826";
			} else if ( "\u7795".equals( ch ) ) {
				ch = "\u182D\u180C\u1826";
			} else if ( "\u7796".equals( ch ) ) {
				ch = "\u182D\u180C\u1821";
			} else if ( "\u7797".equals( ch ) ) {
				ch = "\u182D\u180C\u1827";
			} else if ( "\u7798".equals( ch ) ) {
				ch = "\u182D\u180C\u1827";
			} else if ( "\u7799".equals( ch ) ) {
				ch = "\u1839\u1820";
			} else if ( "\u779A".equals( ch ) ) {
				ch = "\u1839\u1820";
			} else if ( "\u779B".equals( ch ) ) {
				ch = "\u1839\u1822";
			} else if ( "\u779C".equals( ch ) ) {
				ch = "\u1839\u1822";
			} else if ( "\u779D".equals( ch ) ) {
				ch = "\u1839\u1824";
			} else if ( "\u779E".equals( ch ) ) {
				ch = "\u1839\u1824";
			} else if ( "\u77A1".equals( ch ) ) {
				ch = "\u1839\u1826";
			} else if ( "\u77A3".equals( ch ) ) {
				ch = "\u1839\u1826";
			} else if ( "\u77A4".equals( ch ) ) {
				ch = "\u1839\u1827";
			} else if ( "\u77A6".equals( ch ) ) {
				ch = "\u1839\u1827";
			} else if ( "\u77A8".equals( ch ) ) {
				ch = "\u183A\u1820";
			} else if ( "\u77AB".equals( ch ) ) {
				ch = "\u183A\u1820";
			} else if ( "\u77AD".equals( ch ) ) {
				ch = "\u183A\u1822";
			} else if ( "\u77AE".equals( ch ) ) {
				ch = "\u183A\u1822";
			} else if ( "\u77AF".equals( ch ) ) {
				ch = "\u183A\u1823";
			} else if ( "\u77B1".equals( ch ) ) {
				ch = "\u183A\u1823";
			} else if ( "\u77B2".equals( ch ) ) {
				ch = "\u183A\u1826";
			} else if ( "\u77B4".equals( ch ) ) {
				ch = "\u183A\u1826";
			} else if ( "\u77B6".equals( ch ) ) {
				ch = "\u183A\u1827";
			} else if ( "\u77B7".equals( ch ) ) {
				ch = "\u183A\u1827";
			} else if ( "\u77B8".equals( ch ) ) {
				ch = "\u183B\u1820";
			} else if ( "\u77B9".equals( ch ) ) {
				ch = "\u183B\u1820";
			} else if ( "\u77BA".equals( ch ) ) {
				ch = "\u183B\u1822";
			} else if ( "\u77BC".equals( ch ) ) {
				ch = "\u183B\u1822";
			} else if ( "\u77BE".equals( ch ) ) {
				ch = "\u183B\u1824";
			} else if ( "\u77C0".equals( ch ) ) {
				ch = "\u183B\u1824";
			} else if ( "\u77C1".equals( ch ) ) {
				ch = "\u183B\u1826";
			} else if ( "\u77C2".equals( ch ) ) {
				ch = "\u183B\u1826";
			} else if ( "\u77C3".equals( ch ) ) {
				ch = "\u183B\u1827";
			} else if ( "\u77C4".equals( ch ) ) {
				ch = "\u183B\u1827";
			} else if ( "\u77D7".equals( ch ) ) {
				ch = "\u182D\u1826\u180B";
			} else if ( "\u7807".equals( ch ) ) {
				ch = "\u1829\u1828";
			} else if ( "\u7808".equals( ch ) ) {
				ch = "\u1829\u182C";
			} else if ( "\u780A".equals( ch ) ) {
				ch = "\u1829\u182C";
			} else if ( "\u780B".equals( ch ) ) {
				ch = "\u1829\u182D";
			} else if ( "\u780E".equals( ch ) ) {
				ch = "\u1829\u182D";
			} else if ( "\u780F".equals( ch ) ) {
				ch = "\u1829\u182F";
			} else if ( "\u7810".equals( ch ) ) {
				ch = "\u182A\u182F";
			} else if ( "\u7813".equals( ch ) ) {
				ch = "\u182D\u182F";
			} else if ( "\u7815".equals( ch ) ) {
				ch = "\u182F\u182F";
			} else if ( "\u7819".equals( ch ) ) {
				ch = "\u182E\u182E";
			} else if ( "\u781B".equals( ch ) ) {
				ch = "\u182E\u182F";
			} else if ( "\u782B".equals( ch ) ) {
				ch = "\u1835\u1824";
			} else if ( "\u782F".equals( ch ) ) {
				ch = "\u1828\u1820";
			} else if ( "\u7831".equals( ch ) ) {
				ch = "\u1828\u1824";
			} else if ( "\u7832".equals( ch ) ) {
				ch = "\u1828\u1822";
			} else if ( "\u7833".equals( ch ) ) {
				ch = "\u182D\u1820";
			} else if ( "\u7835".equals( ch ) ) {
				ch = "\u182D\u1824";
			} else if ( "\u7836".equals( ch ) ) {
				ch = "\u182C\u1820";
			} else if ( "\u783D".equals( ch ) ) {
				ch = "\u182C\u1824";
			} else if ( "\u7840".equals( ch ) ) {
				ch = "\u182C\u1826";
			} else if ( "\u7841".equals( ch ) ) {
				ch = "\u1836";
			} else if ( "\u7842".equals( ch ) ) {
				ch = "\u1836\u1820";
			} else if ( "\u7843".equals( ch ) ) {
				ch = "\u1836\u1824";
			} else if ( "\u7844".equals( ch ) ) {
				ch = "\u1833";
			} else if ( "\u7846".equals( ch ) ) {
				ch = "\u1837";
			} else if ( "\u7848".equals( ch ) ) {
				ch = "\u1838";
			} else if ( "\u7849".equals( ch ) ) {
				ch = "\u1832\u1820";
			} else if ( "\u784A".equals( ch ) ) {
				ch = "\u1832\u1824";
			} else if ( "\u784B".equals( ch ) ) {
				ch = "\u1832";
			} else if ( "\u784D".equals( ch ) ) {
				ch = "\u1830\u1820";
			} else if ( "\u784F".equals( ch ) ) {
				ch = "\u1830\u1824";
			} else if ( "\u7851".equals( ch ) ) {
				ch = "\u1822";
			} else if ( "\u7853".equals( ch ) ) {
				ch = "\u1822\u1828";
			} else if ( "\u7854".equals( ch ) ) {
				ch = "\u1822";
			} else if ( "\u1859".equals( ch ) ) {
				ch = "\u1822\u182F";
			} else if ( "\u785A".equals( ch ) ) {
				ch = "\u1824\u182F";
			} else if ( "\u785B".equals( ch ) ) {
				ch = "\u1820\u182F";
			} else if ( "\u785E".equals( ch ) ) {
				ch = "\u1828\u1820";
			} else if ( "\u785F".equals( ch ) ) {
				ch = "\u182D\u1820";
			} else if ( "\u7860".equals( ch ) ) {
				ch = "\u182D\u1824";
			} else if ( "\u7862".equals( ch ) ) {
				ch = "\u182C\u1820";
			} else if ( "\u7863".equals( ch ) ) {
				ch = "\u182C\u1824";
			} else if ( "\u7864".equals( ch ) ) {
				ch = "\u182F\u1820";
			} else if ( "\u7865".equals( ch ) ) {
				ch = "\u182F\u1824";
			} else if ( "\u7866".equals( ch ) ) {
				ch = "\u182E\u1820";
			} else if ( "\u7867".equals( ch ) ) {
				ch = "\u182E\u1824";
			} else if ( "\u7868".equals( ch ) ) {
				ch = "\u1833\u1820";
			} else if ( "\u7869".equals( ch ) ) {
				ch = "\u1833\u1824";
			} else if ( "\u786F".equals( ch ) ) {
				ch = "\u1830\u1820";
			} else if ( "\u7870".equals( ch ) ) {
				ch = "\u1830\u1824";
			} else if ( "\u7872".equals( ch ) ) {
				ch = "\u182D\u1830\u1821";
			} else if ( "\u7874".equals( ch ) ) {
				ch = "\u182D\u1826\u182F";
			} else if ( "\u7875".equals( ch ) ) {
				ch = "\u1836\u1820";
			} else if ( "\u7876".equals( ch ) ) {
				ch = "\u1836\u1824";
			} else if ( "\u7878".equals( ch ) ) {
				ch = "\u1835\u1820";
			} else if ( "\u7879".equals( ch ) ) {
				ch = "\u1835\u1822";
			} else if ( "\u787A".equals( ch ) ) {
				ch = "\u182F\u1820";
			} else if ( "\u797B".equals( ch ) ) {
				ch = "\u1828\u1822";
			} else if ( "\u787D".equals( ch ) ) {
				ch = "\u1835\u1822";
			} else if ( "\u787E".equals( ch ) ) {
				ch = "\u1830\u1822";
			} else if ( "\u7880".equals( ch ) ) {
				ch = "\u1833\u1824";
			} else if ( "\u7882".equals( ch ) ) {
				ch = "\u1834\u1820";
			} else if ( "\u7883".equals( ch ) ) {
				ch = "\u1834\u1824";
			} else if ( "\u7884".equals( ch ) ) {
				ch = "\u182E\u1820";
			} else if ( "\u7885".equals( ch ) ) {
				ch = "\u182E\u1824";
			} else if ( "\u7886".equals( ch ) ) {
				ch = "\u1832\u1820";
			} else if ( "\u7888".equals( ch ) ) {
				ch = "\u1832\u1824";
			} else if ( "\u788A".equals( ch ) ) {
				ch = "\u1832";
			} else if ( "\u788B".equals( ch ) ) {
				ch = "\u1830\u1820";
			} else if ( "\u788F".equals( ch ) ) {
				ch = "\u1830\u1824";
			} else if ( "\u7890".equals( ch ) ) {
				ch = "\u1835";
			} else if ( "\u7892".equals( ch ) ) {
				ch = "\u1835\u1820";
			} else if ( "\u7894".equals( ch ) ) {
				ch = "\u1835\u1822";
			} else if ( "\u7895".equals( ch ) ) {
				ch = "\u1822\u182F";
			} else if ( "\u7896".equals( ch ) ) {
				ch = "\u1824\u182F";
			} else if ( "\u7899".equals( ch ) ) {
				ch = "\u1820\u182F";
			} else if ( "\u789D".equals( ch ) ) {
				ch = "\u1828\u1820";
			} else if ( "\u789E".equals( ch ) ) {
				ch = "\u182D\u1820";
			} else if ( "\u78A0".equals( ch ) ) {
				ch = "\u182D\u1824";
			} else if ( "\u78A2".equals( ch ) ) {
				ch = "\u182C\u1820";
			} else if ( "\u78A4".equals( ch ) ) {
				ch = "\u182C\u1824";
			} else if ( "\u78A6".equals( ch ) ) {
				ch = "\u182F\u1820";
			} else if ( "\u78A8".equals( ch ) ) {
				ch = "\u182F\u1824";
			} else if ( "\u78A9".equals( ch ) ) {
				ch = "\u182E\u1820";
			} else if ( "\u78AA".equals( ch ) ) {
				ch = "\u182E\u1824";
			} else if ( "\u78AB".equals( ch ) ) {
				ch = "\u1833\u1820";
			} else if ( "\u78AC".equals( ch ) ) {
				ch = "\u1833\u1824";
			} else if ( "\u78AD".equals( ch ) ) {
				ch = "\u1830\u1820";
			} else if ( "\u78AE".equals( ch ) ) {
				ch = "\u1830\u1824";
			} else if ( "\u78AF".equals( ch ) ) {
				ch = "\u182D\u1830\u1820";
			} else if ( "\u78B5".equals( ch ) ) {
				ch = "\u182D\u1826\u182F";
			} else if ( "\u78B6".equals( ch ) ) {
				ch = "\u1836\u1820";
			} else if ( "\u78B7".equals( ch ) ) {
				ch = "\u1836\u1824";
			} else if ( "\u78B8".equals( ch ) ) {
				ch = "\u1835\u1820";
			} else if ( "\u78BA".equals( ch ) ) {
				ch = "\u1835\u1824";
			} else if ( "\u78BB".equals( ch ) ) {
				ch = "\u182F\u1820";
			} else if ( "\u78BC".equals( ch ) ) {
				ch = "\u1828\u1822";
			} else if ( "\u78BD".equals( ch ) ) {
				ch = "\u1835\u1822";
			} else if ( "\u78BF".equals( ch ) ) {
				ch = "\u1830\u1822";
			} else if ( "\u78C0".equals( ch ) ) {
				ch = "\u1833\u1824";
			} else if ( "\u78C2".equals( ch ) ) {
				ch = "\u1834\u1820";
			} else if ( "\u78C3".equals( ch ) ) {
				ch = "\u1834\u1824";
			} else if ( "\u78C4".equals( ch ) ) {
				ch = "\u1834\u1822";
			} else if ( "\u78C6".equals( ch ) ) {
				ch = "\u1834\u1824";
			} else if ( "\u78C7".equals( ch ) ) {
				ch = "\u182D\u1820\u1837";
			} else if ( "\u78C8".equals( ch ) ) {
				ch = "\u1830\u1822";
			} else if ( "\u78CC".equals( ch ) ) {
				ch = "\u182D\u1821\u1822";
			} else if ( "\u78CD".equals( ch ) ) {
				ch = "\u182A\u1824\u182F";
			} else if ( "\u78CE".equals( ch ) ) {
				ch = "\u182A\u182F\u1820";
			} else if ( "\u78CF".equals( ch ) ) {
				ch = "\u182D\u182F\u1821";
			} else if ( "\u78D1".equals( ch ) ) {
				ch = "\u182A\u1824\u182F";
			} else if ( "\u78D2".equals( ch ) ) {
				ch = "\u182A\u1820\u1822";
			} else if ( "\u78D3".equals( ch ) ) {
				ch = "\u1828\u1820";
			} else if ( "\u78D6".equals( ch ) ) {
				ch = "\u1820";
			} else if ( "\u78D7".equals( ch ) ) {
				ch = "\u1837\u1820";
			} else if ( "\u78D8".equals( ch ) ) {
				ch = "\u1837\u1822";
			} else if ( "\u78DA".equals( ch ) ) {
				ch = "\u1824\u1824";
			} else if ( "\u78DB".equals( ch ) ) {
				ch = "\u1835\u1824";
			} else if ( "\u78DC".equals( ch ) ) {
				ch = "\u182F\u1824";
			} else if ( "\u78DD".equals( ch ) ) {
				ch = "\u182A\u1830";
			} else if ( "\u78DE".equals( ch ) ) {
				ch = "\u1837\u1824";
			} else if ( "\u78DF".equals( ch ) ) {
				ch = "\u00B7";
			} else if ( "\u78E0".equals( ch ) ) {
				ch = "\u182D\u1824";
			} else if ( "\u78E1".equals( ch ) ) {
				ch = "\u182C\u1824";
			} else if ( "\u78E2".equals( ch ) ) {
				ch = "\u1805";
			} else if ( "\u78E3".equals( ch ) ) {
				ch = "\u1800\u180B";
			} else if ( "\u78E4".equals( ch ) ) {
				ch = "\u1820";
			} else if ( "\u78E5".equals( ch ) ) {
				ch = "\u1824\u1824";
			} else if ( "\u78E6".equals( ch ) ) {
				ch = "\u182D\u180C";
			} else if ( "\u78E7".equals( ch ) ) {
				ch = "\u182D\u1821";
			} else if ( "\u78E9".equals( ch ) ) {
				ch = "\u182D\u1821";
			} else if ( "\u78EA".equals( ch ) ) {
				ch = "\u182D\u1822";
			} else if ( "\u78EB".equals( ch ) ) {
				ch = "\u182D\u1822";
			} else if ( "\u78ED".equals( ch ) ) {
				ch = "\u182D\u1826";
			} else if ( "\u78EE".equals( ch ) ) {
				ch = "\u182D\u1826";
			} else if ( "\u78EF".equals( ch ) ) {
				ch = "\u182D\u1826";
			} else if ( "\u78F0".equals( ch ) ) {
				ch = "\u182D\u1826\u180B";
			} else if ( "\u78F1".equals( ch ) ) {
				ch = "\u182D\u1827";
			} else if ( "\u78F3".equals( ch ) ) {
				ch = "\u182D\u1827";
			} else if ( "\u78F5".equals( ch ) ) {
				ch = "\u182D\u180C\u1821";
			} else if ( "\u78F6".equals( ch ) ) {
				ch = "\u182D\u180C\u1821";
			} else if ( "\u78F8".equals( ch ) ) {
				ch = "\u182D\u180C\u1822";
			} else if ( "\u78F9".equals( ch ) ) {
				ch = "\u182D\u180C\u1822";
			} else if ( "\u78FB".equals( ch ) ) {
				ch = "\u182D\u180C\u1826";
			} else if ( "\u78FC".equals( ch ) ) {
				ch = "\u182D\u180C\u1826";
			} else if ( "\u78FD".equals( ch ) ) {
				ch = "\u182D\u180C\u1826";
			} else if ( "\u78FE".equals( ch ) ) {
				ch = "\u182D\u180C\u1826";
			} else if ( "\u78FF".equals( ch ) ) {
				ch = "\u182D\u180C\u1827";
			} else if ( "\u7900".equals( ch ) ) {
				ch = "\u182D\u180C\u1827";
			} else if ( "\u7902".equals( ch ) ) {
				ch = "\u1833";
			} else if ( "\u7903".equals( ch ) ) {
				ch = "\u1837";
			} else if ( "\u7904".equals( ch ) ) {
				ch = "\u1838";
			} else if ( "\u7906".equals( ch ) ) {
				ch = "\u1824\u1824";
			} else if ( "\u7907".equals( ch ) ) {
				ch = "\u182D\u180C";
			} else if ( "\u7908".equals( ch ) ) {
				ch = "\u182D\u1821";
			} else if ( "\u7909".equals( ch ) ) {
				ch = "\u182D\u1821";
			} else if ( "\u790A".equals( ch ) ) {
				ch = "\u182D\u1822";
			} else if ( "\u790B".equals( ch ) ) {
				ch = "\u182D\u1822";
			} else if ( "\u790C".equals( ch ) ) {
				ch = "\u182D\u1826";
			} else if ( "\u79E4".equals( ch ) ) {
				ch = "\u1833";
			} else if ( "\u7A20".equals( ch ) ) {
				ch = "\u1837";
			} else if ( "\u7B79".equals( ch ) ) {
				ch = "\u1824\u1824";
			} else if ( "\u7EF8".equals( ch ) ) {
				ch = "\u182D\u1821";
			} else if ( "\u7FC5".equals( ch ) ) {
				ch = "\u182D\u1827";
			} else if ( "\u7FF1".equals( ch ) ) {
				ch = "\uFE14";
			} else if ( "\u803B".equals( ch ) ) {
				ch = "\u182D\u1826";
			} else if ( "\u81E3".equals( ch ) ) {
				ch = "\u182D\u1824";
			} else if ( "\u81ED".equals( ch ) ) {
				ch = "\u1828\u1820";
			} else if ( "\u866B".equals( ch ) ) {
				ch = "\u182D\u180C\u1826";
			} else if ( "\u89E6".equals( ch ) ) {
				ch = "\u182D\u1827";
			} else if ( "\u8D64".equals( ch ) ) {
				ch = "\u182D\u1827";
			} else if ( "\u8D85".equals( ch ) ) {
				ch = "\u182A\u182F\u1820";
			} else if ( "\u8E0C".equals( ch ) ) {
				ch = "\u1833";
			} else if ( "\u8E87".equals( ch ) ) {
				ch = "\u182C\u1820";
			} else if ( "\u8F66".equals( ch ) ) {
				ch = "\u1835\u1824";
			} else if ( "\u8FB0".equals( ch ) ) {
				ch = "\u182C\u1824";
			} else if ( "\u8FDF".equals( ch ) ) {
				ch = "\u182D\u1821";
			} else if ( "\u916C".equals( ch ) ) {
				ch = "\u182D\u180C\u1827";
			} else if ( "\u949E".equals( ch ) ) {
				ch = "\u182A\u1824\u182F";
			} else if ( "\u9504".equals( ch ) ) {
				ch = "\u182C\u1824";
			} else if ( "\u957F".equals( ch ) ) {
				ch = "\u1830\u1822";
			} else if ( "\u963F".equals( ch ) ) {
				ch = "\u1826";
			} else if ( "\u9664".equals( ch ) ) {
				ch = "\u1836\u1824";
			} else if ( "\u96CF".equals( ch ) ) {
				ch = "\u1836";
			} else if ( "\u9A70".equals( ch ) ) {
				ch = "\u182D\u1822";
			} else if ( "\u9F7F".equals( ch ) ) {
				ch = "\u182d\u1926";
			} else if ( "\uE40B".equals( ch ) ) {
				ch = "";
			}
			sb.append( ch );
		}

		String tmp = sb.toString().replaceAll("\u1822\u1822", "\u1822");
		CharacterIterator it = new StringCharacterIterator(tmp);
		StringBuilder sbLine = new StringBuilder();
		StringBuilder sbWord = new StringBuilder();
		for (char ch=it.first(); ch != CharacterIterator.DONE; ch=it.next()) {
			if ( UtilsMongolian.isMonglianCharacter( ch,false ) ) {
				sbWord.append( ch );
			} else {
				if ( sbWord.length() > 0 ) {
					String word = sbWord.toString();
					if ( word.indexOf( "\u1821" ) >= 0 || word.indexOf( "\u1826" ) >= 0 || word.indexOf( "\u1827" ) >= 0 ) {
						word = word.replaceAll("\u1820", "\u1821");
						word = word.replaceAll("\u1824", "\u1826");
					}
					sbLine.append( word );
					sbWord = new StringBuilder("");
				}
				sbLine.append( ch );
			}
		}
		if ( sbWord.length() > 0 ) {
			String word = sbWord.toString(); 
			if ( word.indexOf( "\u1821" ) >= 0 || word.indexOf( "\u1826" ) >= 0 || word.indexOf( "\u1827" ) >= 0 ) {
				word = word.replaceAll("\u1820", "\u1821");
				word = word.replaceAll("\u1824", "\u1826");
			}
			sbLine.append( word );
			sbWord = new StringBuilder("");
		}

		return sbLine.toString();

	}

	public static String bytesToHex(byte[] bytes) {
	    char[] hexChars = new char[bytes.length * 2];
	    int v;
	    for ( int j = 0; j < bytes.length; j++ ) {
	        v = bytes[j] & 0xFF;
	        hexChars[j * 2] = hexArray[v >>> 4];
	        hexChars[j * 2 + 1] = hexArray[v & 0x0F];
	    }
	    return new String(hexChars);
	}
	
	public static Map<String,String> getGB2312ToUnicodeMap() {
		Map<String,String> map = new HashMap<String,String>();

		for (int i = 0; i < GB2312UnicodeA.GB2312_UNICODE_A.length; i++) {
			map.put(GB2312UnicodeA.GB2312_UNICODE_A[i][0], GB2312UnicodeA.GB2312_UNICODE_A[i][1]);
		}
		
		for (int i = 0; i < GB2312UnicodeB.GB2312_UNICODE_B.length; i++) {
			map.put(GB2312UnicodeB.GB2312_UNICODE_B[i][0], GB2312UnicodeB.GB2312_UNICODE_B[i][1]);
		}
		
		for (int i = 0; i < GB2312UnicodeC.GB2312_UNICODE_C.length; i++) {
			map.put(GB2312UnicodeC.GB2312_UNICODE_C[i][0], GB2312UnicodeC.GB2312_UNICODE_C[i][1]);
		}
		
		for (int i = 0; i < GB2312UnicodeD.GB2312_UNICODE_D.length; i++) {
			map.put(GB2312UnicodeD.GB2312_UNICODE_D[i][0], GB2312UnicodeD.GB2312_UNICODE_D[i][1]);
		}
		
		for (int i = 0; i < GB2312UnicodeE.GB2312_UNICODE_E.length; i++) {
			map.put(GB2312UnicodeE.GB2312_UNICODE_E[i][0], GB2312UnicodeE.GB2312_UNICODE_E[i][1]);
		}
		
		for (int i = 0; i < GB2312UnicodeF.GB2312_UNICODE_F.length; i++) {
			map.put(GB2312UnicodeF.GB2312_UNICODE_F[i][0], GB2312UnicodeF.GB2312_UNICODE_F[i][1]);
		}
		
		return map;
	}
	
}
