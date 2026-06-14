package org.mongol.lang.siqinbilige.tools.cyrillic;

import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import org.mongol.lang.siqinbilige.utils.DBUtils;
import org.mongol.lang.siqinbilige.utils.Utils;

public class ConvertCyrillicWords {

	private final static String SOURCE_FILE = "O:/HeYanLong/新华网外蒙新闻(20191229)（未转化）.txt";
	private final static String TARGET_FILE = "O:/HeYanLong/新华网外蒙新闻(20191229)（未转化）_2.txt";
	private final static Map<String,String> map = new HashMap<String,String>();
	private final static Map<String,String> mapUpper = new HashMap<String,String>();

	/**
	 * @param args
	 * @throws Exception
	 */
	public static void main(String[] args) throws Exception {

		loadMapFromDB( map );
		loadMapUpperFromDB( mapUpper );
		Map<String,String> newMap = new HashMap<String,String>();

		BufferedReader reader = new BufferedReader(new FileReader(SOURCE_FILE));
		String text = null;
		int i = 0;
		while ((text = reader.readLine()) != null) {
			String cyrillic = text.toLowerCase().trim();
			String mongol = "";
			if ( map.containsKey( cyrillic ) ) {
				mongol = map.get(cyrillic);
				if( mongol != null && mongol.trim().length() > 0 ) {
					newMap.put(cyrillic, mongol);
					i++;
				}
			}
		
			cyrillic = text.toUpperCase().trim();
			mongol = "";
			if ( mapUpper.containsKey( cyrillic ) ) {
				mongol = mapUpper.get(cyrillic);
				if( mongol != null && mongol.trim().length() > 0 ) {
					newMap.put(cyrillic, mongol);
					i++;
				}
			}
		}
		reader.close();

		Utils.saveMap(newMap, TARGET_FILE);
		
		System.out.println("words="+i);
	}

	private static void loadMapFromDB( Map <String,String> map  ) throws Exception {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			Class.forName(DBUtils.DB_DRIVER);
			conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
			stmt = conn.createStatement();
			rs = stmt.executeQuery("SELECT cyrillic,mongol FROM cyrillic_mongol WHERE mongol IS NOT NULL ");
			while (rs.next()) {
				map.put(rs.getString("cyrillic"), rs.getString("mongol"));
			}
		} finally {
			if (rs != null)
				rs.close();
			if (stmt != null)
				stmt.close();
			if (conn != null)
				conn.close();
		}
	}
	
	private static void loadMapUpperFromDB( Map <String,String> map  ) throws Exception {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			Class.forName(DBUtils.DB_DRIVER);
			conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
			stmt = conn.createStatement();
			rs = stmt.executeQuery("SELECT cyrillic_short,mongol FROM cyrillic_mongol_abbreviation WHERE mongol IS NOT NULL ");
			while (rs.next()) {
				map.put(rs.getString("cyrillic_short"), rs.getString("mongol"));
			}
		} finally {
			if (rs != null)
				rs.close();
			if (stmt != null)
				stmt.close();
			if (conn != null)
				conn.close();
		}
	}
	
}
