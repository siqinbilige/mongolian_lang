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


public class ConvertGCNyuukinData {

	public static void main(String[] args) throws Exception {

		Map<String,String> mapDocNo = new HashMap<String,String>();
		Map<String,String> mapDocNoNotExists = new HashMap<String,String>();
		Map<String,String> mapBPartner = new HashMap<String,String>();
		Utils.loadMap(mapBPartner, ConvertGCBPartnerData.PATH + "BPartner.txt");

		FileInputStream input=new FileInputStream(ConvertGCBPartnerData.PATH + "NYUKIN.DAT");
		InputStreamReader inReader=new InputStreamReader(input, "MS932");
		CSVReader csvReader = new CSVReader(inReader,',','"',1);

		List<String[]> list = csvReader.readAll();

		// Convert to 2D array
		String[][] dataArr = new String[list.size()][];
		dataArr = list.toArray(dataArr);

		Writer out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(ConvertGCBPartnerData.PATH + "10_入金.csv"), "MS932"));
		for (int i = 0; i < dataArr.length; i++) {
		if( dataArr[i].length < 23 ) {
			continue;
		}
			for (int j = 0; j < dataArr[i].length; j++) {
				dataArr[i][j] = dataArr[i][j].trim();
			}

			if( !mapBPartner.containsKey( dataArr[i][5] ) ) {
				mapDocNoNotExists.put(dataArr[i][2], null);
			}
			
			if( mapDocNoNotExists.containsKey(dataArr[i][2]) ) {
				continue;
			}
			
			if( !mapDocNo.containsKey( dataArr[i][2] ) ) {
				if( mapDocNo.size() == 100 ) {
					break;
				}
				mapDocNo.put(dataArr[i][2], null);
			}

			out.write( "\"" + dataArr[i][0]   + "\",");						// 区分
			out.write( "\"" + dataArr[i][1]   + "\",");						// 伝票区分
			out.write( "\"" + dataArr[i][2]   + "\",");						// 伝票番号
			out.write( ""   + dataArr[i][3]   + "," );						// 行番号
			out.write( "\"" + dataArr[i][4]   + "\",");						// 伝票日付
			out.write( "\"" + dataArr[i][5]   + "\",");						// 取引先ｺｰﾄﾞ
			out.write( "\"01\",");						// 部課ｺｰﾄﾞﾞ
			out.write( "\"" + dataArr[i][9]  + "\",");						// 担当者ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][10]  + "\",");						// 領収書番号
			out.write( ""   + dataArr[i][11]  + "," );						// 請求分入金
			out.write( ""   + dataArr[i][12]  + "," );						// 請求時値引
			out.write( "\"" + dataArr[i][14]  + "\",");						// 手形№
			out.write( "\"" + dataArr[i][15]  + "\",");						// 備考
			out.write( "\"" + dataArr[i][16]  + "\",");						// 入力者
			out.write( "\"" + dataArr[i][17]  + "\",");						// 請求月
			out.write( "\"" + dataArr[i][19]  + "\",");						// 拠点ｺｰﾄﾞ
			out.write( "\"" + dataArr[i][22]  + "\"");						// 請求ﾌﾗｸﾞ
			out.write(System.getProperty("line.separator"));
		}
		out.close();
		csvReader.close();
	}

}

//　1	区分
//　2	伝票区分
//　3	伝票番号
//　4	行番号
//　5	伝票日付
//　6	取引先ｺｰﾄﾞ
//　7	取引先支店ｺｰﾄﾞ
//　8	取引先名
//　9	地区ｺｰﾄﾞ
//10	部課ｺｰﾄﾞ
//11	担当者ｺｰﾄﾞ
//12	領収書番号
//13	請求分入金
//14	請求時値引
//15	決済日
//16	手形№
//17	備考
//18	入力者
//19	請求月
//20	処理月
//21	拠点ｺｰﾄﾞ
//22	取引先更新F
//23	取引先2更新F
//24	担当者更新F
//25	請求ﾌﾗｸﾞ
//26	ﾁｪｯｸﾘｽﾄﾌﾗｸﾞ
//27	修正ﾌﾗｸﾞ
//28	送信ﾌﾗｸﾞ
//29	端末番号
//30	入力日
//31	入力時間
//32	更新日
//33	更新時間
//34	更新PG
