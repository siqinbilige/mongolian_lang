package org.mongol.lang.siqinbilige.tools;

import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

public class ExportMongolTolil {

	public static String TARGET_PATH = "O:/download/Toli/CyrillicDictionary.txt";
	public static String BASE_URL = "https://mongoltoli.mn/print.php?opt=1&ug_id=";

	public static void main(String[] args) throws Exception {

		PrintWriter output = new PrintWriter(new FileOutputStream(new File(TARGET_PATH), true)); 
		//PrintWriter output = new PrintWriter(new File(TARGET_PATH ), "UTF-8");

		int wordId = 141513;
		while (wordId <= 1000000) {
			System.out.print(wordId + "\t");
			Document doc = Jsoup.connect(BASE_URL + wordId)
					.userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:93.0) Gecko/20100101 Firefox/93.0")
					.timeout(5*60*1000)
					.validateTLSCertificates(false).get();

			if( doc != null ) {
	
				String title = doc.select("div.main-news-title").first().text();
				String body = doc.select("div.main-news-body").first().text();
				if( title != null && title.trim().length() > 0 ) {
					output.write(String.valueOf(wordId));
					output.write("\t");
					output.write(title);
					output.write("\t");
					output.write(body);
					output.write(System.getProperty("line.separator"));
					output.flush();
					System.out.println(title);
				} else {
					System.out.println("");
				}
	
				wordId++;
				//TimeUnit.SECONDS.sleep(1);
			}
		}
		output.close();

	}

}
