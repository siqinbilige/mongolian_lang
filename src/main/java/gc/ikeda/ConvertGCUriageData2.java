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


public class ConvertGCUriageData2 {

	public static void main(String[] args) throws Exception {

		Map<String,String> mapDocNo = new HashMap<String,String>();
		Map<String,String> mapDocNoNotExists = new HashMap<String,String>();
		Map<String,String> mapProduct = new HashMap<String,String>();
		Map<String,String> mapProductAll = new HashMap<String,String>();
		Map<String,String> mapBPartner = new HashMap<String,String>();

		Utils.loadMap(mapProductAll, ConvertGCBPartnerData.PATH + "ProductAll.txt");

		FileInputStream input=new FileInputStream(ConvertGCBPartnerData.PATH + "URIAGE.DAT");
		InputStreamReader inReader=new InputStreamReader(input, "MS932");
		CSVReader csvReader = new CSVReader(inReader,',','"',1);

		List<String[]> list = csvReader.readAll();

		// Convert to 2D array
		String[][] dataArr = new String[list.size()][];
		dataArr = list.toArray(dataArr);

		Writer out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(ConvertGCBPartnerData.PATH + "08_売上.csv"), "MS932"));
		for (int i = 0; i < dataArr.length; i++) {
			if( dataArr[i].length < 108 ) {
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
			
			if( !mapDocNo.containsKey( dataArr[i][0] ) ) {
				if( mapDocNo.size() == 100 ) {
					break;
				}
				mapDocNo.put(dataArr[i][0], null);
			}
			
			out.write( "\"" + dataArr[i][0].replaceAll(" ", "0")   + "\",");// 伝票日付
			out.write( "\"" + dataArr[i][1]   + "\",");						// 伝票番号
			out.write( ""   + dataArr[i][2]   + "," );						// 行番号
			out.write( "\"" + dataArr[i][3]   + "\",");						// 伝区
			out.write( "\"" + dataArr[i][4]   + "\",");						// 取引先ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][7]   + "\",");						// 担当者ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][8]   + "\",");						// 部課ｺｰﾄﾞﾞ
			out.write( "\"\",");						// 請求先ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][10]  + "\",");						// 入力者ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][14]  + "\",");						// 品目名
			out.write( "\"" + dataArr[i][15]  + "\",");						// 業界ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][19]  + "\",");						// ﾒｰｶｰｺｰﾄﾞ
			out.write( "\"" + dataArr[i][20]  + "\",");						// ﾒｰｶｰ名
			out.write( "\"" + dataArr[i][21]  + "\",");						// 経理区分
			out.write( "\"" + dataArr[i][22]  + "\",");						// 社内区分
			out.write( ""   + dataArr[i][25]  + "," );						// 出荷数
			out.write( ""   + dataArr[i][26]  + "," );						// 単価
			out.write( "," );						// 消費税
			out.write( ""   + dataArr[i][28]  + "," );						// 原価
			out.write( ""   + dataArr[i][29]  + "," );						// 定価
			out.write( "\"" + dataArr[i][31]  + "\",");						// 備考
			out.write( "\"" + dataArr[i][32]  + "\",");						// ﾛｯﾄ
			out.write( "\"" + dataArr[i][43]  + "\",");						// 納品日
			out.write( "\"" + dataArr[i][44]  + "\",");						// 請求月
			out.write( "\"" + dataArr[i][46]  + "\",");						// 受注番号
			out.write( "\"" + dataArr[i][47]  + "\",");						// 受注行番号
			out.write( "\"" + dataArr[i][49]  + "\",");						// 伝票単位備考
			out.write( "\"" + dataArr[i][52]  + "\",");						// 値引区分
			out.write( ""   + dataArr[i][58]  + "," );						// 一般卸単価
			out.write( "," );						// 標準売価
			out.write( "\"" + dataArr[i][67]  + "\",");						// 保証期限日
			out.write( "\"" + dataArr[i][69]  + "\",");						// 拠点ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][88] + "\",");						// 請求ﾌﾗｸﾞ
			String date = dataArr[i][91].replaceAll(" ", "0").trim();
			String time = dataArr[i][92].replaceAll(" ", "0").trim();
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

			if( !mapBPartner.containsKey( dataArr[i][4] ) ) {
				mapBPartner.put(dataArr[i][4], null);
			}
			if( !mapProduct.containsKey( dataArr[i][15] ) ) {
				mapProduct.put(dataArr[i][15], null);
			}
		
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
// 5	取引先ｺｰﾄﾞ
// 6	取引先支店ｺｰﾄﾞ
// 7	取引先名
// 8	担当者ｺｰﾄﾞ
// 9	部課ｺｰﾄﾞ
//10	地区ｺｰﾄﾞ
//11	入力者ｺｰﾄﾞ
//12	ｺｰﾄﾞ区分
//13	入力ｺｰﾄﾞ
//14	品目ｺｰﾄﾞ
//15	品目名
//16	業界ｺｰﾄﾞ
//17	社内ｺｰﾄﾞ
//18	親ｺｰﾄﾞ
//19	色型ｺｰﾄﾞ
//20	ﾒｰｶｰｺｰﾄﾞ
//21	ﾒｰｶｰ名
//22	経理区分
//23	社内区分
//24	品目ｸﾗｽｺｰﾄﾞ
//25	値引
//26	出荷数
//27	単価
//28	金額
//29	原価
//30	定価
//31	患者価格
//32	備考
//33	ﾛｯﾄ
//34	品目ｶﾅ
//35	金額計
//36	値引額
//37	定価表示
//38	薬1
//39	薬2
//40	親子
//41	価格区分
//42	契約区分
//43	在庫区分
//44	納品日
//45	請求月
//46	処理月
//47	受注番号
//48	受注行番号
//49	送信ﾌﾗｸﾞ
//50	伝票単位備考
//51	得意先識別
//52	企画ﾌﾗｸﾞ
//53	値引区分
//54	消費税端数区分
//55	業態区分
//56	伝区名
//57	品目名1
//58	品目名2
//59	一般卸単価
//60	JANｺｰﾄﾞ
//61	商品分類区分1
//62	商品分類区分2
//63	商品分類区分3
//64	商品分類区分4
//65	商品分類区分5
//66	商品分類区分6
//67	自社ﾛｯﾄ管理区分
//68	保証期限日
//69	連続番号
//70	拠点ｺｰﾄﾞ
//71	拠点在庫ﾌﾗｸﾞ
//72	郵便番号
//73	住所1
//74	住所2
//75	電話
//76	預りﾌｧｲﾙ区分
//77	預り売上番号
//78	預り売上行番
//79	預り受注番号
//80	預り受注行番
//81	計算用数1
//82	計算用数2
//83	計算用金額
//84	計算用粗利
//85	在庫更新F
//86	取引先更新F
//87	担当者更新F
//88	品目実績更新F
//89	請求ﾌﾗｸﾞ
//90	売上発生区分
//91	端末番号
//92	入力日
//93	入力時間
//94	更新日
//95	更新時間
//96	更新PG
//97	倉庫ｺｰﾄﾞ
//98	発注ﾅﾝﾊﾞｰ
//99	届け先ｺｰﾄﾞ
//100	届け先名
//101	受払更新F
//102	組合せ商品区分
//103	相手発注番号
//104	EDI出力区分
//105	EDI送信ﾌﾗｸﾞ
//106	EDI送信日付
//107	EDI送信時間
//108	EDI連番
//109	排他ﾌﾗｸﾞ
