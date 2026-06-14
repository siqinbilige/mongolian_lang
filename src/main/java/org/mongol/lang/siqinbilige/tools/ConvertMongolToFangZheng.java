package org.mongol.lang.siqinbilige.tools;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import org.mongol.lang.siqinbilige.utils.ConverterFangZhengXML;
import org.mongol.lang.siqinbilige.utils.MongolMap;
import org.mongol.lang.siqinbilige.utils.UtilsMongolianDagabvri;

public class ConvertMongolToFangZheng {

	private final static Map<String,String> map = new HashMap<String,String>();
	private final static MongolMap cMap = new MongolMap();
	private final static Map<String,String> mapDagabvri = UtilsMongolianDagabvri.getDagabvriMap();

	/**
	 * @param args
	 * @throws Exception 
	 */
	public static void main(String[] args) throws Exception {
		System.out.println( "Start..." );

//		loadMapFromDB( map );
//		loadCMapFromDB( cMap );

//		readUnicodeAll("O:/HanTao/mbd");
		readUnicodeAll("O:/HanTao/utxt");

	}

	private static void readUnicodeAll( String path ) throws Exception {

		File folder = new File(path);
		File[] listOfFiles = folder.listFiles();
		for (int j = 0; j < listOfFiles.length; j++) {
			if ( listOfFiles[j].isFile() && listOfFiles[j].getName().endsWith(".txt") && !listOfFiles[j].getName().endsWith(".txt.txt") ) {
				System.out.println( listOfFiles[j].getPath() );

				Writer out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(listOfFiles[j].getAbsolutePath()+".txt"), StandardCharsets.UTF_16LE));

				BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(listOfFiles[j]), StandardCharsets.UTF_8));
				String text = null;
				while ((text = reader.readLine()) != null) {
						out.write(ConverterFangZhengXML.convertToFangZheng(text));
						out.write(System.getProperty("line.separator"));
				}
				reader.close();

				out.close();
			} else if (listOfFiles[j].isDirectory() ) {
				readUnicodeAll( listOfFiles[j].getPath() );
			}
		}
	}

}
