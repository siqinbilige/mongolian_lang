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


public class ConvertGCSiireData2 {

	public static void main(String[] args) throws Exception {

		Map<String,String> mapDocNo = new HashMap<String,String>();
		Map<String,String> mapDocNoNotExists = new HashMap<String,String>();
		Map<String,String> mapProduct = new HashMap<String,String>();
		Map<String,String> mapBPartner = new HashMap<String,String>();
		Map<String,String> mapProductAll = new HashMap<String,String>();


		Utils.loadMap(mapProduct, ConvertGCBPartnerData.PATH + "Product.txt");
		Utils.loadMap(mapProductAll, ConvertGCBPartnerData.PATH + "ProductAll.txt");
		Utils.loadMap(mapBPartner, ConvertGCBPartnerData.PATH + "BPartner.txt");

		FileInputStream input=new FileInputStream(ConvertGCBPartnerData.PATH + "SIIRE.DAT");
		InputStreamReader inReader=new InputStreamReader(input, "MS932");
		CSVReader csvReader = new CSVReader(inReader,',','"',1);

		List<String[]> list = csvReader.readAll();

		// Convert to 2D array
		String[][] dataArr = new String[list.size()][];
		dataArr = list.toArray(dataArr);

		Writer out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(ConvertGCBPartnerData.PATH + "09_仕入.csv"), "MS932"));
		for (int i = 0; i < dataArr.length; i++) {
		if( dataArr[i].length < 69 ) {
			continue;
		}
			for (int j = 0; j < dataArr[i].length; j++) {
				dataArr[i][j] = dataArr[i][j].trim();
			}

			if( !mapProductAll.containsKey( dataArr[i][15] ) ) {
				mapDocNoNotExists.put(dataArr[i][0], null);
			}

			if( mapDocNoNotExists.containsKey(dataArr[i][0]) ) {
				continue;
			}

			if( !mapProduct.containsKey( dataArr[i][15] ) ) {
				mapProduct.put(dataArr[i][15], null);
			}
			
			if( !mapBPartner.containsKey( dataArr[i][7] ) ) {
				mapBPartner.put(dataArr[i][7], null);
			}

			if( !mapDocNo.containsKey( dataArr[i][0] ) ) {
				if( mapDocNo.size() == 100 ) {
					break;
				}
				mapDocNo.put(dataArr[i][0], null);
			}

			out.write( "\"" + dataArr[i][0]   + "\",");						// 伝票日付
			out.write( "\"" + dataArr[i][1]   + "\",");						// 伝票番号
			out.write( ""   + dataArr[i][2]   + "," );						// 行番号
			out.write( "\"" + dataArr[i][3]   + "\",");						// 伝区
			// out.write( "\"" + dataArr[i][6]   + "\",");						// 部課ｺｰﾄﾞﾞ
			out.write( "\"01\",");						// 部課ｺｰﾄﾞﾞ
			out.write( "\"" + dataArr[i][7]   + "\",");						// 取引先ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][11]  + "\",");						// 担当者ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][13]  + "\",");						// 入力者ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][17]  + "\",");						// 業界ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][16]  + "\",");						// 品目名
			out.write( "\"" + dataArr[i][20]  + "\",");						// ﾒｰｶｰｺｰﾄﾞ
			out.write( "\"" + dataArr[i][21]  + "\",");						// ﾒｰｶｰ名
			out.write( "\"" + dataArr[i][22]  + "\",");						// 経理区分
			out.write( "\"" + dataArr[i][23]  + "\",");						// 社内区分
			out.write( ""   + dataArr[i][25]  + "," );						// 入荷数
			out.write( ""   + dataArr[i][26]  + "," );						// 単価
			out.write( "," );						// 消費税
			out.write( ""   + dataArr[i][28]  + "," );						// 原価
			out.write( "\"" + dataArr[i][30]  + "\",");						// 備考
			out.write( "\"" + dataArr[i][33]  + "\",");						// ﾛｯﾄ
			out.write( "\"" + dataArr[i][39]  + "\",");						// 直送先
			out.write( "\"" + dataArr[i][40]  + "\",");						// ｵｰﾀﾞｰ番号
			out.write( "\"" + dataArr[i][41]  + "\",");						// 製造ﾛｯﾄ№
			out.write( "\"" + dataArr[i][50]  + "\",");						// 保証期限日
			out.write( "\"" + dataArr[i][52]  + "\",");						// 入荷日
			out.write( "\"" + dataArr[i][53]  + "\",");						// 支払月
			String date = dataArr[i][64].replace(" ", "0").trim();
			String time = dataArr[i][65].replace(" ", "0").trim();
			if( time.length() > 0 ) {
				if(time.length() == 5) {
					date += "0" + time;
				} else {
					date += time;
				}
			} else {
				date += "000000";
			}
			out.write( "\"" + date + "\"");						// 入力日 + 入力時間
			out.write(System.getProperty("line.separator"));
		}
		out.close();
		csvReader.close();

		Utils.saveMap(mapBPartner, ConvertGCBPartnerData.PATH + "BPartner.txt");
		System.out.println("BPartner : " + mapBPartner.size());
		Utils.saveMap(mapProduct, ConvertGCBPartnerData.PATH + "Product.txt");
		System.out.println("Product  : " + mapProduct.size());
	
	}

}

// 1	伝票日付
// 2	伝票番号
// 3	行番号
// 4	伝区
// 5	仕入区
// 6	入庫区
// 7	部課ｺｰﾄﾞ
// 8	取引先ｺｰﾄﾞ
// 9	取引先名
//10	取引先支店ｺｰﾄﾞ
//11	相手番号
//12	担当者ｺｰﾄﾞ
//13	地区ｺｰﾄﾞ
//14	入力者ｺｰﾄﾞ
//15	ｺｰﾄﾞ区分
//16	品目ｺｰﾄﾞ
//17	品目名
//18	業界ｺｰﾄﾞ
//19	親ｺｰﾄﾞ
//20	色型ｺｰﾄﾞ
//21	ﾒｰｶｰｺｰﾄﾞ
//22	ﾒｰｶｰ名
//23	経理区分
//24	社内区分
//25	発注数
//26	入荷数
//27	単価
//28	金額
//29	原価
//30	出荷数
//31	備考
//32	親子
//33	品目ｸﾗｽｺｰﾄﾞ
//34	ﾛｯﾄ
//35	薬1
//36	薬2
//37	在庫区分
//38	品目名1
//39	品目名2
//40	直送先
//41	ｵｰﾀﾞｰ番号
//42	製造ﾛｯﾄ№
//43	JANｺｰﾄﾞ
//44	商品分類区分1
//45	商品分類区分2
//46	商品分類区分3
//47	商品分類区分4
//48	商品分類区分5
//49	商品分類区分6
//50	自社ﾛｯﾄ管理区分
//51	保証期限日
//52	連続番号
//53	入荷日
//54	支払月
//55	処理月
//56	入荷ﾌﾗｸﾞ
//57	仕入ﾌﾗｸﾞ
//58	支払ﾌﾗｸﾞ
//59	売上計上F
//60	修正ﾌﾗｸﾞ
//61	送信ﾌﾗｸﾞ
//62	計算用数量
//63	計算用金額
//64	端末番号
//65	入力日
//66	入力時間
//67	更新日
//68	更新時間
//69	更新PG
//70	定価
//71	組合せ商品区分
