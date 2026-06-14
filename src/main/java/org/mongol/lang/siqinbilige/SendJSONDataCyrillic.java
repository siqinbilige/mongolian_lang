package org.mongol.lang.siqinbilige;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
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
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class SendJSONDataCyrillic {

	public static void main(String[] args) {

		List<String> lineList = new ArrayList<String>();
        try {
            FileReader reader = new FileReader("O:/HeYanLong/json_cyrillic.txt");
            BufferedReader bufferedReader = new BufferedReader(reader);
 
            String line;
 
            while ((line = bufferedReader.readLine()) != null) {
        		lineList.add(line);
            }
            reader.close();
 
        } catch (IOException e) {
            e.printStackTrace();
        }

		Map<String, Object> map = new HashMap<String, Object>();
		map.put("US", "HeYanLong");
		map.put("PW", "1234567890");
		map.put("LN", lineList);

        String json = "";
	    ObjectMapper objectMapper = new ObjectMapper();
	    try {
	        json = objectMapper.writeValueAsString(map);
	        //System.out.println(json.toString());
	    } catch (JsonProcessingException e) {
	        e.printStackTrace();
	    }

	    HttpURLConnection con = null;
        StringBuffer result = new StringBuffer();
        try {

            URL url = new URL("http://163.139.169.92:8085/cyrillictomongol/service/cyrillictomongol/");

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
                // System.out.println(result.toString());
                bufReader.close();
                inReader.close();
                in.close();

                try {
                    FileWriter writer = new FileWriter("O:/HeYanLong/json_cyrillic2.txt", true);
                    BufferedWriter bufferedWriter = new BufferedWriter(writer);
         
	                ObjectMapper mapper = new ObjectMapper();
                    //Convert Map to JSON
                    map = mapper.readValue(result.toString(), new TypeReference<Map<String, Object>>(){});
            		List<String> ll = (List<String>)map.get("LN");
            		for (String string : ll) {
                        bufferedWriter.write(string);
                        bufferedWriter.newLine();
					}

	                bufferedWriter.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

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
