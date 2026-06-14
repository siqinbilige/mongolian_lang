package gc.ikeda;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import au.com.bytecode.opencsv.CSVReader;


public class ConvertGCTantoData {

	public static void main(String[] args) throws Exception {

		Map<String,String> codeMap = new HashMap<String,String>();
		
		FileInputStream input=new FileInputStream(ConvertGCBPartnerData.PATH + "TANTO.DAT");
		InputStreamReader inReader=new InputStreamReader(input, "MS932");
		CSVReader csvReader = new CSVReader(inReader,',','"',1);

		List<String[]> list = csvReader.readAll();

		// Convert to 2D array
		String[][] dataArr = new String[list.size()][];
		dataArr = list.toArray(dataArr);

		Writer out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(ConvertGCBPartnerData.PATH + "02_担当者.csv"), "MS932"));
		for (int i = 0; i < dataArr.length; i++) {
			if( dataArr[i].length < 5 ) {
				continue;
			}

			if( codeMap.containsKey(dataArr[i][0]) ) {
				continue;
			} else {
				codeMap.put(dataArr[i][0], null);
			}

			for (int j = 0; j < dataArr[i].length; j++) {
				dataArr[i][j] = dataArr[i][j].trim();
			}
			out.write( "\"" + dataArr[i][0]   + "\",");						// 担当者ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][1]   + "\",");						// 担当者名
			out.write( "\"" + dataArr[i][2]   + "\",");						// 担当者ｶﾅ
			out.write( "\"" + dataArr[i][3]   + "\",");						// 部課ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][4]   + "\"");						// 拠点ｺｰﾄﾞ
			out.write(System.getProperty("line.separator"));
		}
		out.close();
		csvReader.close();
	}

}

// 0	担当者ｺｰﾄﾞ
// 1	担当者名
// 2	担当者ｶﾅ
// 3	部課ｺｰﾄﾞ
// 4	拠点ｺｰﾄﾞ
