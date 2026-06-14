package org.mongol.lang.siqinbilige.tools.cyrillic;

import java.io.File;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.mongol.lang.siqinbilige.utils.DBUtils;

public class CollectCyrillicWordFromSite {

	private final static int TIME_OUT = 5 * 1000;
	private final static String USER_AGENT = "Mozilla/5.0 (Windows NT x.y; Win64; x64; rv:10.0) Gecko/20100101 Firefox/10.0";

	private static final String BASE_URL = "https://mongoltoli.mn/search.php?opt=1&word=";

	public static void main(String[] args) throws Exception {

		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			System.out.println( "Start..." );

			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD );
			stmt = conn.createStatement();

			int updated=0;
			PrintWriter out = new PrintWriter(new File("O:/HeYanLong/UpdateCyrillicMongol.sql"));

			rs = stmt.executeQuery("SELECT cyrillic FROM cyrillic_mongol WHERE is_correct=1 AND ( mongol IS NULL OR length(mongol) <= 0 );");
			while (rs.next()) {
				String cyrillic = rs.getString("cyrillic");
				System.out.println(cyrillic);
				String mongol = "";
				try {
					Document doc = Jsoup.connect(BASE_URL + cyrillic).timeout(TIME_OUT).userAgent(USER_AGENT).ignoreContentType(true).get();
				    Elements mongolInputs = doc.select("#uigarjin_tolgoi_useg_input");
				    for (Element input : mongolInputs) {
				    	if( input.val() != null && input.val().trim().length() > 0 ) {
				    		mongol = input.val().trim();
				    	}
			    	}
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}

			    if( mongol.length() > 0 ) {
			    	mongol = mongol.replaceAll("\u180A", "");
			    	mongol = mongol.replaceAll("\u180B", "");
			    	mongol = mongol.replaceAll("\u180C", "");
			    	mongol = mongol.replaceAll("\u180D", "");
			    	mongol = mongol.replaceAll("ᠠᠶᠢ", "ᠠᠢ");
			    	mongol = mongol.replaceAll("ᠡᠶᠢ", "ᠡᠢ");
			    	mongol = mongol.replaceAll("ᠣᠶᠢ", "ᠣᠢ");
			    	mongol = mongol.replaceAll("ᠤᠶᠢ", "ᠤᠢ");
			    	mongol = mongol.replaceAll("ᠧᠶᠢ", "ᠧᠢ");
					out.println( "UPDATE cyrillic_mongol SET mongol = '" + mongol + "' WHERE cyrillic='" + cyrillic + "';" );
					out.flush();
					updated++;
					System.out.println(mongol);
			    }
			}

			out.close();

			System.out.println( "Updated= " + updated );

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
