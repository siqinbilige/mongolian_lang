package gc.ikeda;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.List;

import au.com.bytecode.opencsv.CSVReader;


public class ConvertGCInventoryData {

	public static void main(String[] args) throws Exception {

		FileInputStream input=new FileInputStream(ConvertGCBPartnerData.PATH + "ZAIKO.DAT");
		InputStreamReader inReader=new InputStreamReader(input, "MS932");
		CSVReader csvReader = new CSVReader(inReader,',','"',1);

		List<String[]> list = csvReader.readAll();

		// Convert to 2D array
		String[][] dataArr = new String[list.size()][];
		dataArr = list.toArray(dataArr);

		Writer out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(ConvertGCBPartnerData.PATH + "07_在庫.csv"), "MS932"));
		for (int i = 0; i < dataArr.length; i++) {
		if( dataArr[i].length < 4 ) {
			continue;
		}
			for (int j = 0; j < dataArr[i].length; j++) {
				dataArr[i][j] = dataArr[i][j].trim();
			}
//			if( !"1".equals( dataArr[i][1]) ) {
//				continue;
//			}
			if( Integer.parseInt(dataArr[i][23]) == 0 ) {
				continue;
			}
			out.write( "\"" + dataArr[i][2]   + "\",");						// 業界ｺｰﾄﾞ
//			out.write( "\"" + dataArr[i][11]   + "\",");					// 倉庫ｺｰﾄﾞ
			out.write( "\"1\",");					// 倉庫ｺｰﾄﾞ
			out.write( dataArr[i][23] );									// 実在庫数
			out.write(System.getProperty("line.separator"));
		}
		out.close();
		csvReader.close();
	}

}

//　業界ｺｰﾄﾞ
//　倉庫ｺｰﾄﾞ
//　棚番ｺｰﾄﾞ
//　ﾛｹｰｼｮﾝ
//　ｱﾄﾞﾚｽ
//　社内ｺｰﾄﾞ
//　JANｺｰﾄﾞ
//　親ｺｰﾄﾞ
//　色型ｺｰﾄﾞ
//　品目ｶﾅ
//　略式名
//　品目名1
//　品目名2
//　品目ｸﾗｽｺｰﾄﾞ
//　品目分類ｺｰﾄﾞ
//　ﾒｰｶｰｺｰﾄﾞ
//　ﾒｰｶｰ名
//　在庫区分
//　発注点発注ﾌﾗｸﾞ
//　発注点
//　発注量
//　発注単位
//　定期定量発注ﾌﾗｸﾞ
//　定期発注量
//　前回発注日
//　発注ｻｲｸﾙ
//　実在庫数
//　引当数
//　受注残一般
//　受注残単引
//　受注残仕直
//　発注残一般
//　発注残単引
//　発注残仕直
//　入庫
//　出庫
//　前期入庫
//　前期出庫
//　次期入庫
//　次期出庫
//　最終入庫日
//　最終出庫日
//　在庫単価
//　在庫金額
//　期首在庫数
//　期首在庫単価
//　期首在庫金額
//　棚卸作成ﾌﾗｸﾞ
//　棚卸作成日
//　棚卸作成時間
//　棚卸数
//　棚卸日
//　SORTKEY
//　在庫有効ﾌﾗｸﾞ
//　作成日
//　作成時間
//　更新日
//　更新時間
