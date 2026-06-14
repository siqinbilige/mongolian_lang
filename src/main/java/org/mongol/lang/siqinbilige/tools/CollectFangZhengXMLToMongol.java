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

public class CollectFangZhengXMLToMongol {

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

		readUnicodeAll("O:/HanTao/mbd");

	}

	private static void readUnicodeAll( String path ) throws Exception {

		File folder = new File(path);
		File[] listOfFiles = folder.listFiles();
		for (int j = 0; j < listOfFiles.length; j++) {
			if ( listOfFiles[j].isFile() && listOfFiles[j].getName().endsWith(".xml") ) {
				System.out.println( listOfFiles[j].getPath() );

				StringBuffer sbLine = new StringBuffer();

				Writer out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(listOfFiles[j].getAbsolutePath()+".txt"), StandardCharsets.UTF_8));

				BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(listOfFiles[j]), StandardCharsets.UTF_8));
				String text = null;
				while ((text = reader.readLine()) != null) {
					if( text.indexOf( "<hanzi>" ) >= 0 ) {
						text = text.trim().replaceAll("\t", "").replaceAll("<hanzi>", "").replaceAll("</hanzi>", "");
						text = ConverterFangZhengXML.convertToMongol(text);
						if( text.startsWith( "\u180E" ) ) {
							if( sbLine != null  && sbLine.length() > 0) {
								while ( sbLine.charAt(sbLine.length()-1) == 0x0020 ) {
									sbLine.setLength(sbLine.length() - 1);
								}
							}
						}
						sbLine.append(text);
					} else if( text.indexOf( "<bd>IA==</bd>" ) >= 0 ) {
						sbLine.append(ConverterFangZhengXML.SPACE);
					} else if( text.indexOf( "<bd>IKH+</bd>" ) >= 0 ) {
						sbLine.append(ConverterFangZhengXML.SPACE);
					} else if( text.indexOf( "<bd>IKOoobY=</bd>" ) >= 0 ) {
						sbLine.append("（《");
					} else if( text.indexOf( "<bd>IKG2</bd>" ) >= 0 ) {
						sbLine.append("《");
					} else if( text.indexOf( "<bd>obcg</bd>" ) >= 0 ) {
						sbLine.append("》");
					} else if( text.indexOf( "<bd>obcgo6g=</bd>" ) >= 0 ) {
						sbLine.append("（");
					} else if( text.indexOf( "<bd>o6kg</bd>" ) >= 0 ) {
						sbLine.append("）");
					} else if( text.indexOf( "<bd>IKGqIA==</bd>" ) >= 0 ) {
						sbLine.append("\u2015");
					} else if( text.indexOf( "<bd>" ) >= 0 ) {
						out.write(sbLine.toString());
						out.write(System.getProperty("line.separator"));
						sbLine = new StringBuffer();
					}
				}
				reader.close();

				out.close();
			} else if (listOfFiles[j].isDirectory() ) {
				readUnicodeAll( listOfFiles[j].getPath() );
			}
		}
	}



}
