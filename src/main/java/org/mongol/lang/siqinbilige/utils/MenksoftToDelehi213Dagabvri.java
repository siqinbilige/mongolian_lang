package org.mongol.lang.siqinbilige.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MenksoftToDelehi213Dagabvri {

	public static final String DAGABVRI_SEPARATOR = String.valueOf(MenksoftToDelehi213.NNBSP);

	public static final String VOWEL_A = "\u1820";
	public static final String VOWEL_E = "\u1821";

	public static final String NAR		= "ᠨᠠᠷ";
	public static final String NER		= "ᠨᠡᠷ";
	public static final String NVGVD	= "ᠨᠤᠭᠤᠳ";
	public static final String NUGUD	= "ᠨᠦᠭᠦᠳ";
	public static final String VD		= "ᠤᠳ";
	public static final String UD		= "ᠦᠳ";
	public static final String VN		= "ᠤᠨ";
	public static final String UN		= "ᠦᠨ";
	public static final String V		= "ᠤ";
	public static final String U		= "ᠦ";
	public static final String VV		= "ᠤᠤ";
	public static final String UU		= "ᠦᠦ";
	public static final String DA		= "ᠳᠠ";
	public static final String DE		= "ᠳᠡ";
	public static final String DAHI		= "ᠳᠠᠬᠢ";
	public static final String DEHI		= "ᠳᠡᠬᠢ";
	public static final String DAGAN	= "ᠳᠠᠭᠠᠨ";
	public static final String DV_BAN	= "ᠳᠤ ᠪᠠᠨ";
	public static final String DEGEN	= "ᠳᠡᠭᠡᠨ";
	public static final String DU_BEN	= "ᠳᠦ ᠪᠡᠨ";
	public static final String DV		= "ᠳᠤ";
	public static final String DU		= "ᠳᠦ";
	public static final String DVNI		= "ᠳᠤᠨᠢ";
	public static final String DV_NI	= "ᠳᠤ ᠨᠢ";
	public static final String DUNI		= "ᠳᠦᠨᠢ";
	public static final String DU_NI	= "ᠳᠦ ᠨᠢ";
	public static final String DVR		= "ᠳᠤᠷ";
	public static final String DUR		= "ᠳᠦᠷ";
	public static final String TAHI		= "ᠲᠠᠬᠢ";
	public static final String TEHI		= "ᠲᠡᠬᠢ";
	public static final String TAGAN	= "ᠲᠠᠭᠠᠨ";
	public static final String TV_BAN	= "ᠲᠤ ᠪᠠᠨ";
	public static final String TEGEN	= "ᠲᠡᠭᠡᠨ";
	public static final String TU_BEN	= "ᠲᠦ ᠪᠡᠨ";
	public static final String TV		= "ᠲᠤ";
	public static final String TU		= "ᠲᠦ";
	public static final String TVNI		= "ᠲᠤᠨᠢ";
	public static final String TV_NI	= "ᠲᠤ ᠨᠢ";
	public static final String TUNI		= "ᠲᠦᠨᠢ";
	public static final String TU_NI	= "ᠲᠦ ᠨᠢ";
	public static final String TVR		= "ᠲᠤᠷ";
	public static final String TUR		= "ᠲᠦᠷ";
	public static final String I		= "ᠢ";
	public static final String YI		= "ᠶᠢ";
	public static final String II		= "ᠢᠢ";
	public static final String AQA		= "ᠠᠴᠠ";
	public static final String EQE		= "ᠡᠴᠡ";
	public static final String BAR		= "ᠪᠠᠷ";
	public static final String BER		= "ᠪᠡᠷ";
	public static final String BAN		= "ᠪᠠᠨ";
	public static final String BEN		= "ᠪᠡᠨ";
	public static final String IYAN		= "ᠢᠶᠠᠨ";
	public static final String IYEN		= "ᠢᠶᠡᠨ";
	public static final String IYAR		= "ᠢᠶᠠᠷ";
	public static final String IYER		= "ᠢᠶᠡᠷ";
	public static final String YIAN		= "ᠶᠢᠠᠨ";
	public static final String YIEN		= "ᠶᠢᠡᠨ";
	public static final String YIAR		= "ᠶᠢᠠᠷ";
	public static final String YIER		= "ᠶᠢᠡᠷ";
	public static final String TAI		= "ᠲᠠᠢ";
	public static final String TEI		= "ᠲᠡᠢ";
	public static final String LVGA		= "ᠯᠤᠭ᠎ᠠ";
	public static final String LUGE		= "ᠯᠦᠭᠡ";
	public static final String YIN		= "ᠶᠢᠨ";
	public static final String IIN		= "ᠢᠢᠨ";
	public static final String MINI		= "ᠮᠢᠨᠢ";
	public static final String CINI		= "ᠴᠢᠨᠢ";
	public static final String NI		= "ᠨᠢ";
	public static final String UGEI		= "ᠦᠭᠡᠢ";
	public static final String SIGA		= "ᠰᠢᠭ᠋";
	public static final String SIGE		= "ᠰᠢᠭ";
	public static final String DAG		= "ᠳᠠᠭ";
	public static final String DEG		= "ᠳᠡᠭ";
	public static final String LA		= "ᠯᠠ";
	public static final String LE		= "ᠯᠡ";
	public static final String SAN		= "ᠰᠠᠨ";
	public static final String SEN		= "ᠰᠡᠨ";

	public static final String [] DAGABVRI = {
		AQA,
		BAN,
		BAR,
		BEN,
		BER,
		CINI,
		DA,
		DAG,
		DAGAN,
		DAHI,
		DE,
		DEG,
		DEGEN,
		DEHI,
		DU,
		DU_BEN,
		DU_NI,
		DUNI,
		DUR,
		DV,
		DV_BAN,
		DV_NI,
		DVNI,
		DVR,
		EQE,
		I,
		II,
		IIN,
		IYAN,
		IYAR,
		IYEN,
		IYER,
		LA,
		LE,
		LUGE,
		LVGA,
		MINI,
		NAR,
		NER,
		NI,
		NUGUD,
		NVGVD,
		SAN,
		SEN,
		SIGA,
		SIGE,
		TAGAN,
		TAHI,
		TAI,
		TEGEN,
		TEHI,
		TEI,
		TU,
		TU_BEN,
		TU_NI,
		TUNI,
		TUR,
		TV,
		TV_BAN,
		TV_NI,
		TVNI,
		TVR,
		U,
		UD,
		UGEI,
		UN,
		UU,
		V,
		VD,
		VN,
		VV,
		YI,
		YIAN,
		YIAR,
		YIEN,
		YIER,
		YIN
	};

	public static Map<String,String> getDagabvriMap() {
		Map<String,String> map = new HashMap<String,String>();
		for (int i = 0; i < DAGABVRI.length; i++) {
			map.put(DAGABVRI[i], null);
		}
		return map;
	}

	public static String [] splitWithDagabvri( String wordWithDagabvri ) {
		List<String> wordList = new ArrayList<String>();
		String [] wordNNBSPs = wordWithDagabvri.trim().split( DAGABVRI_SEPARATOR );
		for (int i = 0; i < wordNNBSPs.length; i++) {
			wordList.add( wordNNBSPs[i] );
		}

		return wordList.toArray(new String[0]);
	}

	public static String correctDagabvri( String wordWithDagabvri ) {

		if ( wordWithDagabvri == null  ) {
			return wordWithDagabvri;
		}

		String [] words = splitWithDagabvri(wordWithDagabvri);
		if ( words == null || words.length < 2 || words[0].trim().length() <= 0) {
			return wordWithDagabvri;
		}

		boolean masculine = MenksoftToDelehi213.isMasculine(words[0]);
		for (int i = 1; i < words.length; i++) {
			boolean lastCharVowel	= false;
			boolean lastCharN		= false;
			boolean lastCharBGRSD	= false;
			String lastChar = words[i-1];
			
			if ( lastChar.length() > 1 ) {
				while ( (lastChar.length() > 1) && ("\u180A".equals(lastChar.substring(lastChar.length()-1, lastChar.length())) ||
						"\u180B".equals(lastChar.substring(lastChar.length()-1, lastChar.length())) ||
						"\u180C".equals(lastChar.substring(lastChar.length()-1, lastChar.length())) ||
						"\u180D".equals(lastChar.substring(lastChar.length()-1, lastChar.length())) ||
						"\u180E".equals(lastChar.substring(lastChar.length()-1, lastChar.length())))
						) {
					lastChar = lastChar.substring(0, lastChar.length()-1);
				}
				lastChar = lastChar.substring(lastChar.length()-1, lastChar.length());
			}
			if (	lastChar.equals( "\u1820" ) ||
					lastChar.equals( "\u1821" ) ||
					lastChar.equals( "\u1822" ) ||
					lastChar.equals( "\u1823" ) ||
					lastChar.equals( "\u1824" ) ||
					lastChar.equals( "\u1825" ) ||
					lastChar.equals( "\u1826" ) ||
					lastChar.equals( "\u1827" ) ) {
				lastCharVowel = true;
			} else if ( lastChar.equals( "\u1828" ) ) {
				lastCharN = true;
			} else if ( lastChar.equals( "\u182A" ) ||
				lastChar.equals( "\u182D" ) ||
				lastChar.equals( "\u1830" ) ||
				lastChar.equals( "\u1833" ) ||
				lastChar.equals( "\u1837" ) ||
				lastChar.equals( "\u182B" ) ||
				lastChar.equals( "\u1831" ) ||
				lastChar.equals( "\u1832" ) ||
				lastChar.equals( "\u1834" ) ||
				lastChar.equals( "\u1839" ) ||
				lastChar.equals( "\u183A" ) ||
				lastChar.equals( "\u183B" ) ||
				lastChar.equals( "\u183C" ) ||
				lastChar.equals( "\u183D" ) ) {
				lastCharBGRSD = true;
			}

			if ( NAR.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = NER;
				}
			} else if (	NER.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = NAR;
				}
			} else if (	NVGVD.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel || lastCharN ) {
						words[i] = NUGUD;
					} else {
						words[i] = UD;
					}
				} else {
					if ( lastCharVowel || lastCharN ) {
					} else {
						words[i] = VD;
					}
				}
			} else if ( NUGUD.equals( words[i] ) ) {
				if ( masculine ) {
					if ( lastCharVowel || lastCharN ) {
						words[i] = NVGVD;
					} else {
						words[i] = VD;
					}
				} else {
					if ( lastCharVowel || lastCharN ) {
					} else {
						words[i] = UD;
					}
				}
			} else if ( VD.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel || lastCharN ) {
						words[i] = NUGUD;
					} else {
						words[i] = UD;
					}
				} else {
					if ( lastCharVowel || lastCharN ) {
						words[i] = NVGVD;
					}
				}
			} else if ( UD.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel || lastCharN ) {
						words[i] = NUGUD;
					}
				} else {
					if ( lastCharVowel || lastCharN ) {
						words[i] = NVGVD;
					} else {
						words[i] = VD;
					}
				}
			} else if ( IIN.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel ) {
						words[i] = YIN;
					} else if( lastCharN ) {
						words[i] = U;
					} else {
						words[i] = UN;
					}
				} else {
					if ( lastCharVowel ) {
						words[i] = YIN;
					} else if( lastCharN ) {
						words[i] = V;
					} else {
						words[i] = VN;
					}
				}
			} else if ( YIN.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel ) {
					} else if( lastCharN ) {
						words[i] = U;
					} else {
						words[i] = UN;
					}
				} else {
					if ( lastCharVowel ) {
					} else if( lastCharN ) {
						words[i] = V;
					} else {
						words[i] = VN;
					}
				}
			} else if ( VN.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel ) {
						words[i] = YIN;
					} else if( lastCharN ) {
						words[i] = U;
					} else {
						words[i] = UN;
					}
				} else {
					if ( lastCharVowel ) {
						words[i] = YIN;
					} else if( lastCharN ) {
						words[i] = V;
					}
				}
			} else if ( UN.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel ) {
						words[i] = YIN;
					} else if( lastCharN ) {
						words[i] = U;
					}
				} else {
					if ( lastCharVowel ) {
						words[i] = YIN;
					} else if( lastCharN ) {
						words[i] = V;
					} else {
						words[i] = VN;
					}
				}
			} else if ( V.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel ) {
						words[i] = YIN;
					} else if( lastCharN ) {
						words[i] = U;
					} else {
						words[i] = UN;
					}
				} else {
					if ( lastCharVowel ) {
						words[i] = YIN;
					} else if( lastCharN ) {
					} else {
						words[i] = VN;
					}
				}
			} else if ( U.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel ) {
						words[i] = YIN;
					} else if( lastCharN ) {
					} else {
						words[i] = UN;
					}
				} else {
					if ( lastCharVowel ) {
						words[i] = YIN;
					} else if( lastCharN ) {
						words[i] = V;
					} else {
						words[i] = VN;
					}
				}
			} else if ( VV.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = UU;
				}
			} else if ( UU.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = VV;
				}
			} else if ( DA.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = DE;
				}
			} else if ( DE.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = DA;
				}
			} else if ( DAHI.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TEHI;
					} else {
						words[i] = DEHI;
					}
				} else {
					if ( lastCharBGRSD ) {
						words[i] = TAHI;
					}
				}
			} else if ( DEHI.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TEHI;
					}
				} else {
					if ( lastCharBGRSD ) {
						words[i] = TAHI;
					} else {
						words[i] = DAHI;
					}
				}
			} else if ( TAHI.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TEHI;
					} else {
						words[i] = DEHI;
					}
				} else {
					if ( lastCharBGRSD ) {
					} else {
						words[i] = DAHI;
					}
				}
			} else if ( TEHI.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
					} else {
						words[i] = DEHI;
					}
				} else {
					if ( lastCharBGRSD ) {
						words[i] = TAHI;
					} else {
						words[i] = DAHI;
					}
				}
			} else if ( DAGAN.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TEGEN;
					} else {
						words[i] = DEGEN;
					}
				} else {
					if ( lastCharBGRSD ) {
						words[i] = TAGAN;
					}
				}
			} else if ( DEGEN.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TEGEN;
					}
				} else {
					if ( lastCharBGRSD ) {
						words[i] = TAGAN;
					} else {
						words[i] = DAGAN;
					}
				}
			} else if ( TAGAN.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TEGEN;
					} else {
						words[i] = DEGEN;
					}
				} else {
					if ( lastCharBGRSD ) {
					} else {
						words[i] = DAGAN;
					}
				}
			} else if ( TEGEN.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
					} else {
						words[i] = DEGEN;
					}
				} else {
					if ( lastCharBGRSD ) {
						words[i] = TAGAN;
					} else {
						words[i] = DAGAN;
					}
				}
			} else if ( DV.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TU;
					} else {
						words[i] = DU;
					}
				} else {
					if ( lastCharBGRSD ) {
						words[i] = TV;
					}
				}
			} else if ( DU.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TU;
					}
				} else {
					if ( lastCharBGRSD ) {
						words[i] = TV;
					} else {
						words[i] = DV;
					}
				}
			} else if ( TV.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TU;
					} else {
						words[i] = DU;
					}
				} else {
					if ( lastCharBGRSD ) {
					} else {
						words[i] = DV;
					}
				}
			} else if ( TU.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
					} else {
						words[i] = DU;
					}
				} else {
					if ( lastCharBGRSD ) {
						words[i] = TV;
					} else {
						words[i] = DV;
					}
				}
			} else if ( DVNI.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TUNI;
					} else {
						words[i] = DUNI;
					}
				} else {
					if ( lastCharBGRSD ) {
						words[i] = TVNI;
					}
				}
			} else if ( DUNI.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TUNI;
					}
				} else {
					if ( lastCharBGRSD ) {
						words[i] = TVNI;
					} else {
						words[i] = DVNI;
					}
				}
			} else if ( TVNI.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TUNI;
					} else {
						words[i] = DUNI;
					}
				} else {
					if ( lastCharBGRSD ) {
					} else {
						words[i] = DVNI;
					}
				}
			} else if ( TUNI.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
					} else {
						words[i] = DUNI;
					}
				} else {
					if ( lastCharBGRSD ) {
						words[i] = TVNI;
					} else {
						words[i] = DVNI;
					}
				}
			} else if ( DVR.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TUR;
					} else {
						words[i] = DUR;
					}
				} else {
					if ( lastCharBGRSD ) {
						words[i] = TVR;
					}
				}
			} else if ( DUR.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TUR;
					}
				} else {
					if ( lastCharBGRSD ) {
						words[i] = TVR;
					} else {
						words[i] = DVR;
					}
				}
			} else if ( TVR.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TUR;
					} else {
						words[i] = DUR;
					}
				} else {
					if ( lastCharBGRSD ) {
					} else {
						words[i] = DVR;
					}
				}
			} else if ( TUR.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
					} else {
						words[i] = DUR;
					}
				} else {
					if ( lastCharBGRSD ) {
						words[i] = TVR;
					} else {
						words[i] = DVR;
					}
				}
			} else if ( I.equals( words[i] ) ) {
				if ( lastCharVowel ) {
					words[i] = YI;
				}
			} else if ( II.equals( words[i] ) ) {
				if ( lastCharVowel ) {
					words[i] = YI;
				} else {
					words[i] = I;
				}
			} else if ( YI.equals( words[i] ) ) {
				if ( !lastCharVowel ) {
					words[i] = I;
				}
			} else if ( AQA.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = EQE;
				}
			} else if ( EQE.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = AQA;
				}
			} else if ( BAN.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel ) {
						words[i] = BEN;
					} else {
						words[i] = IYEN;
					}
				} else {
					if ( lastCharVowel ) {
					} else {
						words[i] = IYAN;
					}
				}
			} else if ( BEN.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel ) {
					} else {
						words[i] = IYEN;
					}
				} else {
					if ( lastCharVowel ) {
						words[i] = BAN;
					} else {
						words[i] = IYAN;
					}
				}
			} else if ( IYAN.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel ) {
						words[i] = BEN;
					} else {
						words[i] = IYEN;
					}
				} else {
					if ( lastCharVowel ) {
						words[i] = BAN;
					}
				}
			} else if ( YIAN.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel ) {
						words[i] = BEN;
					} else {
						words[i] = IYEN;
					}
				} else {
					if ( lastCharVowel ) {
						words[i] = BAN;
					} else {
						words[i] = IYAN;
					}
				}
			} else if ( IYEN.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel ) {
						words[i] = BEN;
					}
				} else {
					if ( lastCharVowel ) {
						words[i] = BAN;
					} else {
						words[i] = IYAN;
					}
				}
			} else if ( YIEN.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel ) {
						words[i] = BEN;
					} else {
						words[i] = IYEN;
					}
				} else {
					if ( lastCharVowel ) {
						words[i] = BAN;
					} else {
						words[i] = IYAN;
					}
				}
			} else if ( BAR.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel ) {
						words[i] = BER;
					} else {
						words[i] = IYER;
					}
				} else {
					if ( lastCharVowel ) {
					} else {
						words[i] = IYAR;
					}
				}
			} else if ( BER.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel ) {
					} else {
						words[i] = IYER;
					}
				} else {
					if ( lastCharVowel ) {
						words[i] = BAR;
					} else {
						words[i] = IYAR;
					}
				}
			} else if ( IYAR.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel ) {
						words[i] = BER;
					} else {
						words[i] = IYER;
					}
				} else {
					if ( lastCharVowel ) {
						words[i] = BAR;
					}
				}
			} else if ( YIAR.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel ) {
						words[i] = BER;
					} else {
						words[i] = IYER;
					}
				} else {
					if ( lastCharVowel ) {
						words[i] = BAR;
					} else {
						words[i] = IYAR;
					}
				}
			} else if ( IYER.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel ) {
						words[i] = BER;
					}
				} else {
					if ( lastCharVowel ) {
						words[i] = BAR;
					} else {
						words[i] = IYAR;
					}
				}
			} else if ( YIER.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharVowel ) {
						words[i] = BER;
					} else {
						words[i] = IYER;
					}
				} else {
					if ( lastCharVowel ) {
						words[i] = BAR;
					} else {
						words[i] = IYAR;
					}
				}
			} else if ( TAI.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = TEI;
				}
			} else if ( TEI.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = TAI;
				}
			} else if ( LVGA.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = LUGE;
				}
			} else if ( LUGE.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = LVGA;
				}
			} else if ( MINI.equals( words[i] ) ) {
			} else if ( CINI.equals( words[i] ) ) {
			} else if ( NI.equals( words[i] ) ) {
			} else if ( UGEI.equals( words[i] ) ) {
			} else if ( SIGA.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = SIGE;
				}
			} else if ( SIGE.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = SIGA;
				}
			} else if ( DAG.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = DEG;
				}
			} else if ( DEG.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = DAG;
				}
			} else if ( LA.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = LE;
				}
			} else if ( LE.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = LA;
				}
			} else if ( SAN.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = SEN;
				}
			} else if ( SEN.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = SAN;
				}
			}
		}

		StringBuilder sb = new StringBuilder();
		if( words[0].length() > 0 ) {
			sb.append( words[0] );
		} else {
			sb.append( DAGABVRI_SEPARATOR );
		}
		for (int i = 1; i < words.length; i++) {
//			if( DAGAN.equals(words[i]) ) {
//				words[i] = DV_BAN;
//			} else if( DEGEN.equals(words[i]) ) {
//				words[i] = DU_BEN;
//			} else if( TAGAN.equals(words[i]) ) {
//				words[i] = TV_BAN;
//			} else if( TEGEN.equals(words[i]) ) {
//				words[i] = TU_BEN;
//			} else if( DVNI.equals(words[i]) ) {
//				words[i] = DV_NI;
//			} else if( DUNI.equals(words[i]) ) {
//				words[i] = DU_NI;
//			} else if( TVNI.equals(words[i]) ) {
//				words[i] = TV_NI;
//			} else if( TUNI.equals(words[i]) ) {
//				words[i] = TU_NI;
//			}
			sb.append( DAGABVRI_SEPARATOR + words[i] );
		}

		return sb.toString();

	}
}
