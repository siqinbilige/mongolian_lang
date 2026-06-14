package org.mongol.lang.siqinbilige.utils;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.safety.Whitelist;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

public class Utils {

	public static final String SEPERATOR = "|";

	public static final String PINYIN_ALPHABET = "ɑāǎáàēéěèīíǐìōóǒòūúǔùüǘǚǜɡｂｃｄｅｆｈｉｊｋｌｍｎｏｐｑｒｓｔｕｗｘｙｚaeioubcdefhijklmnopqrstuwxyz";
	public static final String ENGLISH_ALPHABET = "aAbBcCdDeEfFgGhHiIjJkKlLmMnNoOpPqQrRsStTuUvVwWxXyYzZ";

	final static char[] azArray = "abcdefghijklmnopqrstuvwxyz".toCharArray();

	public static String htmlToText(String html) {
		if (html == null) {
			return "";
		}

		String text = html.replaceAll("&nbsp;", " ");
		text = text.replaceAll("<div>", "\n");
		text = text.replaceAll("<br>", "\n");
		text = text.replaceAll("</div>", "");
		text = text.replaceAll("\\<.*?>", "");
		text = text.replaceAll("&nbsp;", "");
		text = text.replaceAll("&amp;", "");
		text = text.replaceAll("\u00A0", " ");
		return text;
	}

	public static String textToHtml(String text) {
		if (text == null)
			return "";
		StringBuilder sb = new StringBuilder();
		char ch;
		int len = text.length();
		for (int i = 0; i < len; i++) {
			ch = text.charAt(i);
			if (ch == '\n') {
				sb.append("<br>&nbsp;&nbsp;");
			} else if (ch == ' ') {
				sb.append("&nbsp;");
			} else {
				sb.append(ch);
			}
		}
		return sb.toString();
	}

	static public String convertlatinToOther(String text,
			Map<String, String> map, Map<String, String> rMap) {
		if (text == null || text.trim().length() <= 0)
			return text;
		String tmp = text;
		Iterator<?> it = rMap.entrySet().iterator();
		while (it.hasNext()) {
			@SuppressWarnings("rawtypes")
			Map.Entry pairs = (Map.Entry) it.next();
			String key = pairs.getKey().toString();
			String value = pairs.getValue().toString();
			tmp = tmp.replaceAll(key, value);
		}

		StringBuilder sb = new StringBuilder();
		char ch;
		for (int i = 0; i < tmp.length(); i++) {
			ch = tmp.charAt(i);
			String sChar = String.valueOf(ch);
			if (map.containsKey(sChar)) {
				sb.append(map.get(sChar));
			} else {
				sb.append(ch);
			}
		}

		return sb.toString();
	}

	static public void loadMap(Map<String, String> map, String fileName) {
		if (map == null) {
			map = new HashMap<String, String>();
		}
		File aFile = new File(fileName);
		try {
			BufferedReader input = new BufferedReader(new FileReader(aFile));
			try {
				String line = null;
				while ((line = input.readLine()) != null) {
					if (line.trim().length() > 0 && line.indexOf(SEPERATOR) > 0) {
						String[] keyValue = line.split("\\|");
						if (keyValue.length >= 1) {
							if (keyValue.length == 1) {
								map.put(keyValue[0].trim(), null);
							} else {
								map.put(keyValue[0], keyValue[1]);
							}
						}
					}
				}
			} finally {
				input.close();
			}
		} catch (IOException ex) {
			ex.printStackTrace();
		}

	}

	static public void loadMap(Map<String, String> map, InputStream is) {
		if (map == null) {
			map = new HashMap<String, String>();
		}
		try {
			BufferedReader input = new BufferedReader(new InputStreamReader(is,
					"UTF-8"));
			try {
				String line = null;
				while ((line = input.readLine()) != null) {
					if (line.trim().length() > 0 && line.indexOf(SEPERATOR) > 0) {
						String[] keyValue = line.split("\\|");
						if (keyValue.length >= 1) {
							if (keyValue.length == 1) {
								map.put(keyValue[0].trim(), null);
							} else {
								map.put(keyValue[0], keyValue[1]);
							}
						}
					}
				}
			} finally {
				input.close();
			}
		} catch (IOException ex) {
			ex.printStackTrace();
		}

	}

	@SuppressWarnings("rawtypes")
	static public void saveMap(Map<String, String> map, String fileName) {
		File aFile = new File(fileName);
		try {
			PrintWriter output = new PrintWriter(aFile, "UTF-8");
			ArrayList<String> wordList = new ArrayList<String>();
			Iterator<?> it = map.entrySet().iterator();
			while (it.hasNext()) {
				Map.Entry pairs = (Map.Entry) it.next();
				String key = pairs.getKey().toString();
				wordList.add(key);
			}
			Collections.sort(wordList);
			for (String word : wordList) {
				if (map.get(word) == null) {
					output.write(word + SEPERATOR);
				} else {
					output.write(word + SEPERATOR + map.get(word));
				}
				output.write(System.getProperty("line.separator"));
			}
			output.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static boolean isPinyinCharacter(String character) {
		boolean result = false;

		if (PINYIN_ALPHABET.indexOf(character) >= 0) {
			result = true;
		}

		return result;
	}

	public static boolean isEnglishCharacter(String character) {
		boolean result = false;

		if (ENGLISH_ALPHABET.indexOf(character) >= 0) {
			result = true;
		}

		return result;
	}

	public static byte[] read(String aInputFileName) {
		File file = new File(aInputFileName);
		byte[] result = new byte[(int) file.length()];
		try {
			InputStream input = null;
			try {
				int totalBytesRead = 0;
				input = new BufferedInputStream(new FileInputStream(file));
				while (totalBytesRead < result.length) {
					int bytesRemaining = result.length - totalBytesRead;
					int bytesRead = input.read(result, totalBytesRead,
							bytesRemaining);
					if (bytesRead > 0) {
						totalBytesRead = totalBytesRead + bytesRead;
					}
				}
			} finally {
				input.close();
			}
		} catch (FileNotFoundException ex) {
			ex.printStackTrace();
		} catch (IOException ex) {
			ex.printStackTrace();
		}
		return result;
	}

	public static String latinToManchuRidaikin(String latin) {
		return latinToManchuMöllendorff(ridaikinToMöllendorff(latin));
	}

	public static String ridaikinToMöllendorff(String latin) {

		String tmp = latin.toLowerCase().trim();
		tmp = tmp.replaceAll("ou", "ū");
		tmp = tmp.replaceAll("sh", "š");
		tmp = tmp.replaceAll("v", "w");
		tmp = tmp.replaceAll("ch", "c");
		tmp = tmp.replaceAll("s'h", "sh");
		tmp = tmp.replaceAll("zh", "j");
		tmp = tmp.replaceAll("ia", "iya");
		tmp = tmp.replaceAll("ie", "iye");
		tmp = tmp.replaceAll("oa", "owa");
		tmp = tmp.replaceAll("ua", "uwa");
		tmp = tmp.replaceAll("oua", "ūwa");
		tmp = tmp.replaceAll("ue", "uwe");
		tmp = tmp.replaceAll(" j ", "\u202Fi ");

		return tmp;
	}

	public static String latinToManchuMöllendorff(String latin) {
		StringBuilder sb = new StringBuilder();

		String tmp = latin.toLowerCase().trim();
		tmp = tmp.replaceAll("ts῾", "\u186E");
		tmp = tmp.replaceAll("c῾y", "\u1871\u1873");
		tmp = tmp.replaceAll(" i ", "\u202Fi ");
		tmp = tmp.replaceAll(" i,", "\u202Fi,");
		tmp = tmp.replaceAll(" i.", "\u202Fi.");

		// char chPrev = 0;
		char ch = 0;
		char chNext = 0;
		for (int i = 0; i < tmp.length(); i++) {
			// if ( i > 0 ) {
			// chPrev = tmp.charAt(i-1);
			// } else {
			// chPrev = 0;
			// }

			ch = tmp.charAt(i);

			if (i < (tmp.length() - 1)) {
				chNext = tmp.charAt(i + 1);
			} else {
				chNext = 0;
			}

			switch (ch) {
			case 'a':
				sb.append("\u1820");
				break;
			case 'e':
				sb.append("\u185D");
				break;
			case 'i':
				sb.append("\u1873");
				break;
			// case 'y':
			// sb.append( "\u185F" );
			// break;
			case 'o':
				sb.append("\u1823");
				break;
			case 'u':
				sb.append("\u1860");
				break;
			case 'ū':
				sb.append("\u1861");
				break;
			case 'n':
				if (chNext == 'g') {
					sb.append("\u1829");
					i++;
				} else {
					sb.append("\u1828");
				}
				break;
			case 'k':
				if (chNext == '῾') {
					sb.append("\u183A");
					i++;
				} else {
					sb.append("\u1874");
				}
				break;
			case 'g':
				if (chNext == '῾') {
					sb.append("\u186C");
					i++;
				} else {
					sb.append("\u1864");
				}
				break;
			case 'h':
				if (chNext == '῾') {
					sb.append("\u186D");
					i++;
				} else {
					sb.append("\u1865");
				}
				break;
			case 'b':
				sb.append("\u182A");
				break;
			case 'p':
				sb.append("\u1866");
				break;
			case 's':
				if (chNext == 'y') {
					sb.append("\u1830\u185F");
					i++;
				} else {
					sb.append("\u1830");
				}
				break;
			case 'š':
				sb.append("\u1867");
				break;
			case 't':
				if (chNext == 's') {
					sb.append("\u186E\u185F");
					i++;
				} else {
					sb.append("\u1868");
				}
				break;
			case 'd':
				if (chNext == 'z') {
					sb.append("\u186F");
					i++;
				} else {
					sb.append("\u1869");
				}
				break;
			case 'l':
				sb.append("\u182F");
				break;
			case 'm':
				sb.append("\u182E");
				break;
			case 'c':
				if (chNext == '῾') {
					sb.append("\u1871");
					i++;
				} else {
					sb.append("\u1834");
				}
				break;
			case 'j':
				sb.append("\u1835");
				break;
			case 'y':
				sb.append("\u1836");
				break;
			case 'r':
				sb.append("\u1875");
				break;
			case 'f':
				sb.append("\u1876");
				break;
			case 'w':
				sb.append("\u1838");
				break;
			case 'ž':
				sb.append("\u1870");
				break;
			default:
				sb.append(ch);
				break;
			}
		}

		return sb.toString();
	}

	public static String textToHTML(String text) {
		if (text == null) {
			return null;
		}
		int length = text.length();
		boolean prevSlashR = false;
		StringBuffer out = new StringBuffer();
		for (int i = 0; i < length; i++) {
			char ch = text.charAt(i);
			switch (ch) {
			case '\r':
				if (prevSlashR) {
					out.append("<br>");
				}
				prevSlashR = true;
				break;
			case '\n':
				prevSlashR = false;
				out.append("<br>");
				break;
//			case '"':
//				if (prevSlashR) {
//					out.append("<br>");
//					prevSlashR = false;
//				}
//				out.append("&quot;");
//				break;
//			case '<':
//				if (prevSlashR) {
//					out.append("<br>");
//					prevSlashR = false;
//				}
//				out.append("&lt;");
//				break;
//			case '>':
//				if (prevSlashR) {
//					out.append("<br>");
//					prevSlashR = false;
//				}
//				out.append("&gt;");
//				break;
//			case '&':
//				if (prevSlashR) {
//					out.append("<br>");
//					prevSlashR = false;
//				}
//				out.append("&amp;");
//				break;
			case '\t':
				out.append("&nbsp;&nbsp;&nbsp;&nbsp;");
				break;
			default:
				if (prevSlashR) {
					out.append("<br>");
					prevSlashR = false;
				}
				out.append(ch);
				break;
			}
		}
		return out.toString();
	}
	
	public static String getLoginUserName() {
		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = null;
		if (principal instanceof UserDetails) {
			UserDetails ud = (UserDetails)principal;
			username = ud.getUsername();
		} else {
			username = principal.toString();
		}
		
		return username;
	}

	public static String lineBreak(String html) {
	    if(html==null)
	        return html;
	    Document document = Jsoup.parse(html);
	    document.outputSettings(new Document.OutputSettings().prettyPrint(false));//makes html() preserve linebreaks and spacing
	    document.select("br").append("\\n");
	    document.select("p").prepend("\\n\\n");
	    return Jsoup.clean(document.html().replaceAll("\\\\n", "\n"), "", Whitelist.none(), new Document.OutputSettings().prettyPrint(false))
	    		.replaceAll("&nbsp;", " ")
	    		.replaceAll("  ", " ").replaceAll("  ", " ")
	    		.replaceAll("\n\n", "\n").replaceAll("\n\n", "\n")
	    		.replaceAll(" \n", "");
	}

}
