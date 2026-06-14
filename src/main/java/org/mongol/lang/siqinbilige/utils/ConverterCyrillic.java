package org.mongol.lang.siqinbilige.utils;

import java.text.CharacterIterator;
import java.text.StringCharacterIterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.entity.Relation;

public class ConverterCyrillic {

	@SuppressWarnings("serial")
	public static final Map<String , String> DICTIONARY_TYPE_MAP = new LinkedHashMap<String , String>() {{
	    put("1",	"ᠳᠡᠯᠭᠡᠷᠡᠩᠭᠦᠢ"     );
	    put("2",	"ᠬᠤᠷᠢᠶᠠᠩᠭᠤᠢ");
	    put("3",	"ᠲᠣᠪᠴᠢ");
	}};

	public static final Character SPACE = ' ';

	public static final String MONGOLIAN_SUFFIX_CHV="᠎ᠴᠤ";
	public static final String MONGOLIAN_SUFFIX_LA="᠎ᠯᠠ";

	public static final String CYRILLIC_WORD_S = "ш";
	public static final String CYRILLIC_WORD_DEE = "дээ";
	public static final String MONGOL_WORD_SIDE = "ᠰᠢᠳᠡ";
	
	public static String [] getCyrillicWords( String lineOfText ) {
		if( lineOfText == null ) {
			return new String[] {};
		}
		String [] words = null;
		Map<String,String> map = new HashMap<String,String>();
		List<String> list = new ArrayList<String>();

		String [] wordsAll = getCyrillicWordsAll(lineOfText);
		for (int i = 0; i < wordsAll.length; i++) {
			if ( !map.containsKey(wordsAll[i] ) ) {
				list.add( wordsAll[i] );
			}
		}
		words = new String[list.size()];
		list.toArray( words );

		return words;
	}

	public static String [] getCyrillicWordsAll( String lineOfText ) {
		String [] words = null;
		List<String> list = new ArrayList<String>();

		String line = lineOfText;

		CharacterIterator it = new StringCharacterIterator(line);
		StringBuilder sb = new StringBuilder();
		for (char ch=it.first(); ch != CharacterIterator.DONE; ch=it.next()) {
			if ( isCyrillicMonglianCharacter( ch ) ) {
				sb.append( ch );
			} else if ( 'Ї' == ch ) {
				sb.append('Ү');
			} else if ( 'Y' == ch ) {
				sb.append('Ү');
			} else if ( 'V' == ch ) {
				sb.append('Ү');
			} else if ( 'v' == ch) {
				sb.append('ү');
			} else if ( 'ї' == ch ) {
				sb.append('Ү');
			} else if ( 'є' == ch ) {
				sb.append('ө');
			} else if ( 'Є' == ch ) {
				sb.append('Ө');
			} else if ( 'Ѳ' == ch ) {
				sb.append('Ө');
			} else if ( 'ѳ' == ch ) {
				sb.append('ө');
			} else if ( 'X' == ch ) {
				sb.append('Х');
			} else if ( 'x' == ch ) {
				sb.append('х');
			} else if ( 'M' == ch ) {
				sb.append('М');
			} else if ( 'm' == ch ) {
				sb.append('м');
			} else if ( '¬' == ch ) {
			} else {
				if ( sb.length() > 0 ) {
					list.add( sb.toString() );
					sb = new StringBuilder("");
				}
			}
		}
		if ( sb.length() > 0 ) {
			list.add( sb.toString() );
			sb = new StringBuilder("");
		}

		words = new String[list.size()];
		list.toArray( words );

		return words;
	}

	public static String convertToMongol( String cyrillic, MongolWordMap mongolWordMap, CyrillicMongolMap cyrillicMongolMap, Map<String,String> nMap ) {
		mongolWordMap.load(false);
		cyrillicMongolMap.load(false);

		List<String> dList = new ArrayList<String>();
		for (Map.Entry<String, String> entry : cyrillicMongolMap.mapSupplement.entrySet()) {
			dList.add(entry.getKey());
		}

		if( nMap == null ) {
			nMap = new HashMap<String,String>();
		}

		if ( cyrillic == null || cyrillic.trim().length() <= 0 ) return cyrillic;
		StringBuilder mongol = new StringBuilder();
		StringBuilder sb = new StringBuilder();
		String prevWord = "";
		String tmp = cyrillic + " ";
		char ch			= 0;
		char chPrev		= 0;
		char chPrevPrev	= 0;
		char chNext		= 0;

		int len = tmp.length()-1;
		for (int i = 0; i <= len; i++){
			chPrev = 0;
			chPrevPrev = 0;
			chNext = 0;
			ch = tmp.charAt(i);
			if( i > 1 ) {
				chPrevPrev = tmp.charAt(i-2);
			}
			if( i > 0 ) {
				chPrev = tmp.charAt(i-1);
			}
			if( i < len ) {
				chNext = tmp.charAt(i+1);
			}
			if (isCyrillicMonglianCharacter(ch)) {
				if( 'а' == ch || 'э' == ch || 'о' == ch || 'у' == ch || 'ө' == ch || 'ү' == ch) {
					if(        'а' == chPrevPrev && 'а' == ch && 'а' == chPrev  ) {
					} else if( 'я' == chPrevPrev && 'а' == ch && 'а' == chPrev  ) {
					} else if( 'э' == chPrevPrev && 'э' == ch && 'э' == chPrev  ) {
					} else if( 'о' == chPrevPrev && 'о' == ch && 'о' == chPrev  ) {
					} else if( 'у' == chPrevPrev && 'у' == ch && 'у' == chPrev  ) {
					} else if( 'ө' == chPrevPrev && 'ө' == ch && 'ө' == chPrev  ) {
					} else if( 'ү' == chPrevPrev && 'ү' == ch && 'ү' == chPrev  ) {
					} else {
						sb.append(ch);
						chPrev = ch;
					}
				} else if( ch == 'и' && chNext == 0x0306 ) {
					sb.append("й");
					chPrev = 'й';
					i++;
				} else if( ch == 'И' && chNext == 0x0306 ) {
					sb.append("Й");
					chPrev = 'Й';
					i++;
				} else {
					sb.append(ch);
					chPrev = ch;
				}
			} else if ( 'Y' == ch && ( isCyrillicMonglianCharacter( chPrev) || isCyrillicMonglianCharacter( chNext) || chNext == 'v' ) ) {
				sb.append('Ү');
				chPrev = 'Ү';
			} else if ( 'V' == ch && ( isCyrillicMonglianCharacter( chPrev) || isCyrillicMonglianCharacter( chNext) || chNext == 'v' ) ) {
				sb.append('Ү');
				chPrev = 'Ү';
			} else if ( 'v' == ch && ( isCyrillicMonglianCharacter( chPrev) || isCyrillicMonglianCharacter( chNext) || chNext == 'v' || chPrev == 'v' ) ) {
				sb.append('ү');
				chPrev = 'ү';
			} else if ( 'X' == ch && ( isCyrillicMonglianCharacter( chPrev) || isCyrillicMonglianCharacter( chNext) || chNext == 'v') ) {
				sb.append('Х');
				chPrev = 'Х';
			} else if ( 'x' == ch && ( isCyrillicMonglianCharacter( chPrev) || isCyrillicMonglianCharacter( chNext) || chNext == 'v' || chPrev == 'v'  ) ) {
				sb.append('х');
				chPrev = 'х';
			} else if ( 'M' == ch && ( isCyrillicMonglianCharacter( chPrev) || isCyrillicMonglianCharacter( chNext) || chNext == 'v' ) ) {
				sb.append('М');
				chPrev = 'М';
			} else if ( 'm' == ch && ( isCyrillicMonglianCharacter( chPrev) || isCyrillicMonglianCharacter( chNext) || chNext == 'v' || chPrev == 'v'  ) ) {
				sb.append('м');
				chPrev = 'м';
			} else if ( 'Ї' == ch && ( isCyrillicMonglianCharacter( chPrev) || isCyrillicMonglianCharacter( chNext) || chNext == 'v' ) ) {
				sb.append('Ү');
				chPrev = 'Ү';
			} else if ( 'e' == ch && ( isCyrillicMonglianCharacter( chPrev) || isCyrillicMonglianCharacter( chNext) ) ) {
				sb.append('е');
				chPrev = 'е';
			} else if ( 'ї' == ch ) {
				sb.append('Ү');
				chPrev = 'Ү';
			} else if ( 'є' == ch ) {
				sb.append('ө');
				chPrev = 'ө';
			} else if ( 'Є' == ch ) {
				sb.append('Ө');
				chPrev = 'Ө';
			} else if ( 'Ѳ' == ch ) {
				sb.append('Ө');
				chPrev = 'Ө';
			} else if ( 'ѳ' == ch ) {
				sb.append('ө');
				chPrev = 'ө';
			} else if ( '-' == ch ) {
				sb.append(ch);
				chPrev = ch;
			} else if ( '–' == ch ) {
				sb.append('-');
				chPrev = '-';
			} else if ( '¬' == ch ) {
			} else {
				if (  '­' != ch && sb.length() > 0) {
					String word = sb.toString();
					if ( word.length() == 1 && isCyrillicAllUpper(word)  && '.' == ch ) {
						mongol.append( convertOneCyrillicToMongolian( word ) );
					} else if ( "-".equals(word) ) {
						mongol.append( word  );
					} else if ( ( "ч".equals(word) || "Ч".equals(word) ) && mongol.length() > 0 ) {
						UtilsMongolian.sbTrim(mongol);
						mongol.append( MONGOLIAN_SUFFIX_CHV );
					} else if ( ( "л".equals(word) || "Л".equals(word) ) && mongol.length() > 0 ) {
						UtilsMongolian.sbTrim(mongol);
						mongol.append( MONGOLIAN_SUFFIX_LA );
					} else {
						if (cyrillicMongolMap.mapSpecial.containsKey(word)) {
							mongol.append( cyrillicMongolMap.mapSpecial.get( word ) );
						} else if( CYRILLIC_WORD_DEE.equals(word) && CYRILLIC_WORD_S.equals(prevWord) ){
							while( mongol.length()> 0 && mongol.charAt(mongol.length()-1) == ' ' ) {
								mongol.deleteCharAt(mongol.length()-1);
							}
							mongol.deleteCharAt(mongol.length()-1);
							mongol.append(MONGOL_WORD_SIDE);
						} else {
							String [] words = word.split( "-" );
							for (int j = 0; j < words.length; j++) {
								word = words[j];
								if ( j > 0 ) {
									if (cyrillicMongolMap.mapSpecial.containsKey("-"+word.toLowerCase())) {
										mongol.append( cyrillicMongolMap.mapSpecial.get( "-"+word.toLowerCase() ) );
										continue;
									} else {
										mongol.append( "-" );
									}
								}

								if (cyrillicMongolMap.mapAbbreviation.containsKey(word)) {
									mongol.append( cyrillicMongolMap.mapAbbreviation.get(word ));
								} else {
									String lWord = word.toLowerCase();
									if (cyrillicMongolMap.map.containsKey(lWord)) {
										if ( SPACE == ch && cyrillicMongolMap.mapRelation.containsKey(lWord) ) {

											Relation relation = cyrillicMongolMap.mapRelation.get(lWord);

											int k=i+1;
											String nextWord = "";
											char chTemp = tmp.charAt(k);
											while ( SPACE == chTemp ) {
												k++;
												chTemp = tmp.charAt(k);
											}
											while (isCyrillicMonglianCharacter(chTemp)) {
												nextWord += chTemp;
												k++;
												chTemp = tmp.charAt(k);
											}

											if ( relation.prevMap.containsKey(prevWord) ) {
												mongol.append( relation.prevMap.get(prevWord) );
											} else if ( relation.nextMap.containsKey(nextWord) ) {
												mongol.append( relation.nextMap.get(nextWord) );
											} else {
												boolean exists = false;
												for (String key : relation.nextMap.keySet()) {
													if( nextWord.startsWith(key) ) {
														exists = true;
														mongol.append( relation.nextMap.get(key) );
														break;
													}
												}
												if( !exists ) {
													mongol.append( cyrillicMongolMap.map.get( lWord) );
												}
											}
										} else if( ( '.' == ch || '?' == ch || i >= len ) && cyrillicMongolMap.mapOther.containsKey(lWord) ) {
											mongol.append( cyrillicMongolMap.mapOther.get( lWord) );
										} else {
											mongol.append( cyrillicMongolMap.map.get( lWord) );
										}
									} else {
										boolean exists = false;
										nMap.put(lWord, null);
										for (String key : dList) {
											if ( lWord.endsWith(key) ) {
												String base = lWord.substring(0,lWord.length()-key.length());
												if( cyrillicMongolMap.map.containsKey(base) ) {
													mongol.append( cyrillicMongolMap.map.get(base) + cyrillicMongolMap.mapSupplement.get(key));
													nMap.put(lWord, cyrillicMongolMap.map.get(base) + cyrillicMongolMap.mapSupplement.get(key));
													cyrillicMongolMap.map.put(lWord, cyrillicMongolMap.map.get(base) + cyrillicMongolMap.mapSupplement.get(key));
													exists = true;
													break;
												}
											}
										}
										if( !exists ) {
											mongol.append( word );
										}
									}
								}
							}
						}
					}
					sb = new StringBuilder("");
					prevWord = word;
				}


				if ( '.' == ch ) {
					if ( isCyrillicMonglianCharacter( chPrev ) && isCyrillicMonglianCharacter( chNext )) {
						mongol.append( "\u00B7" ); 
					} else if ( isCyrillicMonglianCharacter( chPrev )) {
						mongol.append( "᠃" ); 
					} else if( chPrev == '.' && chNext == '.' ) {
						mongol.deleteCharAt(mongol.length()-1); 
						mongol.append( "᠁" );
						i++;
					} else {
						mongol.append( ch );
					}
//				} else if ( ';' == ch ) {
//					mongol.append( "︔" );
				} else if ( ',' == ch ) {
					mongol.append( "᠂" );
				} else if ( '!' == ch ) {
					if ( mongol.length() > 0 && mongol.charAt(mongol.length()-1) == '︕' ) {
						mongol.deleteCharAt(mongol.length()-1); 
						mongol.append( "‼" );
					} else if ( mongol.length() > 0 && mongol.charAt(mongol.length()-1) == '︖' ) {
						mongol.deleteCharAt(mongol.length()-1); 
						mongol.append( "⁉" );
					} else {
						mongol.append( "!" );
					}
				} else if ( '?' == ch ) {
					if ( mongol.length() > 0 && mongol.charAt(mongol.length()-1) == '︕' ) {
						mongol.deleteCharAt(mongol.length()-1); 
						mongol.append( "⁈" );
					} else {
						mongol.append( "?" );
					}
				} else if ( '“' == ch ) {
					mongol.append( "«" );
				} else if ( '”' == ch ) {
					mongol.append( "»" );
				} else if ( '(' == ch ) {
					mongol.append( "(" );
				} else if ( ')' == ch ) {
					mongol.append( ")" );
				} else if ( '_' ==  ch ) {
					mongol.append( "︱" );
				} else if ( '…' == ch ){
					mongol.append( "᠁" );
				} else {
					mongol.append( ch );
				}
			}
		}

		tmp = mongol.toString();
		// tmp = UtilsMongolian.correctMongolianWords(tmp,mongolWordMap,false);
		return tmp;
	}

	public static boolean isCyrillicMonglianCharacter( Character character ) {

		boolean result = false;

		if ( ALL_UPPER_MAP.containsKey(character) || ALL_LOWER_MAP.containsKey(character) ) {
			result = true;
		}

		return result;
	}

	public static boolean isCyrillicAllUpper( String word ) {

		boolean result = true;

		CharacterIterator it = new StringCharacterIterator(word);
		for (char ch=it.first(); ch != CharacterIterator.DONE; ch=it.next()) {
			if ( !isCyrillicMonglianCharacterUpper( ch ) ) {
				result = false;
				break;
			}
		}

		return result;
	}

	public static boolean isCyrillicMonglianCharacterUpper( Character character ) {
		boolean result = false;

		if ( ALL_UPPER_MAP.containsKey(character) ) {
			result = true;
		}

		return result;
	}

	private static String convertOneCyrillicToMongolian( String oneUpperCyrillic ) {
		String result = "";
		if ( "А".equals( oneUpperCyrillic ) ) {
			result = "ᠠ᠊";
		} else if ( "Б".equals( oneUpperCyrillic ) ) {
				result = "ᠪ᠊";
		} else if ( "В".equals( oneUpperCyrillic ) ) {
			result = "ᠸ᠊";
		} else if ( "Г".equals( oneUpperCyrillic ) ) {
			result = "ᠭ᠊";
		} else if ( "Д".equals( oneUpperCyrillic ) ) {
			result = "ᠳ᠋᠊";
		} else if ( "Е".equals( oneUpperCyrillic ) ) {
			result = "ᠶ᠊";
		} else if ( "Ё".equals( oneUpperCyrillic ) ) {
			result = "ᠶᠣ᠊";
		} else if ( "Ж".equals( oneUpperCyrillic ) ) {
			result = "ᠵᠢ᠊";
		} else if ( "З".equals( oneUpperCyrillic ) ) {
			result = "ᠵ᠊";
		} else if ( "И".equals( oneUpperCyrillic ) ) {
			result = "ᠢ᠊";
		} else if ( "К".equals( oneUpperCyrillic ) ) {
			result = "ᠺ᠊";
		} else if ( "К".equals( oneUpperCyrillic ) ) {
			result = "ᠻ᠊";
		} else if ( "Л".equals( oneUpperCyrillic ) ) {
			result = "ᠯ᠊";
		} else if ( "М".equals( oneUpperCyrillic ) ) {
			result = "ᠮ᠊";
		} else if ( "Н".equals( oneUpperCyrillic ) ) {
			result = "ᠨ᠊";
		} else if ( "О".equals( oneUpperCyrillic ) ) {
			result = "ᠣ᠊";
		} else if ( "Ө".equals( oneUpperCyrillic ) ) {
			result = "ᠥ᠊";
		} else if ( "П".equals( oneUpperCyrillic ) ) {
			result = "ᠫ᠊";
		} else if ( "Р".equals( oneUpperCyrillic ) ) {
			result = "ᠷ᠊";
		} else if ( "С".equals( oneUpperCyrillic ) ) {
			result = "ᠰ᠊";
		} else if ( "Т".equals( oneUpperCyrillic ) ) {
			result = "ᠲ᠊";
		} else if ( "У".equals( oneUpperCyrillic ) ) {
			result = "ᠤ᠊";
		} else if ( "Ү".equals( oneUpperCyrillic ) ) {
			result = "ᠦ᠊";
		} else if ( "Ф".equals( oneUpperCyrillic ) ) {
			result = "ᠹ᠊";
		} else if ( "Х".equals( oneUpperCyrillic ) ) {
			result = "ᠬ᠊";
		} else if ( "Ц".equals( oneUpperCyrillic ) ) {
			result = "ᠴ᠊";
		} else if ( "Ч".equals( oneUpperCyrillic ) ) {
			result = "ᠴᠢ᠊";
		} else if ( "Ш".equals( oneUpperCyrillic ) ) {
			result = "ᠱ᠊";
		} else if ( "Э".equals( oneUpperCyrillic ) ) {
			result = "ᠡ᠊";
		} else if ( "Ю".equals( oneUpperCyrillic ) ) {
			result = "ᠶ᠊";
		} else if ( "Я".equals( oneUpperCyrillic ) ) {
			result = "ᠶᠠ᠊";
		}
		return result;
	}

	public static String convertCyrillicLocalToUnicode( String text ) {
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < text.length(); i++) {
			String ch = text.substring( i, i+1 );
			if ( ch.equals( "\u00A8" ) ) {
				sb.append( "\u0401" ); //
			} else if ( ch.equals( "\u00AA" ) ) {
				sb.append( "\u04E8" ); //
			} else if ( ch.equals( "\u00AF" ) ) {
				sb.append( "\u04AE" ); //
			} else if ( ch.equals( "\u00B8" ) ) {
				sb.append( "\u0451" ); //
			} else if ( ch.equals( "\u00BA" ) ) {
				sb.append( "\u04E9" ); //
			} else if ( ch.equals( "\u00BF" ) ) {
				sb.append( "\u04AF" ); //
			} else if ( ch.equals( "\u00C0" ) ) {
				sb.append( "\u0410" ); //
			} else if ( ch.equals( "\u00C1" ) ) {
				sb.append( "\u0411" ); //
			} else if ( ch.equals( "\u00C2" ) ) {
				sb.append( "\u0412" ); //
			} else if ( ch.equals( "\u00C3" ) ) {
				sb.append( "\u0413" ); //
			} else if ( ch.equals( "\u00C4" ) ) {
				sb.append( "\u0414" ); //
			} else if ( ch.equals( "\u00C5" ) ) {
				sb.append( "\u0415" ); //
			} else if ( ch.equals( "\u00C6" ) ) {
				sb.append( "\u0416" ); //
			} else if ( ch.equals( "\u00C7" ) ) {
				sb.append( "\u0417" ); //
			} else if ( ch.equals( "\u00C8" ) ) {
				sb.append( "\u0418" ); //
			} else if ( ch.equals( "\u00C9" ) ) {
				sb.append( "\u0419" ); //
			} else if ( ch.equals( "\u00CA" ) ) {
				sb.append( "\u041A" ); //
			} else if ( ch.equals( "\u00CB" ) ) {
				sb.append( "\u041B" ); //
			} else if ( ch.equals( "\u00CC" ) ) {
				sb.append( "\u041C" ); //
			} else if ( ch.equals( "\u00CD" ) ) {
				sb.append( "\u041D" ); //
			} else if ( ch.equals( "\u00CE" ) ) {
				sb.append( "\u041E" ); //
			} else if ( ch.equals( "\u00CF" ) ) {
				sb.append( "\u041F" ); //
			} else if ( ch.equals( "\u00D0" ) ) {
				sb.append( "\u0420" ); //
			} else if ( ch.equals( "\u00D1" ) ) {
				sb.append( "\u0421" ); //
			} else if ( ch.equals( "\u00D2" ) ) {
				sb.append( "\u0422" ); //
			} else if ( ch.equals( "\u00D3" ) ) {
				sb.append( "\u0423" ); //
			} else if ( ch.equals( "\u00D4" ) ) {
				sb.append( "\u0424" ); //
			} else if ( ch.equals( "\u00D5" ) ) {
				sb.append( "\u0425" ); //
			} else if ( ch.equals( "\u00D6" ) ) {
				sb.append( "\u0426" ); //
			} else if ( ch.equals( "\u00D7" ) ) {
				sb.append( "\u0427" ); //
			} else if ( ch.equals( "\u00D8" ) ) {
				sb.append( "\u0428" ); //
			} else if ( ch.equals( "\u00D9" ) ) {
				sb.append( "\u0429" ); //
			} else if ( ch.equals( "\u00DA" ) ) {
				sb.append( "\u042A" ); //
			} else if ( ch.equals( "\u00DB" ) ) {
				sb.append( "\u042B" ); //
			} else if ( ch.equals( "\u00DC" ) ) {
				sb.append( "\u042C" ); //
			} else if ( ch.equals( "\u00DD" ) ) {
				sb.append( "\u042D" ); //
			} else if ( ch.equals( "\u00DE" ) ) {
				sb.append( "\u042E" ); //
			} else if ( ch.equals( "\u00DF" ) ) {
				sb.append( "\u042F" ); //
			} else if ( ch.equals( "\u00E0" ) ) {
				sb.append( "\u0430" ); //
			} else if ( ch.equals( "\u00E1" ) ) {
				sb.append( "\u0431" ); //
			} else if ( ch.equals( "\u00E2" ) ) {
				sb.append( "\u0432" ); //
			} else if ( ch.equals( "\u00E3" ) ) {
				sb.append( "\u0433" ); //
			} else if ( ch.equals( "\u00E4" ) ) {
				sb.append( "\u0434" ); //
			} else if ( ch.equals( "\u00E5" ) ) {
				sb.append( "\u0435" ); //
			} else if ( ch.equals( "\u00E6" ) ) {
				sb.append( "\u0436" ); //
			} else if ( ch.equals( "\u00E7" ) ) {
				sb.append( "\u0437" ); //
			} else if ( ch.equals( "\u00E8" ) ) {
				sb.append( "\u0438" ); //
			} else if ( ch.equals( "\u00E9" ) ) {
				sb.append( "\u0439" ); //
			} else if ( ch.equals( "\u00EA" ) ) {
				sb.append( "\u043A" ); //
			} else if ( ch.equals( "\u00EB" ) ) {
				sb.append( "\u043B" ); //
			} else if ( ch.equals( "\u00EC" ) ) {
				sb.append( "\u043C" ); //
			} else if ( ch.equals( "\u00ED" ) ) {
				sb.append( "\u043D" ); //
			} else if ( ch.equals( "\u00EE" ) ) {
				sb.append( "\u043E" ); //
			} else if ( ch.equals( "\u00EF" ) ) {
				sb.append( "\u043F" ); //
			} else if ( ch.equals( "\u00F0" ) ) {
				sb.append( "\u0440" ); //
			} else if ( ch.equals( "\u00F1" ) ) {
				sb.append( "\u0441" ); //
			} else if ( ch.equals( "\u00F2" ) ) {
				sb.append( "\u0442" ); //
			} else if ( ch.equals( "\u00F3" ) ) {
				sb.append( "\u0443" ); //
			} else if ( ch.equals( "\u00F4" ) ) {
				sb.append( "\u0444" ); //
			} else if ( ch.equals( "\u00F5" ) ) {
				sb.append( "\u0445" ); //
			} else if ( ch.equals( "\u00F6" ) ) {
				sb.append( "\u0446" ); //
			} else if ( ch.equals( "\u00F7" ) ) {
				sb.append( "\u0447" ); //
			} else if ( ch.equals( "\u00F8" ) ) {
				sb.append( "\u0448" ); //
			} else if ( ch.equals( "\u00F9" ) ) {
				sb.append( "\u0449" ); //
			} else if ( ch.equals( "\u00FA" ) ) {
				sb.append( "\u044A" ); //
			} else if ( ch.equals( "\u00FB" ) ) {
				sb.append( "\u044B" ); //
			} else if ( ch.equals( "\u00FC" ) ) {
				sb.append( "\u044C" ); //
			} else if ( ch.equals( "\u00FD" ) ) {
				sb.append( "\u044D" ); //
			} else if ( ch.equals( "\u00FE" ) ) {
				sb.append( "\u044E" ); //
			} else if ( ch.equals( "\u00FF" ) ) {
				sb.append( "\u044F" ); //
			} else {
				sb.append( ch );
			}
		}
		return sb.toString();
	}

	public static String convertCyrillicToEncryp( String text ) {
		if ( null == text || text.trim().length() <=0 ) {
			return text;
		}
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < text.length(); i++) {
			switch (text.charAt(i)) {
			case 'й' : sb.append("0");  break;
			case 'ы' : sb.append("1");  break;
			case 'щ' : sb.append("2");  break;
			case 'ц' : sb.append("3");  break;
			case 'з' : sb.append("4");  break;
			case 'е' : sb.append("5");  break;
			case 'ё' : sb.append("6");  break;
			case 'ю' : sb.append("7");  break;
			case 'ъ' : sb.append("8");  break;
			case 'ь' : sb.append("9");  break;
			case 'а' : sb.append("a");  break;
			case 'э' : sb.append("e");  break;
			case 'и' : sb.append("i");  break;
			case 'о' : sb.append("q");  break;
			case 'у' : sb.append("v");  break;
			case 'ө' : sb.append("o");  break;
			case 'ү' : sb.append("u");  break;
			case 'н' : sb.append("n");  break;
			case 'б' : sb.append("b");  break;
			case 'п' : sb.append("p");  break;
			case 'х' : sb.append("h");  break;
			case 'г' : sb.append("g");  break;
			case 'м' : sb.append("m");  break;
			case 'л' : sb.append("l");  break;
			case 'с' : sb.append("s");  break;
			case 'ш' : sb.append("x");  break;
			case 'т' : sb.append("t");  break;
			case 'д' : sb.append("d");  break;
			case 'ч' : sb.append("c");  break;
			case 'ж' : sb.append("j");  break;
			case 'я' : sb.append("y");  break;
			case 'р' : sb.append("r");  break;
			case 'в' : sb.append("w");  break;
			case 'к' : sb.append("k");  break;
			case 'ф' : sb.append("f");  break;
			case ' ' : sb.append(" ");  break;
			case 0x202F : sb.append("z");  break;
			default:
				break;
			}
		}

		return sb.toString();

	}

	public static String convertCyrillicToIme( String text ) {
		if ( null == text || text.trim().length() <=0 ) {
			return text;
		}

		char ch;
		String tmp = convertCyrillicToEncryp(text);
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < tmp.length(); i++){
			ch = tmp.charAt(i);
			ch +=4;
			sb.append(ch);
		}
		return sb.toString();

	}

	public static boolean isCyrillicAll( String word ) {

		boolean result = true;

		CharacterIterator it = new StringCharacterIterator(word);
		for (char ch=it.first(); ch != CharacterIterator.DONE; ch=it.next()) {
			if ( !isCyrillicMonglianCharacter( ch ) ) {
				result = false;
				break;
			}
		}

		return result;
	}

	// Upper Case
	@SuppressWarnings("serial")
	private static final Map<Character , Character> ALL_UPPER_MAP = new LinkedHashMap<Character , Character>() {{
		put('А',	null );
		put('Б',	null );
		put('В',	null );
		put('Г',	null );
		put('Д',	null );
		put('Е',	null );
		put('Ё',	null );
		put('Ж',	null );
		put('З',	null );
		put('И',	null );
		put('Й',	null );
		put('К',	null );
		put('Л',	null );
		put('М',	null );
		put('Н',	null );
		put('О',	null );
		put('Ө',	null );
		put('П',	null );
		put('Р',	null );
		put('С',	null );
		put('Т',	null );
		put('У',	null );
		put('Ү',	null );
		put('Ф',	null );
		put('Х',	null );
		put('Ц',	null );
		put('Ч',	null );
		put('Ш',	null );
		put('Щ',	null );
		put('Ъ',	null );
		put('Ы',	null );
		put('Ь',	null );
		put('Э',	null );
		put('Ю',	null );
		put('Я',	null );
	}};

	// Lower case
	@SuppressWarnings("serial")
	private static final Map<Character , Character> ALL_LOWER_MAP = new LinkedHashMap<Character , Character>() {{
		put('а',	null );
		put('б',	null );
		put('в',	null );
		put('г',	null );
		put('д',	null );
		put('е',	null );
		put('ё',	null );
		put('ж',	null );
		put('з',	null );
		put('и',	null );
		put('й',	null );
		put('к',	null );
		put('л',	null );
		put('м',	null );
		put('н',	null );
		put('о',	null );
		put('ө',	null );
		put('п',	null );
		put('р',	null );
		put('с',	null );
		put('т',	null );
		put('у',	null );
		put('ү',	null );
		put('ф',	null );
		put('х',	null );
		put('ц',	null );
		put('ч',	null );
		put('ш',	null );
		put('щ',	null );
		put('ъ',	null );
		put('ы',	null );
		put('ь',	null );
		put('э',	null );
		put('ю',	null );
		put('я',	null );
	}};

	@SuppressWarnings("serial")
	private static final Map<Character , Character> VOWEL_ALL_LOWER_MAP = new LinkedHashMap<Character , Character>() {{
		put('а',	null );
		put('э',	null );
		put('и',	null );
		put('о',	null );
		put('у',	null );
		put('ө',	null );
		put('ү',	null );

		put('я',	null );
		put('е',	null );
		put('ё',	null );
		put('ю',	null );

		put('й',	null );
		put('ы',	null );
	}};

	@SuppressWarnings("serial")
	private static final Map<Character , Character> VOWEL_BASE_LOWER_MAP = new LinkedHashMap<Character , Character>() {{
		put('а',	null );
		put('э',	null );
		put('и',	null );
		put('о',	null );
		put('у',	null );
		put('ө',	null );
		put('ү',	null );
	}};

	@SuppressWarnings("serial")
	private static final Map<Character , Character> VOWEL_EXTEND_LOWER_MAP = new LinkedHashMap<Character , Character>() {{
		put('я',	null );
		put('е',	null );
		put('ё',	null );
		put('ю',	null );

		put('й',	null );
		put('ы',	null );
	}};

	@SuppressWarnings("serial")
	private static final Map<Character , Character> VOWEL_A_LOWER_MAP = new LinkedHashMap<Character , Character>() {{
		put('а',	null );
		put('о',	null );
		put('у',	null );

		put('я',	null );
		put('ё',	null );
		put('ю',	null );
	}};

	@SuppressWarnings("serial")
	private static final Map<Character , Character> VOWEL_E_LOWER_MAP = new LinkedHashMap<Character , Character>() {{
		put('э',	null );
		put('ө',	null );
		put('ү',	null );

		put('е',	null );
		put('ю',	null );
	}};

	@SuppressWarnings("serial")
	private static final Map<Character , Character> VOWEL_I_LOWER_MAP = new LinkedHashMap<Character , Character>() {{
		put('и',	null );
		put('й',	null );
	}};

	@SuppressWarnings("serial")
	private static final Map<Character , Character> VOWEL_Y_LOWER_MAP = new LinkedHashMap<Character , Character>() {{
		put('я',	null );
		put('е',	null );
		put('ё',	null );
		put('ю',	null );
	}};

	@SuppressWarnings("serial")
	private static final Map<String , String> VOWEL_LONG_LOWER_MAP = new LinkedHashMap<String , String>() {{
		put("аа",	null );
		put("ээ",	null );
		put("оо",	null );
		put("уу",	null );
		put("өө",	null );
		put("үү",	null );

		put("яа",	null );
		put("яу",	null );
		put("еэ",	null );
		put("еү",	null );
		put("еө",	null );
		put("ёо",	null );
		put("ёу",	null );
		put("юу",	null );
		put("юү",	null );

		put("иа",	null );
		put("ио",	null );
		put("иу",	null );

		put("ы",	null );
		put("ий",	null );
	}};

	@SuppressWarnings("serial")
	private static final Map<String , String> VOWEL_DOUBLE_LOWER_MAP = new LinkedHashMap<String , String>() {{
		put("ай",	null );
		put("эй",	null );
		put("ой",	null );
		put("уй",	null );
		put("үй",	null );
		put("яй",	null );
		put("ёй",	null );
		put("юй",	null );

		put("уа",	null );
		put("ау",	null );
	}};

	// Монгол баавар
	@SuppressWarnings("serial")
	private static final Map<Character , Character> CONSONANT_ALL_MAP = new LinkedHashMap<Character , Character>() {{
		put('м',	null );
		put('н',	null );
		put('г',	null );
		put('л',	null );
		put('б',	null );
		put('в',	null );
		put('р',	null );

		put('д',	null );
		put('т',	null );
		put('ж',	null );
		put('з',	null );
		put('с',	null );
		put('ш',	null );
		put('ц',	null );
		put('ч',	null );
		put('х',	null );

		put('п',	null );
		put('к',	null );
		put('ф',	null );
		put('щ',	null );
	}};

	@SuppressWarnings("serial")
	private static final Map<Character , Character> CONSONANT_WITH_VOWEL_MAP = new LinkedHashMap<Character , Character>() {{
		put('м',	null );
		put('н',	null );
		put('г',	null );
		put('л',	null );
		put('б',	null );
		put('в',	null );
		put('р',	null );
	}};

	@SuppressWarnings("serial")
	private static final Map<Character , Character> CONSONANT_NOT_STABLE_MAP = new LinkedHashMap<Character , Character>() {{
		put('д',	null );
		put('т',	null );
		put('ж',	null );
		put('з',	null );
		put('с',	null );
		put('ш',	null );
		put('ц',	null );
		put('ч',	null );
		put('х',	null );
	}};

	@SuppressWarnings("serial")
	private static final Map<Character , Character> CONSONANT_SPECIAL_MAP = new LinkedHashMap<Character , Character>() {{
		put('п',	null );
		put('к',	null );
		put('ф',	null );
		put('щ',	null );
	}};

}
