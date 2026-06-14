package org.mongol.lang.siqinbilige.utils;

import java.text.CharacterIterator;
import java.text.StringCharacterIterator;
import java.util.Map;

public class UtilsMongolianOldToNew {

	public static final char NIRVGV	= 0x180A;
	public static final char FVS1	= 0x180B;
	public static final char FVS2	= 0x180C;
	public static final char FVS3	= 0x180D;
	public static final char FVS4	= 0x180F;
	public static final char MVS	= 0x180E;
	public static final char ZWNJ	= 0x200C;
	public static final char ZWJ	= 0x200D;
	public static final char NNBSP	= 0x202F;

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
		} else if ( character == FVS1 || character == FVS2 || character == FVS3 || character == FVS4 ) {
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

	static public String convert( String lineOfText ) {

		if( lineOfText == null || lineOfText.trim().length() <= 0 ) {
			return lineOfText;
		}

		Map<String,String> mapDagabvri = UtilsMongolianDagabvri.getDagabvriMap();
		mapDagabvri.remove(UtilsMongolianDagabvri.DAGAN);
		mapDagabvri.remove(UtilsMongolianDagabvri.TUR);
		mapDagabvri.remove(UtilsMongolianDagabvri.YIN);
		
		StringBuilder sbLine = new StringBuilder();
		StringBuilder sb = new StringBuilder();
		int len = lineOfText.length();
		for (int i=0; i<len; i++) {
			char ch = lineOfText.charAt(i);
			char prev = ' ';
			if( i>0 ) {
				prev = lineOfText.charAt(i-1);
			}
			char next = ' ';
			if( i<(len-1) ) {
				next = lineOfText.charAt(i+1);
			}

			if ( isMonglianCharacter( ch,false ) ) {
				if( ch == ZWJ  ) {
					sb.append( (char)0x180A );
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
					if(  mapDagabvri.containsKey(word) ) {
						if( sbLine.length() > 0 ) {
							char lastChar = sbLine.charAt(sbLine.length()-1);
							if( lastChar != MVS ) {
								word = MVS + word;
							}
						} else {
							if( word.charAt(0) != MVS ) {
								word = MVS + word;
							}
						}
						sbTrim(sbLine);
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
					// sbLine.append( (char)0x002C ); // ,
					sbLine.append( (char)0xFF0C );// ，
				} else if( ch == 0xFE11 ) {
					sbLine.append( (char)0x3001 );// 、
				} else if( ch == 0xFE12 ) {
					sbLine.append( (char)0x3002 );// 。
				} else if( ch == 0xFE14 ) {
					sbLine.append( (char)0x003B );// ;
					// sbLine.append( (char)0xFF1B );
				} else if( ch == 0xFE15 ) {
					sbLine.append( (char)0x0021 );
					//sbLine.append( (char)0xFF01 );// ！
				} else if( ch == 0xFE16 ) {
					sbLine.append( (char)0x003F );
					// sbLine.append( (char)0xFF1F );// ？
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
			if(  mapDagabvri.containsKey(word) ) {
				if( sbLine.length() > 0 ) {
					char lastChar = sbLine.charAt(sbLine.length()-1);
					if( lastChar != MVS ) {
						word = MVS + word;
					}
				} else {
					if( word.charAt(0) != MVS ) {
						word = MVS + word;
					}
				}
				sbTrim(sbLine);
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

			char prevPrev = 0x0020;
			if( i>1 ) {
				prevPrev = word.charAt(i-2);
			}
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

		    char nextNextNext = 0x0020;
		    if( i < ( lastIndex - 2) ) {
		    	nextNextNext = word.charAt(i+3);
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
				} else if( prev == 0x1824 ) {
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
				} else if( prev == 0x182D ) {
					sb.append( FVS2 );
				}
			} else if( ch == FVS4  ) {
			} else if( ch == 0x180A ) {
		    	if( i==0 || i==lastIndex ) {
					sb.append(ch);
		    	}
		    } else if( ch == 0x180E && next == 0x180E ) {
			} else if( ch == 0x1821 && i==0 && ( next == 0x1820 || next == 0x1821) ) {
				sb.append( (char)0x1820 );
				i++;
		    } else if( ch == 0x1822 ) {
		    	if( ( prev == 0x1820 ||
						prev == 0x1821 ||
						prev == 0x1822 ||
						prev == 0x1823 ||
						prev == 0x1824 ||
						prev == 0x1825 ||
						prev == 0x1826 ||
						prev == 0x1827 ) && next == 0x1822 ) {
		    	} else if( next == MVS && ( nextNext == 0x1820 || nextNext == 0x1821 ) && ( nextNextNext < 0x1820 || nextNextNext > 0x1842 )  ) {
					sb.append( (char)0x1836 );
		    	} else {
					sb.append(ch);
		    	}
			} else if( ch == 0x1824 && prev == 0x1823 ) {
				sb.append( (char)0x1823 );
			} else if( i>1 && ch == 0x1823 ) {
				sb.append( (char)0x1824 );
			} else if( ch == 0x1826 && prev == 0x1825 ) {
				sb.append( (char)0x1825 );
			} else if( ch == 0x1825 ) {
				if( i>1 || next == 0x1822 ) {
					sb.append( (char)0x1826 );
				} else {
					sb.append(ch);
				}
			} else if( ch == 0x182C) {
				if( ( prev == 0x1830 || prev == 0x1833 ) && ( next==0x1820 || next==0x1823 || next==0x1824 ) ) {
					sb.append( (char)0x182D );
				} else if( i<lastIndex && !isMonglianVowel(next) ) {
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
		    } else if ( ch == 0x1831 ) {
		    	if( next == 0x1822 && lastIndex > 1 ) {
					sb.append( ch );
					sb.append( (char)0x180C );
		    	} else {
					sb.append(ch);
		    	}
		    } else if ( ch == 0x1833) {
				sb.append(ch);
		    	if( i==0 && next == 0x1827 ) {
					sb.append( (char)0x180B );
				} else if( i==1 && prev == 0x1821 && ( next >= 0x182F || next >= 0x1830 || next >= 0x1831 ) ) {
					sb.append( (char)0x180B );
		    	}
		    } else if ( ch == 0x1836 ) {
		    	if ( ( i == lastIndex && lastIndex > 0 ) || ( next >= 0x1828 && next <= 0x1842 ) ) {
					sb.append( (char)0x1822 );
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
				newWord = newWord.substring(0,newWord.length()-7) + "ᠪᠢᠯᠢᠭ᠌";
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

}
