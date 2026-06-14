package gc.ikeda;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.List;

import au.com.bytecode.opencsv.CSVReader;


public class ConvertGCMakerData {

	public static void main(String[] args) throws Exception {

		FileInputStream input=new FileInputStream(ConvertGCBPartnerData.PATH + "MEKA.DAT");
		InputStreamReader inReader=new InputStreamReader(input, "MS932");
		CSVReader csvReader = new CSVReader(inReader,',','"',1);

		List<String[]> list = csvReader.readAll();

		// Convert to 2D array
		String[][] dataArr = new String[list.size()][];
		dataArr = list.toArray(dataArr);

		Writer out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(ConvertGCBPartnerData.PATH + "04_メーカー.csv"), "MS932"));
		for (int i = 0; i < dataArr.length; i++) {
		if( dataArr[i].length < 4 ) {
			continue;
		}
			for (int j = 0; j < dataArr[i].length; j++) {
				dataArr[i][j] = dataArr[i][j].trim();
			}
			out.write( "\"" + dataArr[i][0]   + "\",");						// ﾒｰｶｰｺｰﾄﾞ
			out.write( "\"" + dataArr[i][1]   + "\",");						// ｶﾅ名
			out.write( "\"" + dataArr[i][2]   + "\",");						// ﾒｰｶｰ名
			out.write( "\"" + dataArr[i][4]   + "\",");						// 取引先ｺｰﾄﾞ１
			out.write( "\"\",");						// 取引先ｺｰﾄﾞ２
			out.write( "\"\",");						// 取引先ｺｰﾄﾞ３
			out.write( "\"\",");						// 取引先ｺｰﾄﾞ４
			out.write( "\"\",");						// 取引先ｺｰﾄﾞ５
			out.write( "\"" + dataArr[i][5]  + "\",");						// 学納用取引先１
			out.write( "\"\",");						// 学納用取引先２
			out.write( "\"\",");						// 学納用取引先３
			out.write( "\"\",");						// 学納用取引先４
			out.write( "\"\"");							// 学納用取引先５
			out.write(System.getProperty("line.separator"));
		}
		out.close();
		csvReader.close();
	}

}

// ﾒｰｶｰｺｰﾄﾞ
// ｶﾅ名
// ﾒｰｶｰ名
// 入力日
// 取引先ｺｰﾄﾞ
// 取引先ｺｰﾄﾞ2
// 取引先ｺｰﾄﾞ3
// 取引先ｺｰﾄﾞ4
// 取引先ｺｰﾄﾞ5
// 学納用取引先
// 学納用取引先2
// 学納用取引先3
// 学納用取引先4
// 学納用取引先5
