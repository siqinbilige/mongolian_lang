package org.mongol.lang.siqinbilige.tools.cyrillic.used;

import java.io.File;
import java.io.PrintWriter;

import org.apache.commons.io.FileUtils;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.mongol.lang.siqinbilige.utils.Utils;

public class CollectCyrillicTextFromZALUU_mn {

	// http://www.zaluu.mn/
	private final static String HTML_FILE_DIRECTORY = "V:/WebSites/www.zaluu.mn/";
	private final static String TEXT_FILE_DIRECTORY = "O:/CyrillicDocuments/www.zaluu.mn/";
	private final static int filesPerPath = 1000;
	private static int pathOrder = 1;
	private static int fileOrder = 1;

	/**
	 * @param args
	 * @throws Exception
	 */
	public static void main(String[] args) throws Exception {

		File file = new File(TEXT_FILE_DIRECTORY);
		if ( file.exists() ) {
			FileUtils.cleanDirectory(file);
		} else {
			file.mkdirs();
		}

		file = new File(TEXT_FILE_DIRECTORY + pathOrder + "/");
		if ( !file.exists() ) {
			file.mkdirs();
		}
		generateAll( HTML_FILE_DIRECTORY );

		System.out.println("Paths  = " + pathOrder );
		System.out.println("Files = " + ( ( pathOrder - 1 ) * filesPerPath + fileOrder ) );
	}

	private static void generateAll( String path ) throws Exception {
	
		File folder = new File(path);
		File[] listOfFiles = folder.listFiles();
		for (int j = 0; j < listOfFiles.length; j++) {
			if ( listOfFiles[j].isFile() ) {
				if ( !listOfFiles[j].getName().endsWith(".html") && !listOfFiles[j].getName().endsWith(".htm") ) {
					continue;
				}
				System.out.println("File " + listOfFiles[j].getPath());

				String fileName = TEXT_FILE_DIRECTORY + pathOrder + "/" +fileOrder+".txt";
				
				Document doc = Jsoup.parse(listOfFiles[j], "UTF-8", "");
			    Element div = doc.select("div.contentRead").first();
		    	if( div != null ) {
		    		Elements lines = div.select("p");
			    	if( lines != null && lines.size() > 0 ) {
						PrintWriter out = new PrintWriter(new File(fileName));
					    for (Element line : lines) {
							out.println(Utils.lineBreak(line.html()));
						}
						out.close();
			    	}
		    	}
				fileOrder++;
				if( fileOrder > filesPerPath ) {
					fileOrder = 1;
					pathOrder++;
					File file = new File(TEXT_FILE_DIRECTORY + pathOrder + "/");
					if ( !file.exists() ) {
						file.mkdirs();
					}
				}
			} else if (listOfFiles[j].isDirectory() ) {
				generateAll( listOfFiles[j].getPath() );
			}
		}
	}
}
