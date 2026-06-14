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


public class ConvertGCBPartnerData2 {

	public static String PATH = "O:/GCDL/池田Data20200805/";

	public static void main(String[] args) throws Exception {

		Map<String,String> mapBPartner = new HashMap<String,String>();
		Utils.loadMap(mapBPartner, PATH + "BPartner.txt");

		FileInputStream input=new FileInputStream(PATH + "TORI.DAT");
		InputStreamReader inReader=new InputStreamReader(input, "MS932");
		CSVReader csvReader = new CSVReader(inReader,',','"',1);

		List<String[]> list = csvReader.readAll();

		// Convert to 2D array
		String[][] dataArr = new String[list.size()][];
		dataArr = list.toArray(dataArr);

		Writer out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(ConvertGCBPartnerData2.PATH + "03_取引先.csv"), "MS932"));
		for (int i = 0; i < dataArr.length; i++) {
			for (int j = 0; j < dataArr[i].length; j++) {
				dataArr[i][j] = dataArr[i][j].trim();
			}
			if( dataArr[i].length < 62 ) {
				continue;
			}

			if( !mapBPartner.containsKey( dataArr[i][1] ) ) {
				continue;
			}

			out.write( "\"" + dataArr[i][0]   + "\",");						// 区分
			out.write( "\"" + dataArr[i][1]   + "\",");						// 取引先ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][3]   + "\",");						// 取引先名
			out.write( "\"" + dataArr[i][5]   + "\",");						// 取引先ｶﾅ
			out.write( "\"" + dataArr[i][6]   + "\",");						// 郵便番号
			out.write( "\"" + dataArr[i][7]   + "\",");						// 住所1
			out.write( "\"" + dataArr[i][8]   + "\",");						// 住所2
			out.write( "\"" + dataArr[i][9]   + "\",");						// 電話番号
			out.write( "\"" + dataArr[i][10]  + "\",");						// FAX番号
			out.write( ",");							// 与信限度額
			out.write( "\"\",");						// 与信取りまとめ
			out.write(        dataArr[i][11]  + ",");						// 締日
			out.write( "\"" + dataArr[i][15]  + "\",");						// 担当者コード
			out.write( "\"\",");						// 担当者コード2
			out.write( "\"" + dataArr[i][16]  + "\",");						// 部課コード
			out.write( "\"" + dataArr[i][17]  + "\",");						// 地区コード
			out.write( "\"" + dataArr[i][19]  + "\",");						// 定価表示
			out.write( "\"" + dataArr[i][20]  + "\",");						// 業態区分
			out.write( "\"" + dataArr[i][22]  + "\",");						// 単価端数区分
			out.write( "\"" + dataArr[i][21]  + "\",");						// 消費税計算区分(単価選択)
			out.write( "\"" + dataArr[i][23]  + "\",");						// 消費税端数区分
			out.write( "\"\",");						// 集計グループ
			out.write( "\"" + dataArr[i][37]  + "\",");						// 削除区分
			out.write( "\"" + dataArr[i][53]  + "\",");						// 学納区分
			out.write( "\"" + dataArr[i][54]  + "\",");						// 得意先識別
			out.write( "\"" + dataArr[i][55]  + "\",");						// 出荷元企業コード
			out.write( "\"" + dataArr[i][56]  + "\",");						// 出荷元企業枝番
			out.write( "\"" + dataArr[i][57]  + "\",");						// 欠品出力サイクル1
			out.write( "\"" + dataArr[i][58]  + "\",");						// 欠品出力サイクル2
			out.write( "\"" + dataArr[i][59]  + "\",");						// 欠品出力サイクル3
			out.write( "\"" + dataArr[i][60]  + "\",");						// 欠品出力サイクル4
			out.write( "\"" + dataArr[i][61]  + "\",");						// 拠点コード
			out.write( "\"\",");						// 地区2
			out.write( "\"\",");						// 備考
			out.write( "\"\",");						// 特別価格使用区分
			out.write( "\"\",");						// 請求先コード
			out.write( "\"\",");						// 予備01
			out.write( "\"\",");						// 予備02
			out.write( "\"\",");						// SORTKEY
			out.write( "\"\",");						// 入力日付
			out.write( "\"\",");						// 入力時間
			out.write( "\"\",");						// 更新日付
			out.write( "\"\",");						// 更新時間
			out.write( "\"\",");						// 請求書社版
			out.write( "\"\",");						// 予備13
			out.write( "\"\",");						// 予備14
			out.write( "\"\",");						// 予備15
			out.write( "\"\",");						// EDI取引区分
			out.write( "\"\",");						// EDI取引コード
			out.write( "\"\",");						// EDI出力区分
			out.write( "\"\",");						// EDI使用コード区分
			out.write( ",");							// 訪問順
			out.write( "\"\",");						// 患者価格表示区分
			out.write( "\"\",");						// 使用クレジット会社
			out.write( "\"\",");						// 納品書社名

			if( "2".equals(dataArr[i][0]) ) {
				out.write( "\"1\",");						// 支払条件 TODO
				out.write( "\"25\",");						// 支払日 TODO
			} else if( "1".equals(dataArr[i][0]) ){
				out.write( "\"1\",");						// 支払条件 TODO
				out.write( "\"10\",");						// 支払日 TODO
			} else {
				out.write( "\"\",");						// 支払条件
				out.write( "\"\",");						// 支払日
			}

			out.write( "\"\",");						// 毒劇
			out.write( "\"\",");						// 高度管理１
			out.write( "\"\",");						// 本店取引先
			out.write( "\"\"");							// 後値引区分
			out.write(System.getProperty("line.separator"));
		}
		out.close();
		csvReader.close();
	}

}

// 0	区分
// 1	取引先ｺｰﾄﾞ
// 2	取引先支店ｺｰﾄﾞ
// 3	取引先名
// 4	略式名
// 5	取引先ｶﾅ
// 6	郵便番号
// 7	住所1
// 8	住所2
// 9	電話番号
//10	FAX番号
//11	与信限度額
//12	与信取りまとめ
//13	締日
//14	処理月
//15	処理開始日
//16	処理終了日
//17	担当者ｺｰﾄﾞ
//18	担当者ｺｰﾄﾞ2
//19	部課ｺｰﾄﾞ
//20	地区ｺｰﾄﾞ
//21	価格区分
//22	定価表示
//23	業態区分
//24	単価端数区分
//25	消費税計算区分
//26	消費税端数区分
//27	集計ｸﾞﾙｰﾌﾟ
//28	値引率1
//29	値引率2
//30	値引率3
//31	値引率4
//32	値引率5
//33	値引率6
//34	値引率7
//35	値引率8
//36	値引率9
//37	値引率10
//38	値引率11
//39	値引率12
//40	削除区分
//41	入金額
//42	前月値引
//43	前月繰越
//44	当月売上
//45	当月返品
//46	当月値引
//47	純売上
//48	当月消費税
//49	当月請求
//50	当月実績
//51	現金入金
//52	小切手入金
//53	振込入金
//54	手形入金
//55	相殺入金
//56	その他入金
//57	学納区分
//58	得意先識別
//59	出荷元企業ｺｰﾄﾞ
//60	出荷元企業枝番
//61	欠品出力ｻｲｸﾙ1
//62	欠品出力ｻｲｸﾙ2
//63	欠品出力ｻｲｸﾙ3
//64	欠品出力ｻｲｸﾙ4
//65	拠点ｺｰﾄﾞ
//66	地区2
//67	備考
//68	特別価格使用区分
//69	期間限定特別単価
//70	請求先ｺｰﾄﾞ
//71	予備01
//72	予備02
//73	予備03
//74	SORTKEY
//75	端末番号
//76	入力日付
//77	入力時間
//78	更新日付
//79	更新時間
//80	更新PG
//81	請求書社版
//82	予備11
//83	予備12
//84	予備13
//85	予備14
//86	予備15
//87	EDI取引区分
//88	EDI取引ｺｰﾄﾞ
//89	EDI出力区分
//90	EDI使用ｺｰﾄﾞ区分
//91	未処理件数
//92	CD識別
//93	訪問順
//94	患者価格表示区分
//95	使用ｸﾚｼﾞｯﾄ会社
//96	取引先ｺｰﾄﾞ末尾
//97	納品書社名
//98	支払条件
//99	支払日
//100	毒劇
//101	高度管理1
//102	高度管理2
//103	高度管理3
//104	高度管理4
//105	翌処理月
//106	翌月終了日
//107	本店取引先
//108	後値引区分
//109	強調値引対象区分
//110	強調値引率
//111	CODE
