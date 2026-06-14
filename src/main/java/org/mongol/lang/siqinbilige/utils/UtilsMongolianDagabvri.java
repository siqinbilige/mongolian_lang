package org.mongol.lang.siqinbilige.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UtilsMongolianDagabvri {

	public static final String DAGABVRI_SEPARATOR_NNBSP = String.valueOf(UtilsMongolian.NNBSP);
	public static final String DAGABVRI_SEPARATOR_MVS = String.valueOf(UtilsMongolian.MVS);

	public static final String VOWEL_A = "\u1820";
	public static final String VOWEL_E = "\u1821";

	public static final String NAR		= "ᠨᠠᠷ";
	public static final String NER		= "ᠨᠡᠷ";

	public static final String NVGVD	= "ᠨᠤᠭᠤᠳ";
	public static final String NUGUD	= "ᠨᠦᠭᠦᠳ";
	public static final String NU_GUD	= "ᠨᠦ᠍ᠭᠦᠳ";
	public static final String VD		= "ᠤᠳ";
	public static final String V_D		= "ᠤ᠋ᠳ";
	public static final String UD		= "ᠦᠳ";
	public static final String U_D		= "ᠦ᠋ᠳ";

	public static final String YIN		= "ᠶᠢᠨ";
	public static final String Y_IN		= "ᠶ᠋ᠢᠨ";
	public static final String VN		= "ᠤᠨ";
	public static final String V_N		= "ᠤ᠋ᠨ";
	public static final String UN		= "ᠦᠨ";
	public static final String U_N		= "ᠦ᠋ᠨ";
	public static final String V		= "ᠤ";
	public static final String V_		= "ᠤ᠋";
	public static final String U		= "ᠦ";
	public static final String U_		= "ᠦ᠌";

	public static final String DV		= "ᠳᠤ";
	public static final String DU		= "ᠳᠦ";
	public static final String D_V		= "ᠳ᠋ᠤ";
	public static final String D_U		= "ᠳ᠋ᠦ";
	public static final String TV		= "ᠲᠤ";
	public static final String TU		= "ᠲᠦ";

	public static final String DAGAN	= "ᠳᠠᠭᠠᠨ";
	public static final String D_AGAN	= "ᠳ᠋ᠠᠭᠠᠨ";
	public static final String DEGEN	= "ᠳᠡᠭᠡᠨ";
	public static final String D_EGEN	= "ᠳ᠋ᠡᠭᠡᠨ";
	public static final String TAGAN	= "ᠲᠠᠭᠠᠨ";
	public static final String TEGEN	= "ᠲᠡᠭᠡᠨ";

	public static final String DVNI		= "ᠳᠤᠨᠢ";
	public static final String D_VNI	= "ᠳ᠋ᠤᠨᠢ";
	public static final String DUNI		= "ᠳᠦᠨᠢ";
	public static final String D_UNI	= "ᠳ᠋ᠦᠨᠢ";
	public static final String TVNI		= "ᠲᠤᠨᠢ";
	public static final String TUNI		= "ᠲᠦᠨᠢ";
	public static final String TU__NI	= "ᠲᠦ᠍ᠨᠢ";

	public static final String DVR		= "ᠳᠤᠷ";
	public static final String D_VR		= "ᠳ᠋ᠤᠷ";
	public static final String DUR		= "ᠳᠦᠷ";
	public static final String D_UR		= "ᠳ᠋ᠦᠷ";
	public static final String TVR		= "ᠲᠤᠷ";
	public static final String TUR		= "ᠲᠦᠷ";
	public static final String TU_R		= "ᠲᠦ᠍ᠷ";

	public static final String DV_BAN	= "ᠳᠤ᠎᠎ᠪᠠᠨ";
	public static final String DU_BEN	= "ᠳᠦ᠎᠎ᠪᠡᠨ";
	public static final String TV_BAN	= "ᠲᠤ᠎᠎ᠪᠠᠨ";
	public static final String TU_BEN	= "ᠲᠦ᠎᠎ᠪᠡᠨ";

	public static final String DV_NI	= "ᠳᠤ᠎᠎ᠨᠢ";
	public static final String DU_NI	= "ᠳᠦ᠎᠎ᠨᠢ";
	public static final String TV_NI	= "ᠲᠤ᠎᠎ᠨᠢ";
	public static final String TU_NI	= "ᠲᠦ᠎᠎ᠨᠢ";

	public static final String I		= "ᠢ";
	public static final String I_		= "ᠢ᠋";
	public static final String YI		= "ᠶᠢ";
	public static final String Y_I		= "ᠶ᠋ᠢ";

	public static final String AQA		= "ᠠᠴᠠ";
	public static final String EQE		= "ᠡᠴᠡ";

	public static final String BAR		= "ᠪᠠᠷ";
	public static final String BER		= "ᠪᠡᠷ";
	public static final String IYAR		= "ᠢᠶᠠᠷ";
	public static final String I_Y_AR	= "ᠢ᠋ᠶ᠋ᠠᠷ";
	public static final String IYER		= "ᠢᠶᠡᠷ";
	public static final String I_Y_ER	= "ᠢ᠋ᠶ᠋ᠡᠷ";
	
	public static final String TAI		= "ᠲᠠᠢ";
	public static final String TEI		= "ᠲᠡᠢ";
	
	public static final String LVGA		= "ᠯᠤᠭ᠎ᠠ";
	public static final String LUGE		= "ᠯᠦᠭᠡ";
	public static final String LU_GE	= "ᠯᠦ᠍ᠭᠡ";

	public static final String BAN		= "ᠪᠠᠨ";
	public static final String BEN		= "ᠪᠡᠨ";
	public static final String IYAN		= "ᠢᠶᠠᠨ";
	public static final String I_Y_AN	= "ᠢ᠋ᠶ᠋ᠠᠨ";
	public static final String IYEN		= "ᠢᠶᠡᠨ";
	public static final String I_Y_EN	= "ᠢ᠋ᠶ᠋ᠡᠨ";
	
	public static final String MINI		= "ᠮᠢᠨᠢ";
	public static final String CINI		= "ᠴᠢᠨᠢ";
	public static final String NI		= "ᠨᠢ";

	public static final String VV		= "ᠤᠤ";
	public static final String V_V		= "ᠤ᠋ᠤ";
	public static final String UU		= "ᠦᠦ";
	public static final String U_U		= "ᠦ᠋ᠦ";

	public static final String DA		= "ᠳᠠ";
	public static final String D_A		= "ᠳ᠋ᠠ";
	public static final String DE		= "ᠳᠡ";
	public static final String D_E		= "ᠳ᠋ᠡ";

	public static final String DAHI		= "ᠳᠠᠬᠢ";
	public static final String D_AHI	= "ᠳ᠋ᠠᠬᠢ";
	public static final String DEHI		= "ᠳᠡᠬᠢ";
	public static final String D_EHI	= "ᠳ᠋ᠡᠬᠢ";
	public static final String TAHI		= "ᠲᠠᠬᠢ";
	public static final String TEHI		= "ᠲᠡᠬᠢ";

	public static final String CV		= "ᠴᠤ";
	public static final String C_V		= "ᠴᠤ᠌";
	public static final String CU		= "ᠴᠦ";
	public static final String C_U		= "ᠴᠦ᠍";

	public static final String DAG		= "ᠳᠠᠭ";
	public static final String D_AG		= "ᠳ᠋ᠠᠭ";
	public static final String DEG		= "ᠳᠡᠭ";
	public static final String D_EG		= "ᠳ᠋ᠡᠭ";

	public static final String LA		= "ᠯᠠ";
	public static final String LE		= "ᠯᠡ";

	public static final String SAN		= "ᠰᠠᠨ";
	public static final String SEN		= "ᠰᠡᠨ";

	public static final String YVM		= "ᠶᠤᠮ";
	public static final String YUM		= "ᠶᠦᠮ";
	public static final String YU_M		= "ᠶᠦ᠍ᠮ";

	public static final String YVMSAN	= "ᠶᠤᠮᠰᠠᠨ";
	public static final String YUMSEN	= "ᠶᠦᠮᠰᠡᠨ";
	public static final String YU_MSEN	= "ᠶᠦ᠍ᠮᠰᠡᠨ";

	public static final String UGEI		= "ᠦᠭᠡᠢ";
	
	public static final String HU		= "ᠬᠦ";

	public static final String []DAGABVRI = {
		NAR, NER,
		NVGVD, NUGUD, VD, UD,
		YIN, VN, UN, V, U,
		DV, DU, TV, TU,
		DAGAN, DEGEN, TAGAN, TEGEN,
		DVNI, DUNI, TVNI, TUNI,
		DVR, DUR, TVR, TUR,
		DV_BAN, DU_BEN, TV_BAN, TU_BEN,
		DV_NI, DU_NI, TV_NI, TU_NI,
		I, YI,
		AQA, EQE,
		BAR, BER, IYAR, IYER,
		TAI, TEI,
		LVGA, LUGE,
		BAN, BEN, IYAN, IYEN,
		MINI, CINI, NI,
		VV, UU,
		DA, DE,
		DAHI, DEHI, TAHI, TEHI,
		CV, CU,
		DAG, DEG,
		LA, LE,
		SAN, SEN,
		YVM, YUM,
		YVMSAN, YUMSEN,
		UGEI,
		HU
	};

    public static Map<String,String> map = new HashMap<String,String>();

	public static Map<String,String> getDagabvriMap() {
		if( map.size() <= 0 ) {
			for (int i = 0; i < DAGABVRI.length; i++) {
				map.put(DAGABVRI[i], null);
			}
		}
		return map;
	}

	public static String [] splitWithDagabvri( String wordWithDagabvri ) {
		List<String> wordList = new ArrayList<String>();
		String [] wordMVSs = wordWithDagabvri.split( DAGABVRI_SEPARATOR_MVS );
		int lastIndex = wordMVSs.length -1;
		for (int j = 0; j <= lastIndex; j++) {
			if(  j<lastIndex && ( VOWEL_A.equals(wordMVSs[j+1]) || VOWEL_E.equals(wordMVSs[j+1]) ) ) {
				wordList.add( wordMVSs[j]  + DAGABVRI_SEPARATOR_MVS + wordMVSs[j+1] );
				j++;
			} else {
				wordList.add( wordMVSs[j] );
			}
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

		boolean masculine = UtilsMongolian.isMasculine(words[0]);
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
				} else {
					words[i] = NAR;
				}
			} else if (	NER.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = NAR;
				} else {
					words[i] = NER;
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
						words[i] = NVGVD;
					} else {
						words[i] = VD;
					}
				}
			} else if ( NUGUD.equals( words[i] ) || NU_GUD.equals(words[i])) {
				if ( masculine ) {
					if ( lastCharVowel || lastCharN ) {
						words[i] = NVGVD;
					} else {
						words[i] = VD;
					}
				} else {
					if ( lastCharVowel || lastCharN ) {
						words[i] = NUGUD;
					} else {
						words[i] = UD;
					}
				}
			} else if ( VD.equals( words[i] ) || V_D.equals(words[i]) ) {
				if ( !masculine ) {
					if ( lastCharVowel || lastCharN ) {
						words[i] = NUGUD;
					} else {
						words[i] = UD;
					}
				} else {
					if ( lastCharVowel || lastCharN ) {
						words[i] = NVGVD;
					} else {
						words[i] = VD;
					}
				}
			} else if ( UD.equals( words[i] ) || U_D.equals( words[i] )) {
				if ( !masculine ) {
					if ( lastCharVowel || lastCharN ) {
						words[i] = NUGUD;
					} else {
						words[i] = UD;
					}
				} else {
					if ( lastCharVowel || lastCharN ) {
						words[i] = NVGVD;
					} else {
						words[i] = VD;
					}
				}
			} else if ( YIN.equals( words[i] ) || Y_IN.equals( words[i] ) ) {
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
			} else if ( VN.equals( words[i] ) || V_N.equals( words[i] ) ) {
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
			} else if ( UN.equals( words[i] ) || U_N.equals( words[i] ) ) {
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
			} else if ( V.equals( words[i] ) || V_.equals( words[i] ) ) {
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
			} else if ( U.equals( words[i] ) | U_.equals( words[i] ) ) {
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
			} else if ( VV.equals( words[i] ) || V_V.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = UU;
				} else {
					
					words[i] = VV;
				}
			} else if ( UU.equals( words[i] ) || U_U.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = VV;
				} else {
					words[i] = UU;
				}
			} else if ( CV.equals( words[i] ) || C_V.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = CU;
				} else {
					words[i] = CV;
				}
			} else if ( CU.equals( words[i] ) || C_U.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = CV;
				} else {
					words[i] = CU;
				}
			} else if ( DA.equals( words[i] ) || D_A.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = DE;
				} else {
					words[i] = DA;
				}
			} else if ( DE.equals( words[i] ) || D_E.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = DA;
				} else {
					words[i] = DE;
				}
			} else if ( DAHI.equals( words[i] ) || D_AHI.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TEHI;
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
			} else if ( DEHI.equals( words[i] ) || D_EHI.equals( words[i] )) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TEHI;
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
			} else if ( TAHI.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TEHI;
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
			} else if ( TEHI.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TEHI;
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
			} else if ( DAGAN.equals( words[i] ) || D_AGAN.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TEGEN;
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
			} else if ( DEGEN.equals( words[i] ) || D_EGEN.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TEGEN;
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
			} else if ( TAGAN.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TEGEN;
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
			} else if ( TEGEN.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TEGEN;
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
			} else if ( DV.equals( words[i] ) || D_V.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TU;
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
			} else if ( DU.equals( words[i] ) || D_U.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TU;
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
			} else if ( TV.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TU;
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
			} else if ( TU.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TU;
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
			} else if ( DVNI.equals( words[i] ) || D_VNI.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TUNI;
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
			} else if ( DUNI.equals( words[i] ) || D_UNI.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TUNI;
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
			} else if ( TVNI.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TUNI;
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
			} else if ( TUNI.equals( words[i] ) || TU__NI.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TUNI;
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
			} else if ( DVR.equals( words[i] ) || D_VR.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TUR;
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
			} else if ( DUR.equals( words[i] ) || D_UR.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TUR;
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
			} else if ( TVR.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TUR;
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
			} else if ( TUR.equals( words[i] ) || TU_R.equals( words[i] ) ) {
				if ( !masculine ) {
					if ( lastCharBGRSD ) {
						words[i] = TUR;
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
			} else if ( I.equals( words[i] ) || I_.equals( words[i] ) ) {
				if ( lastCharVowel ) {
					words[i] = YI;
				} else {
					words[i] = I;
				}
			} else if ( YI.equals( words[i] ) | Y_I.equals( words[i] ) ) {
				if ( !lastCharVowel ) {
					words[i] = I;
				} else {
					words[i] = YI;
				}
			} else if ( AQA.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = EQE;
				} else {
					words[i] = AQA;
				}
			} else if ( EQE.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = AQA;
				} else {
					words[i] = EQE;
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
						words[i] = BAN;
					} else {
						words[i] = IYAN;
					}
				}
			} else if ( BEN.equals( words[i] ) ) {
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
			} else if ( IYAN.equals( words[i] ) || I_Y_AN.equals( words[i] ) ) {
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
			} else if ( IYEN.equals( words[i] ) || I_Y_EN.equals( words[i] ) ) {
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
						words[i] = BAR;
					} else {
						words[i] = IYAR;
					}
				}
			} else if ( BER.equals( words[i] ) ) {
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
			} else if ( IYAR.equals( words[i] ) || I_Y_AR.equals( words[i] ) ) {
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
			} else if ( IYER.equals( words[i] ) || I_Y_ER.equals( words[i] ) ) {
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
				} else {
					words[i] = TAI;
				}
			} else if ( TEI.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = TAI;
				} else {
					words[i] = TEI;
				}
			} else if ( LVGA.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = LUGE;
				} else {
					words[i] = LVGA;
				}
			} else if ( LUGE.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = LVGA;
				} else {
					words[i] = LUGE;
				}
			} else if ( MINI.equals( words[i] ) ) {
			} else if ( CINI.equals( words[i] ) ) {
			} else if ( NI.equals( words[i] ) ) {
			} else if ( UGEI.equals( words[i] ) ) {
			} else if ( CV.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = CU;
				} else {
					words[i] = CV;
				}
			} else if ( CU.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = CV;
				} else {
					words[i] = CU;
				}
			} else if ( DAG.equals( words[i] ) || D_AG.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = DEG;
				} else {
					words[i] = DAG;
				}
			} else if ( DEG.equals( words[i] ) || D_EG.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = DAG;
				} else {
					words[i] = DEG;
				}
			} else if ( LA.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = LE;
				} else {
					words[i] = LA;
				}
			} else if ( LE.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = LA;
				} else {
					words[i] = LE;
				}
			} else if ( SAN.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = SEN;
				} else {
					words[i] = SAN;
				}
			} else if ( SEN.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = SAN;
				} else {
					words[i] = SEN;
				}
			} else if ( YVM.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = YUM;
				} else {
					words[i] = YVM;
				}
			} else if ( YUM.equals( words[i] ) || YU_M.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = YVM;
				} else {
					words[i] = YUM;
				}
			} else if ( YVMSAN.equals( words[i] ) ) {
				if ( !masculine ) {
					words[i] = YUMSEN;
				} else {
					words[i] = YVMSAN;
				}
			} else if ( YUMSEN.equals( words[i] ) || YU_MSEN.equals( words[i] ) ) {
				if ( masculine ) {
					words[i] = YVMSAN;
				} else {
					words[i] = YUMSEN;
				}
			}
		}

		StringBuilder sb = new StringBuilder();
		if( words[0].length() > 0 ) {
			sb.append( words[0] );
		} else {
			sb.append( DAGABVRI_SEPARATOR_MVS );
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
			sb.append( DAGABVRI_SEPARATOR_MVS + words[i] );
		}

		return sb.toString();

	}

}
