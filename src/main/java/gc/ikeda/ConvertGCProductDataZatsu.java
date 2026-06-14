package gc.ikeda;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.List;

import au.com.bytecode.opencsv.CSVReader;


public class ConvertGCProductDataZatsu {

	public static void main(String[] args) throws Exception {

		FileInputStream input=new FileInputStream(ConvertGCBPartnerData.PATH + "ZATSU/20190508雑集約.DAT");
		InputStreamReader inReader=new InputStreamReader(input, "MS932");
		CSVReader csvReader = new CSVReader(inReader,',','"',1);

		List<String[]> list = csvReader.readAll();

		// Convert to 2D array
		String[][] dataArr = new String[list.size()][];
		dataArr = list.toArray(dataArr);

		Writer out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(ConvertGCBPartnerData.PATH + "06_品目雑集約.csv"), "MS932"));
		for (int i = 0; i < dataArr.length; i++) {
			if( dataArr[i].length < 12 ) {
				continue;
			}
			for (int j = 0; j < dataArr[i].length; j++) {
				dataArr[i][j] = dataArr[i][j].trim();
			}
			out.write( "\"" + dataArr[i][2]   + "\",");						// 品目ｺｰﾄﾞ
			out.write( "\"\",");						// 親ｺｰﾄﾞ
			out.write( "\"\",");						// 色型ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][8]   + "\",");						// 品目ｸﾗｽｺｰﾄﾞ
			out.write( "\"05\",");						// 品目分類ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][4]   + "\",");						// ﾒｰｶｰｺｰﾄﾞ
			out.write( "\"" + dataArr[i][5]   + "\",");						// ﾒｰｶｰ名
			out.write( "\"\",");						// 社内ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][11]  + "\",");						// 品目名ｶﾅ
			out.write( "\"\",");						// 略式名
			out.write( "\"" + dataArr[i][3]   + "\",");						// 品目名1
			out.write( "\"\",");						// 品目名2
			out.write( "0,");						// 最終仕入単価
			out.write( "\"\",");						// 最終仕入日
			out.write( dataArr[i][7].replaceAll(",", "")   + ",");						// 一般卸単価1
			out.write( "\"\",");						// 一般卸日付1
			out.write( "0,");						// 一般卸単価2
			out.write( "\"\",");						// 一般卸日付2
			out.write( dataArr[i][6]   + ",");						// 医院価格1s
			out.write( "0,");						// 医院価格2
			out.write( "0,");						// 患者価格1
			out.write( "0,");						// 患者価格2
			out.write( ",");						// 標準売価1
			out.write( ",");						// 標準売価2
			out.write( "0,");						// 粗利用単価
			out.write( "\"" + dataArr[i][9]  + "\",");						// 経理分類
			out.write( "\"" + dataArr[i][10]  + "\",");						// 社内分類
			out.write( "\"\",");						// 薬1
			out.write( "\"\",");						// 薬2
			out.write( "\"\",");						// 値引区分
			out.write( "\"3\",");						// 在庫区分
			out.write( "\"0\",");						// 削除区分
			out.write( "\"\",");						// 受発注対象ﾌﾗｸﾞ
			out.write( "\"\",");						// 中止年月日
			out.write( "0,");						// 梱包単位数
			out.write( "\"\",");						// 標準発注先
			out.write( "\"\",");						// 標準発注先学納
			out.write( "\"\",");						// 集計対象ﾌﾗｸﾞ
			out.write( "\"\",");						// 集計対象ﾌﾗｸﾞ2
			out.write( "\"\",");						// 集計対象ﾌﾗｸﾞ3
			out.write( "\"\",");						// 集計対象ﾌﾗｸﾞ4
			out.write( "\"\",");						// 集計対象ﾌﾗｸﾞ5
			out.write( "\"\",");						// 集計対象ﾌﾗｸﾞ6
			out.write( "\"\",");						// 集計対象ﾌﾗｸﾞ7
			out.write( "\"\",");						// 集計対象ﾌﾗｸﾞ8
			out.write( "\"\",");						// 集計対象ﾌﾗｸﾞ9
			out.write( "\"\",");						// 集計対象ﾌﾗｸﾞ10
			out.write( "0,");						// ﾘｰﾄﾞﾀｲﾑ
			out.write( "\"0\",");						// 返品不可ﾌﾗｸﾞ
			out.write( "\"\",");						// JANｺｰﾄﾞ
			out.write( "\"\",");						// 商品分類区分1
			out.write( "\"\",");						// 商品分類区分2
			out.write( "\"\",");						// 商品分類区分3
			out.write( "\"\",");						// 商品分類区分4
			out.write( "\"\",");						// 薬価調査ｺｰﾄﾞ
			out.write( "\"\",");						// 薬価調査符号
			out.write( "0,");						// 入り数
			out.write( "\"\",");						// 品目備考1
			out.write( "\"\",");						// 品目備考2
			out.write( "\"\",");						// SORTKEY
			out.write( "\"\",");						// 集計先品目ｺｰﾄﾞ
			out.write( ",");							// 最低販売数量
//			out.write( "\"" + dataArr[i][110] + "\",");						// 送料商品区分
//			out.write( "\"" + dataArr[i][112] + "\",");						// 新製品ﾌﾗｸﾞ
//			out.write( "\"" + dataArr[i][113] + "\",");						// 価格変更ﾌﾗｸﾞ
//			out.write( "\"" + dataArr[i][114] + "\",");						// JMDNｺｰﾄﾞ
//			out.write( "\"" + dataArr[i][156] + "\"");						// ﾊﾞｰｺｰﾄﾞ区分
			out.write( "\"\",");						// 送料商品区分
			out.write( "\"\",");						// 新製品ﾌﾗｸﾞ
			out.write( "\"\",");						// 価格変更ﾌﾗｸﾞ
			out.write( "\"\",");						// JMDNｺｰﾄﾞ
			out.write( "\"\"");						// ﾊﾞｰｺｰﾄﾞ区分
			out.write(System.getProperty("line.separator"));
		}
		out.close();
		csvReader.close();
	}

}

// 0 品目ｺｰﾄﾞ(元)
// 1 連番
// 2 品目ｺｰﾄﾞ
// 3 品目名 ?
// 4 ﾒｰｶｰｺｰﾄﾞ
// 5 ﾒｰｶｰ名
// 6 定価 ?
// 7 原価 ?
// 8 品目ｸﾗｽ
// 9 請求区分　経理区分
//10 経理区分　社内区分
//11 品目名ｶﾅ
