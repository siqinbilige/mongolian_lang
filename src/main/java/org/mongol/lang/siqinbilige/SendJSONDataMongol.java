package org.mongol.lang.siqinbilige;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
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

public class SendJSONDataMongol {

	public static String SERVICE_URL = "http://localhost:8083/mongollang/service/correctmongol/";

//	public static String PATH = "T:/download/MenkSoft";
//	public static String TYPE = "MENKSOFT_TO_MONGOL";

	public static String PATH = "O:/Documents/SainBilige";
	public static String TYPE = "SAINBILIG_TO_MONGOL";

	public static int PER_LINES = 30;

	public static void main(String[] args) throws Exception {

		readAll(PATH);

		System.out.println( "End.");

	}

	private static void readAll( String path ) throws Exception {

		File folder = new File(path);
		File[] listOfFiles = folder.listFiles();
		for (int j = 0; j < listOfFiles.length; j++) {
			if ( listOfFiles[j].isFile() && listOfFiles[j].getName().endsWith(".txt") ) {
				System.out.println( listOfFiles[j].getPath() );
				BufferedReader reader = new BufferedReader(new FileReader(listOfFiles[j]));
				String text = null;
				List<String> lineList = new ArrayList<String>();
				while ((text = reader.readLine()) != null) {
					lineList.add(text);
					if( lineList.size() >= PER_LINES ) {
						convert( lineList, TYPE );
						lineList.clear();
					}
				}
				if( lineList.size() > 0 ) {
					convert( lineList, TYPE );
					lineList.clear();
				}
				reader.close();
			} else if (listOfFiles[j].isDirectory() ) {
				readAll( listOfFiles[j].getPath() );
			}
		}
	}

	@SuppressWarnings("unchecked")
	private static List<String> convert(List<String> list, String type) {

		List<String> lineList = new ArrayList<String>();

		Map<String, Object> map = new HashMap<String, Object>();
		map.put("US", "FangZhengShuBan");
		map.put("PW", "1234567890");
		map.put("ST", type);
		map.put("LN", list);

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

            URL url = new URL(SERVICE_URL);

            con = (HttpURLConnection) url.openConnection();

            con.setDoOutput(true);
            con.setRequestMethod("POST");
            con.setRequestProperty("Content-Type", "application/JSON; charset=utf-8");
            con.setRequestProperty("Content-Length", String.valueOf(json.length()));
            OutputStreamWriter out = new OutputStreamWriter(con.getOutputStream());
            out.write(json);
            out.flush();
            con.connect();

            final int status = con.getResponseCode();
            if (status == HttpURLConnection.HTTP_OK) {
                final InputStream in = con.getInputStream();
                String encoding = con.getContentEncoding();
                if (null == encoding) {
                    encoding = "UTF-8";
                }
                final InputStreamReader inReader = new InputStreamReader(in, encoding);
                final BufferedReader bufReader = new BufferedReader(inReader);
                String line = null;

                while ((line = bufReader.readLine()) != null) {
                    result.append(line);
                }
//                System.out.println(result.toString());
                bufReader.close();
                inReader.close();
                in.close();

                try {
	                ObjectMapper mapper = new ObjectMapper();
                    map = mapper.readValue(result.toString(), new TypeReference<Map<String, Object>>(){});
                    lineList = (List<String>)map.get("LN");
                } catch (IOException e) {
                    e.printStackTrace();
                }

            } else {
                System.out.println(status);
            }

        } catch (Exception e1) {
            e1.printStackTrace();
        } finally {
            if (con != null) {
                con.disconnect();
            }
        }

        return lineList;
	}

}
