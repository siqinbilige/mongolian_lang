package org.mongol.lang.siqinbilige;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class SendJSONData {

	public static void main(String[] args) {

		List<Map<String,String>> wordList = new ArrayList<Map<String,String>>();
		Map<String, String> wordMap = new HashMap<String, String>();
		wordMap.put("GP", "111,111");
		wordMap.put("SC", "");
		wordMap.put("DC", "");
		wordMap.put("CN", "");
		wordMap.put("DC1", "");
		wordList.add(wordMap);
		wordMap = new HashMap<String, String>();
		wordMap.put("GP", "222,222");
		wordMap.put("SC", "");
		wordMap.put("DC", "");
		wordMap.put("CN", "");
		wordMap.put("DC1", "");
		wordList.add(wordMap);
		Map<String, Object> lineMap = new HashMap<String, Object>();
		lineMap.put("NM", "1");
		lineMap.put("WD", wordList);
		List<Map<String,Object>> lineList = new ArrayList<Map<String,Object>>();
		lineList.add(lineMap);
		lineList.add(lineMap);
		lineList.add(lineMap);
		lineList.add(lineMap);
		lineList.add(lineMap);
		lineList.add(lineMap);
		lineList.add(lineMap);
		lineList.add(lineMap);
		lineList.add(lineMap);
		lineList.add(lineMap);
		lineList.add(lineMap);
		lineList.add(lineMap);
		lineList.add(lineMap);
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("US", "FangZhengShuBan");
		map.put("PW", "1234567890");
		map.put("LX", "FZSB");
		map.put("FN", "test.txt");
		map.put("PN", "0");
		map.put("LN", lineList);

		String json = "";
	    ObjectMapper objectMapper = new ObjectMapper();
	    try {
	        json = objectMapper.writeValueAsString(map);
	        System.out.println(json.toString());
	    } catch (JsonProcessingException e) {
	        e.printStackTrace();
	    }

	    HttpURLConnection con = null;
        StringBuffer result = new StringBuffer();
        try {

            // URL url = new URL("http://163.139.169.92:8083/mwc/FZToUnicode");
        	
            // URL url = new URL("http://163.139.169.92:8085/fzsb/service/puatounicode/fzsb");
        	//URL url = new URL("http://163.44.43.90:8980/mongollang/service/puatounicode/fzsb");
            // URL url = new URL("http://dayaar.com.cn:9090/service/puatounicode/fzsb");
        	//URL url = new URL("http://163.139.169.92:8083/service/puatounicode/fzsb");
            URL url = new URL("http://localhost:8083/mongollang/service/puatounicode/fzsb");

            con = (HttpURLConnection) url.openConnection();
            // HTTPリクエストコード
            con.setDoOutput(true);
            con.setRequestMethod("POST");
            // データがJSONであること、エンコードを指定する
            con.setRequestProperty("Content-Type", "application/JSON; charset=utf-8");
            // POSTデータの長さを設定
            con.setRequestProperty("Content-Length", String.valueOf(json.length()));
            // リクエストのbodyにJSON文字列を書き込む
            OutputStreamWriter out = new OutputStreamWriter(con.getOutputStream());
            out.write(json);
            out.flush();
            con.connect();

            // HTTPレスポンスコード
            final int status = con.getResponseCode();
            if (status == HttpURLConnection.HTTP_OK) {
                // 通信に成功した
                // テキストを取得する
                final InputStream in = con.getInputStream();
                String encoding = con.getContentEncoding();
                if (null == encoding) {
                    encoding = "UTF-8";
                }
                final InputStreamReader inReader = new InputStreamReader(in, encoding);
                final BufferedReader bufReader = new BufferedReader(inReader);
                String line = null;
                // 1行ずつテキストを読み込む
                while ((line = bufReader.readLine()) != null) {
                    result.append(line);
                }
                System.out.println(result.toString());
                bufReader.close();
                inReader.close();
                in.close();
            } else {
                // 通信が失敗した場合のレスポンスコードを表示
                System.out.println(status);
            }

        } catch (Exception e1) {
            e1.printStackTrace();
        } finally {
            if (con != null) {
                // コネクションを切断
                con.disconnect();
            }
        }

	}

}
