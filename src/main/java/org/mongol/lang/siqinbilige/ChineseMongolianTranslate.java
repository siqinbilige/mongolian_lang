package org.mongol.lang.siqinbilige;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.mongol.lang.siqinbilige.utils.MenksoftToDelehi213;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ChineseMongolianTranslate {

	public static void main(String[] args) {

		Map<String, String> map = new HashMap<String, String>();
		map.put("appKey", "SLMBA474OO27NSQ20ALDSCF70QDTP895");
		map.put("appSecret", "F7WIXOZ6BBFA5I3YW8KQQFQTKGAKYT5Q");
		map.put("from", "zh");
		map.put("to", "mw");
		map.put("content", "第二次历史性飞跃始于马克思主义在工人运动中传播，完成于第二次世界大战后十几个社会主义国家的建立。19世纪末20世纪初，列宁把马克思主义运用于俄国实践，把马克思主义推进到了一个新的阶段——列宁主义阶段。此后，斯大林建立了第一个社会主义模式——苏联模式。第二次世界大战后十几个社会主义国家的兴起，特别是中国共产党把科学社会主义理论创造性地运用于中国革命的实际，产生了毛泽东思想、邓小平理论、三个代表重要思想、科学发展观等极大丰富了科学社会主义。   ");

		String json = "";
	    ObjectMapper objectMapper = new ObjectMapper();
	    try {
	        json = objectMapper.writeValueAsString(map);
//	        System.out.println(json.toString());
	    } catch (JsonProcessingException e) {
	        e.printStackTrace();
	    }

	    HttpURLConnection con = null;
        StringBuffer result = new StringBuffer();
        try {
        	URL url = new URL("http://218.241.146.90:8888/translate/api/trans");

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
                System.out.println(MenksoftToDelehi213.convert(result.toString()));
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
