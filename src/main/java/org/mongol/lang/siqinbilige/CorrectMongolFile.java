package org.mongol.lang.siqinbilige;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import org.mongol.lang.siqinbilige.utils.DBUtils;
import org.mongol.lang.siqinbilige.utils.MongolMap;
import org.mongol.lang.siqinbilige.utils.UtilsMongolian;

public class CorrectMongolFile {

	private static MongolMap mapCorrection = new MongolMap();

	public static void main(String[] args) throws Exception {

		loadMongolWordCorrection(mapCorrection);

        FileWriter writer = new FileWriter("O:/jrmt/Delehi_Mongol_New.txt", true);
        BufferedWriter bufferedWriter = new BufferedWriter(writer);

        FileReader reader = new FileReader("O:/jrmt/Delehi_Mongol.txt");
        BufferedReader bufferedReader = new BufferedReader(reader);

         String line;
         while ((line = bufferedReader.readLine()) != null) {
         	bufferedWriter.write(UtilsMongolian.correctMongolianWords( line, null, mapCorrection, null));
         	bufferedWriter.write(System.lineSeparator());
         }

         reader.close();
         bufferedWriter.close();
	}

	public static void loadMongolWordCorrection( MongolMap map ) throws Exception {
		Connection conn = null;
		conn = DriverManager.getConnection( DBUtils.DB_URL, DBUtils.DB_USER, DBUtils.DB_PASSWORD);
		Statement stmt = conn.createStatement();
		ResultSet rs = stmt.executeQuery("SELECT id,invalid_word,valid_word FROM mongol_word_correction ");
		while (rs.next()) {
			map.put(rs.getString("invalid_word"), rs.getString("valid_word"));
		}
	}

}
