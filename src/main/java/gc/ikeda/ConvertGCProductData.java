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

import org.mongol.lang.siqinbilige.utils.Utils;

import au.com.bytecode.opencsv.CSVReader;


public class ConvertGCProductData {

	public static void main(String[] args) throws Exception {

		Map<String,String> mapProduct = new HashMap<String,String>();
		// Utils.loadMap(mapProdcut, ConvertGCBPartnerData.PATH + "ProductAll.txt");

		FileInputStream input=new FileInputStream(ConvertGCBPartnerData.PATH + "HINMK.DAT");
		InputStreamReader inReader=new InputStreamReader(input, "MS932");
		CSVReader csvReader = new CSVReader(inReader,',','"',1);

		List<String[]> list = csvReader.readAll();

		// Convert to 2D array
		String[][] dataArr = new String[list.size()][];
		dataArr = list.toArray(dataArr);

		Writer out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(ConvertGCBPartnerData.PATH + "06_品目.csv"), "MS932"));
		for (int i = 0; i < dataArr.length; i++) {
			if( dataArr[i].length < 98 ) {
				continue;
			}
			for (int j = 0; j < dataArr[i].length; j++) {
				dataArr[i][j] = dataArr[i][j].trim();
			}

			if( !mapProduct.containsKey( dataArr[i][0] ) ) {
				mapProduct.put(dataArr[i][0], null);
			}

			out.write( "\"" + dataArr[i][0]   + "\",");						// 品目ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][2] + "\",");						// 親ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][3] + "\",");						// 色型ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][4]   + "\",");						// 品目ｸﾗｽｺｰﾄﾞ
			out.write( "\"" + dataArr[i][5]   + "\",");						// 品目分類ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][8]   + "\",");						// ﾒｰｶｰｺｰﾄﾞ
			out.write( "\"" + dataArr[i][9]   + "\",");						// ﾒｰｶｰ名
			out.write( "\"" + dataArr[i][10]  + "\",");						// 社内ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][11]  + "\",");						// 品目名ｶﾅ
			out.write( "\"" + dataArr[i][12]  + "\",");						// 略式名
			out.write( "\"" + dataArr[i][13]  + "\",");						// 品目名1
			out.write( "\"" + dataArr[i][14]  + "\",");						// 品目名2
			out.write(        dataArr[i][16]  + ",");						// 最終仕入単価
			out.write( "\"" + dataArr[i][17]  + "\",");						// 最終仕入日
			out.write(        dataArr[i][18]  + ",");						// 一般卸単価1
			out.write( "\"" + dataArr[i][19]  + "\",");						// 一般卸日付1
			out.write(        dataArr[i][20]  + ",");						// 一般卸単価2
			out.write( "\"" + dataArr[i][21]  + "\",");						// 一般卸日付2
			out.write(        dataArr[i][22]  + ",");						// 医院価格1
			out.write(        dataArr[i][24]  + ",");						// 医院価格2
			out.write(        dataArr[i][30]  + ",");						// 患者価格1
			out.write(        dataArr[i][32]  + ",");						// 患者価格2
			out.write( ",");						// 標準売価1
			out.write( ",");						// 標準売価2
			out.write(        dataArr[i][34]  + ",");						// 粗利用単価
			if( "0".equals(dataArr[i][35]) || "".equals(dataArr[i][35]) || " ".equals(dataArr[i][35]) || dataArr[i][35] == null ) {
				out.write( "\"1\",");						// 経理分類
			} else {
				out.write( "\"" + dataArr[i][35]  + "\",");						// 経理分類
			}
			if( "".equals(dataArr[i][36]) || " ".equals(dataArr[i][36]) || dataArr[i][36] == null ) {
				out.write( "\"1\",");						// 社内分類
			} else {
				out.write( "\"" + dataArr[i][36]  + "\",");						// 社内分類
			}
			if( "0".equals(dataArr[i][38]) || "1".equals(dataArr[i][38]) ) {
				out.write( "\"\",");						// 薬1
			} else {
				out.write( "\"" + dataArr[i][38]  + "\",");						// 薬1
			}
			if( "ﾀ".equals(dataArr[i][39]) ) {
				out.write( "\"\",");						// 薬2
			} else {
				out.write( "\"" + dataArr[i][39]  + "\",");						// 薬2
			}
			out.write( "\"" + dataArr[i][40]  + "\",");						// 値引区分
			if( "3".equals(dataArr[i][42]) ) {
				out.write( "\"4\",");						// 在庫区分
			} else {
				out.write( "\"1\",");						// 在庫区分
			}
			out.write( "\"" + dataArr[i][56]  + "\",");						// 削除区分
			out.write( "\"" + dataArr[i][57]  + "\",");						// 受発注対象ﾌﾗｸﾞ
			out.write( "\"" + dataArr[i][58]  + "\",");						// 中止年月日
			out.write(        dataArr[i][61]  + ",");						// 梱包単位数
			out.write( "\"" + dataArr[i][62]  + "\",");						// 標準発注先
			out.write( "\"" + dataArr[i][63]  + "\",");						// 標準発注先学納
			out.write( "\"" + dataArr[i][66]  + "\",");						// 集計対象ﾌﾗｸﾞ
			out.write( "\"" + dataArr[i][67]  + "\",");						// 集計対象ﾌﾗｸﾞ2
			out.write( "\"" + dataArr[i][68]  + "\",");						// 集計対象ﾌﾗｸﾞ3
			out.write( "\"" + dataArr[i][69]  + "\",");						// 集計対象ﾌﾗｸﾞ4
			out.write( "\"" + dataArr[i][70]  + "\",");						// 集計対象ﾌﾗｸﾞ5
			out.write( "\"" + dataArr[i][71]  + "\",");						// 集計対象ﾌﾗｸﾞ6
			out.write( "\"" + dataArr[i][72]  + "\",");						// 集計対象ﾌﾗｸﾞ7
			out.write( "\"" + dataArr[i][73]  + "\",");						// 集計対象ﾌﾗｸﾞ8
			out.write( "\"" + dataArr[i][74]  + "\",");						// 集計対象ﾌﾗｸﾞ9
			out.write( "\"" + dataArr[i][75]  + "\",");						// 集計対象ﾌﾗｸﾞ10
			out.write(        dataArr[i][76]  + ",");						// ﾘｰﾄﾞﾀｲﾑ
			out.write( "\"0\",");						// 返品不可ﾌﾗｸﾞ
			out.write( "\"" + dataArr[i][79]  + "\",");						// JANｺｰﾄﾞ
			out.write( "\"" + dataArr[i][80]  + "\",");						// 商品分類区分1
			out.write( "\"" + dataArr[i][81]  + "\",");						// 商品分類区分2
			out.write( "\"" + dataArr[i][82]  + "\",");						// 商品分類区分3
			out.write( "\"" + dataArr[i][83]  + "\",");						// 商品分類区分4
			out.write( "\"" + dataArr[i][88]  + "\",");						// 薬価調査ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][89]  + "\",");						// 薬価調査符号
			out.write(        dataArr[i][90]  + ",");						// 入り数
			out.write( "\"" + dataArr[i][91]  + "\",");						// 品目備考1
			out.write( "\"" + dataArr[i][92]  + "\",");						// 品目備考2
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
			out.write( "\"\",");						// ﾊﾞｰｺｰﾄﾞ区分
			out.write( "\"01\"");						// 軽減税率
			out.write(System.getProperty("line.separator"));
		}
		out.close();
		csvReader.close();

		Utils.saveMap(mapProduct, ConvertGCBPartnerData.PATH + "ProductAll.txt");
		System.out.println("Product  : " + mapProduct.size());
	}

}

// 0	品目ｺｰﾄﾞ
// 1	業界ｺｰﾄﾞ
// 2	親ｺｰﾄﾞ
// 3	色型ｺｰﾄﾞ
// 4	品目ｸﾗｽｺｰﾄﾞ
// 5	品目分類ｺｰﾄﾞ
// 6	人口歯色
// 7	人口歯ｻｲｽﾞ
// 8	ﾒｰｶｰｺｰﾄﾞ
// 9	ﾒｰｶｰ名
//10	社内ｺｰﾄﾞ
//11	品目名ｶﾅ
//12	略式名
//13	品目名1
//14	品目名2
//15	仕入先
//16	最終仕入単価
//17	最終仕入日
//18	一般卸単価1
//19	一般卸日付1
//20	一般卸単価2
//21	一般卸日付2
//22	医院価格1
//23	医院日付1
//24	医院価格2
//25	医院日付2
//26	特別価格1
//27	特別日付1
//28	特別価格2
//29	特別日付2
//30	患者価格1
//31	患者日付1
//32	患者価格2
//33	患者日付2
//34	粗利用単価
//35	経理分類
//36	社内分類
//37	親子
//38	薬1
//39	薬2
//40	値引区分
//41	値引率
//42	在庫区分
//43	前年売上数
//44	前年販売額
//45	前年仕入額
//46	当年売上数
//47	当年売上額
//48	当年仕入額
//49	作成日
//50	更新日
//51	検索1
//52	検索2
//53	親検索1
//54	親検索2
//55	親検索3
//56	削除区分
//57	受発注対象ﾌﾗｸﾞ
//58	中止年月日
//59	削除年月日
//60	修正ﾌﾗｸﾞ
//61	梱包単位数
//62	標準発注先
//63	標準発注先学納
//64	値引対象粗利率
//65	値引ﾊﾟﾀｰﾝ
//66	集計対象ﾌﾗｸﾞ
//67	集計対象ﾌﾗｸﾞ2
//68	集計対象ﾌﾗｸﾞ3
//69	集計対象ﾌﾗｸﾞ4
//70	集計対象ﾌﾗｸﾞ5
//71	集計対象ﾌﾗｸﾞ6
//72	集計対象ﾌﾗｸﾞ7
//73	集計対象ﾌﾗｸﾞ8
//74	集計対象ﾌﾗｸﾞ9
//75	集計対象ﾌﾗｸﾞ10
//76	ﾘｰﾄﾞﾀｲﾑ
//77	返品不可ﾌﾗｸﾞ
//78	区分1
//79	JANｺｰﾄﾞ
//80	商品分類区分1
//81	商品分類区分2
//82	商品分類区分3
//83	商品分類区分4
//84	商品分類区分5
//85	商品分類区分6
//86	自社ﾛｯﾄ管理区分
//87	ﾛｯﾄﾅﾝﾊﾞｰ
//88	薬価調査ｺｰﾄﾞ
//89	薬価調査符号
//90	入り数
//91	品目備考1
//92	品目備考2
//93	入力日付
//94	入力時間
//95	更新日付
//96	更新時間
//97	更新PG
//98	粗利用単価2
//99	粗利用日付1
//100	粗利用日付2
//101	組合せ商品区分
