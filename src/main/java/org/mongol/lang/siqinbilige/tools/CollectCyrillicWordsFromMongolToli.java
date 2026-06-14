package org.mongol.lang.siqinbilige.tools;

import java.io.File;
import java.io.PrintWriter;

import org.jsoup.HttpStatusException;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class CollectCyrillicWordsFromMongolToli {

	private final static String TARGET_FILE_NAME = "O:/download/CyrillicWordsFromMongolToli";
	public static String BASE_URL = "https://mongoltoli.mn/dictionary/detail/";

	/**
	 * @param args
	 * @throws Exception
	 */
	public static void main(String[] args) throws Exception {

		System.out.println("Start.");

		
		int wordId = 141513;
		int endCount = 0;
		while (true) {
			try {
				System.out.println(wordId);
				Document doc = Jsoup.connect(BASE_URL + wordId)
						.userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:93.0) Gecko/20100101 Firefox/93.0")
						.timeout(1000*60*5).validateTLSCertificates(false).get();
				if( doc != null ) {
					
					String filePath = TARGET_FILE_NAME + "/" + ((wordId / 1000) + 1);
					File file = new File(filePath);
					if (!file.exists()) {
						file.mkdirs();
					}
					PrintWriter output = new PrintWriter(new File(filePath + "/" + String.format("%09d.txt", wordId)), "UTF-8");
	
					output.write(doc.select("div.title").text().toLowerCase());

					Elements inputElements = doc.getElementsByTag("input"); 
					for (Element inputElement : inputElements) {
						String type = inputElement.attr("type");
						String key = inputElement.attr("name");
						String value = inputElement.attr("value");
						if( "text".equals(type) && key.trim().length() <= 0 )	{
							output.write("=" + value);
							break;
						}
					}			
					output.write(System.getProperty("line.separator"));

					Element element = doc.select("div.detailmore").first();
					element = element.child(0).getElementsByTag("div").first();
					output.write(element.text().toLowerCase());
					output.write(System.getProperty("line.separator"));

					output.close();

					endCount = 0;
				}
	        } catch (HttpStatusException e) {
	        	endCount++;
	        	if ( endCount > 100 ) {
	        		break;
	        	}
	        }
			wordId++;
		}
	}

}
