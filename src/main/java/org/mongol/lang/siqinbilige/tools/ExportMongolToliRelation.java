package org.mongol.lang.siqinbilige.tools;

import java.io.File;
import java.io.PrintWriter;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class ExportMongolToliRelation {

	public static String[] CYRILLIC_CHARS = {

		"А", "Б", "В", "Г", "Д", "Е", "Ё", "Ж", "З", "И",
		"К", "Л", "М", "Н", "О", "Ө", "П", "Р", "С", "Т",
		"У", "Ү", "Ф", "Х", "Ц", "Ч", "Ш", "Э", "Ю",  "Я"
	};

	public static String TARGET_PATH = "O:/toli/CyrillicDictionaryWords.txt";
	public static String LIST_URL = "https://mongoltoli.mn/dictionary/lists/";
	public static String DETAIL_URL = "https://mongoltoli.mn/dictionary/detail/";

	public static void main(String[] args) throws Exception {

		PrintWriter output = new PrintWriter(new File(TARGET_PATH ), "UTF-8");

		for (String oneChar : CYRILLIC_CHARS) {
			boolean exists = true;
			int itemsForPage = 0;
			String suffix = oneChar;
			while (exists) {
				if (itemsForPage > 0) {
					suffix = oneChar + "/" + itemsForPage;
				}
				Document docList = Jsoup.connect(LIST_URL + suffix)
						.userAgent("Mozilla/5.0 (Windows NT 6.1; Win64; x64; rv:64.0) Gecko/20100101 Firefox/64.0")
						.timeout(30 * 1000).validateTLSCertificates(false).get();

				Elements elementsList = docList.select("div.list_ug");
				if (!elementsList.isEmpty()) {
					for (Element list : elementsList) {
						String wordId = list.select("a.list_color").first().attr("abs:href").replace(DETAIL_URL, "");
						output.write(String.valueOf(wordId));
						output.write("\t");
						output.write(String.valueOf(0));
						output.write(System.getProperty("line.separator"));
						output.flush();
						System.out.println(wordId);
//						Document docDetail = Jsoup.connect(DETAIL_URL + wordId)
//								.userAgent("Mozilla/5.0 (Windows NT 6.1; Win64; x64; rv:64.0) Gecko/20100101 Firefox/64.0")
//								.timeout(30 * 1000).validateTLSCertificates(false).get();
//
//						Elements elementsDetail = docDetail.select("table[class=table]").first().select("tr");
//						if (!elementsDetail.isEmpty()) {
//							for (Element detail : elementsDetail) {
//								String phraseId = detail.select("a").first().attr("abs:href").replace(DETAIL_URL, "");
//								output.write(String.valueOf(wordId));
//								output.write("\t");
//								output.write(String.valueOf(phraseId));
//								output.write(System.getProperty("line.separator"));
//								output.flush();
//							}
//						} else {
//							output.write(String.valueOf(wordId));
//							output.write("\t");
//							output.write(String.valueOf(0));
//							output.write(System.getProperty("line.separator"));
//							output.flush();
//						}
					}
					itemsForPage = itemsForPage + 40;
				} else {
					break;
				}

			}

		}

		output.close();

	}

}
