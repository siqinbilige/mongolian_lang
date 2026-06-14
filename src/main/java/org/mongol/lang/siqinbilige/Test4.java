package org.mongol.lang.siqinbilige;

public class Test4 {
	public static void main(String[] args) throws Exception {

		String consonants1 [] = new String [] {
				"\u1828",
				"\u182E",
				"\u182F",
				"\u1830",
				"\u1831",
				"\u1832",
				"\u1833",
				"\u1834",
				"\u1835",
				"\u1836",
				"\u1837",
				"\u1838",
				"\u183C",
				"\u183D",
				"\u183E",
				"\u183F",
				"\u1840"
		};

		String consonants2 [] = new String [] {
				"\u182A",
				"\u182B",
				"\u182C",
				"\u182D",
				"\u1839",
				"\u183A",
				"\u183B"
		};

		String vowel [] = new String [] {
				"\u1823",
				"\u1824",
				"\u1825",
				"\u1826"
		};

		for (int i = 0; i < consonants1.length; i++) {
			for (int j = 0; j < vowel.length; j++) {
				if( j > 1 ) {
					// System.out.println( "\t\tput(\"" + consonants1[i] + vowel[j] + "\",\""  + consonants1[i] + vowel[j] + "\u180D\" );" );
					System.out.println( "\t\tput(\"" + consonants1[i] + vowel[j] + "\u180D\",\""  + consonants1[i] + vowel[j] + "\" );" );
				} else {
					// System.out.println( "\t\tput(\"" + consonants1[i] + vowel[j] + "\",\""  + consonants1[i] + vowel[j] + "\u180C\" );" );
					System.out.println( "\t\tput(\"" + consonants1[i] + vowel[j] + "\u180C\",\""  + consonants1[i] + vowel[j] + "\" );" );
				}
			}
		}
	
		for (int i = 0; i < consonants2.length; i++) {
			for (int j = 0; j < vowel.length; j++) {
				if( j > 1 ) {
					// System.out.println( "\t\tput(\"" + consonants2[i] + vowel[j] + "\",\""  + consonants2[i] + vowel[j] + "\u180C\" );" );
					System.out.println( "\t\tput(\"" + consonants2[i] + vowel[j] + "\u180C\",\""  + consonants2[i] + vowel[j] + "\" );" );
				}
			}
		}

		System.out.println();

		for (int i = 0; i < consonants1.length; i++) {
			for (int j = 0; j < vowel.length; j++) {
				// System.out.println( "\t\tput(\"" + consonants1[i] + vowel[j] + "\u180B\",\""  + consonants1[i] + vowel[j] + "\" );" );
				System.out.println( "\t\tput(\"" + consonants1[i] + vowel[j] + "\",\""  + consonants1[i] + vowel[j] + "\u180B\" );" );
			}
		}
	
		for (int i = 0; i < consonants2.length; i++) {
			for (int j = 0; j < vowel.length; j++) {
				if( j > 1 ) {
					// System.out.println( "\t\tput(\"" + consonants2[i] + vowel[j] + "\u180B\",\""  + consonants2[i] + vowel[j] + "\" );" );
					System.out.println( "\t\tput(\"" + consonants2[i] + vowel[j] + "\",\""  + consonants2[i] + vowel[j] + "\u180B\" );" );
				}
			}
		}

	}

}
