package org.mongol.lang.siqinbilige;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Test3 {

	public static void main(String[] args) throws Exception {

		final String URL = "jdbc:oracle:thin:@localhost:1521:orcl";
		final String USER = "gc";
		final String PASS = "gc";
		final String SQL = "INSERT INTO almas ( id, name) VALUES (?, ?)";

		Connection conn = DriverManager.getConnection(URL, USER, PASS);
		conn.setAutoCommit(false);
		PreparedStatement ps = conn.prepareStatement(SQL);

		Map<Integer, String> map = new HashMap<Integer, String>();
		map.put( 1, "ᠬᠠᠮᠠᠷ ᠯᠣᠳᠤᠨ᠂ ᠴᠢᠪᠠᠭᠠᠨᠴᠠ ᠵᠠᠭᠷᠠᠢᠮ᠎ᠠ ᠭᠡᠪᠡᠯ ᠣᠢᠷ᠎ᠠ ᠲᠥᠰᠦᠷ ᠲᠦ ᠲᠠᠨᠢᠬᠤ ᠦᠭᠡᠢ ᠠᠮᠢᠲᠠᠨ ᠭᠡᠵᠦ ᠪᠠᠢᠬᠤ ᠦᠭᠡᠢ᠃");
		map.put( 2, "ᠴᠢᠪᠠᠭᠠᠨᠴᠠ ᠴᠤ ᠶᠠᠭᠠᠮᠠᠢ᠂ ᠴᠢᠪᠠᠭᠠᠨᠴᠠ ᠰᠠᠭᠤᠭᠰᠠᠨ ᠳᠠᠭᠠᠨ ᠲᠡᠭᠡᠵᠦ ᠴᠣᠯᠠᠰᠢᠭᠰᠠᠨ ᠪᠠᠢᠯᠭᠦᠢ᠃");
		map.put( 3, "ᠬᠠᠷᠢᠨ ᠯᠣᠳᠤᠨ ᠭᠤᠸᠠᠢ ᠬᠠᠮᠢᠭ᠎ᠠ ᠦᠭᠡᠢ ᠵᠢᠭᠠᠬᠠᠨ ᠶᠠᠭᠤᠮᠠᠨ ᠳᠡᠭᠡᠷ᠎ᠡ ᠠᠭᠤᠷᠯᠠᠳᠠᠭ ᠵᠠᠩ ᠲᠠᠢ᠂ ᠠᠭᠤᠷᠯᠠᠬᠤ ᠪᠣᠯᠭᠠᠨ ᠮᠠᠨᠴᠤᠷᠭᠠᠨ ᠬᠠᠮᠠᠷ ᠨᠢ ᠵᠡᠰ ᠤᠯᠠᠭᠠᠨ ᠪᠣᠯᠲᠠᠯ᠎ᠠ ᠴᠡᠨᠳᠡᠢᠳᠡᠭ᠌ ᠶᠢᠡᠷ ᠶᠢᠡᠨ ᠬᠠᠮᠠᠷ ᠯᠣᠳᠤᠨ ᠭᠡᠵᠦ ᠨᠡᠷᠡᠰᠢᠵᠡᠢ᠃");
		map.put( 4, "ᠰᠢᠨ᠎ᠡ ᠠᠮᠪᠠᠨ ᠶᠠᠭᠤ ᠳᠤᠲᠠᠪᠠᠯ ᠡᠷᠡᠭᠡᠯᠡᠯ ᠦᠭᠡᠢ ᠬᠡᠯᠡ ᠭᠡᠰᠡᠨ ᠪᠢᠰᠢ ᠦᠦ︖ ᠳᠤᠭᠤᠢ ᠯᠠ ᠣᠴᠢᠭᠠᠳ ᠨᠡᠬᠡᠶ᠎ᠡ︕");
		map.put( 5, "ᠬᠠᠮᠠᠷ ᠯᠣᠳᠤᠨ ᠤ ᠡᠨᠡ ᠶᠠᠪᠤᠭ᠎ᠠ ᠨᠠᠰᠤᠨ ᠳᠠᠭᠠᠨ ᠳᠠᠳᠮᠠᠭᠠᠢᠷᠠᠵᠤ ᠴᠠᠭᠠᠷᠠᠭᠰᠠᠨ ᠠᠵᠢᠯ ᠭᠡᠪᠡᠯ ᠭᠠᠭᠴᠠ ᠯᠠ ᠮᠣᠳᠤ᠃");
		map.put( 6, "ᠬᠠᠷᠠᠬᠠᠨ ᠪᠠᠭ᠎ᠠ ᠡᠴᠡ ᠪᠠᠨ ᠡᠷᠭᠦᠭᠰᠡᠨ ᠡᠴᠢᠭᠡ ᠮᠣᠳᠤᠴᠢᠨ ᠯᠣᠷᠤᠢ ᠪᠠᠨ ᠳᠠᠭᠠᠵᠤ᠂ ᠥᠨᠥᠳᠦᠷ ᠡᠨᠡ ᠯᠤᠤᠭᠠᠷ ᠤᠨ ᠬᠠᠰᠠᠭ ᠢ ᠰᠢᠭᠠᠵᠤ ᠲᠣᠪᠬᠢᠭᠠᠳ ᠠᠳᠭᠤ ᠳᠠᠪᠤᠰᠤ ᠠᠮᠠ ᠳᠠᠪᠤᠤ ᠣᠯᠵᠤ᠂ ᠮᠠᠷᠭᠠᠰᠢ ᠲᠡᠷᠡ ᠠᠢᠯ ᠤᠨ ᠪᠠᠯᠪᠠᠷᠬᠠᠢ ᠬᠠᠭᠠᠯᠭ᠎ᠠ ᠶᠢ ᠰᠡᠯᠪᠢᠵᠦ ᠡᠪᠯᠡᠭᠦᠯᠦᠭᠡᠳ᠂ ᠴᠠᠭᠠᠷᠢᠭ ᠴᠢᠰᠤ ᠴᠠᠭᠠᠰᠤᠨ ᠭᠦᠵᠡᠭᠡ ᠣᠯᠵᠤ ᠢᠳᠡᠳᠡᠭ᠌ ᠪᠠᠢᠵᠠᠢ᠃");
		map.put( 7, "ᠠᠪᠳᠠᠷ᠎ᠠ ᠱᠦᠭᠦᠢ᠂ ᠠᠷᠠᠯ ᠲᠡᠩᠬᠡᠯᠢᠭ᠌ ᠠᠷᠭᠠᠴᠠᠬᠤ ᠳᠡᠮ ᠲᠠᠢ ᠪᠣᠯᠤᠭᠠᠳ ᠢᠷᠡᠬᠦ ᠳᠦ ᠯᠣᠷᠤᠢ ᠡᠪᠦᠭᠡᠨ ᠯᠣᠳᠤᠨ ᠢ ᠬᠠᠶᠠᠭᠠᠳ ᠬᠣᠷᠤ᠎ᠠ ᠳᠠᠭᠤᠰᠴᠠᠢ᠃");
		map.put( 8, "ᠬᠡᠳᠦᠢ ᠡᠷ᠎ᠡ ᠶᠢᠨ ᠴᠡᠭᠡᠯ ᠳᠤ ᠬᠦᠷᠴᠦ ᠭᠠᠯ ᠭᠣᠯᠤᠮᠲᠠ ᠪᠠᠨ ᠵᠠᠯᠭᠠᠭᠰᠠᠨ ᠪᠣᠯᠪᠠᠴᠤ ᠤᠭᠤᠯᠢ ᠬᠢᠷᠦᠭᠡ᠂ ᠴᠦᠴᠡ ᠬᠠᠷᠤᠭᠤᠯ ᠢ ᠭᠠᠷᠭᠠᠪᠠᠯ᠂ ᠯᠣᠷᠤᠢ ᠡᠪᠦᠭᠡᠨ ᠲᠠᠰᠤᠷᠬᠠᠢ ᠪᠦᠷᠢᠶᠡᠰᠦ ᠬᠡᠮᠬᠡᠷᠬᠡᠢ ᠲᠣᠭᠤᠨᠤ ᠴᠤ ᠦᠯᠡᠳᠡᠭᠡᠵᠦ ᠥᠭᠭᠦᠭᠰᠡᠨ ᠦᠭᠡᠢ ᠲᠤᠯᠠ ᠮᠥᠨ ᠯᠡ ᠲᠡᠨᠦᠭᠦᠯ ᠠᠮᠢᠳᠤᠷᠠᠯ ᠶᠢᠡᠨ ᠦᠷᠭᠦᠯᠵᠢᠯᠡᠭᠦᠯᠵᠦ ᠪᠠᠢᠭᠰᠠᠨ᠃");
		map.put( 9, "ᠭᠡᠳᠡᠰᠦᠨ ᠳᠡᠭᠡᠨ ᠵᠥᠪ ᠦᠭᠡᠢ ᠯᠣᠳᠤᠨ ᠭᠡᠷ ᠲᠥᠪᠬᠢᠨᠡᠵᠦ ᠭᠡᠷᠭᠡᠢ ᠪᠠᠭᠤᠯᠭᠠᠬᠤ ᠨᠢ ᠶᠣᠰᠤᠲᠠᠢ ᠬᠣᠭᠤᠰᠤᠨ ᠰᠠᠨᠠᠭ᠎ᠠ ᠪᠢᠵᠡ᠃");
		map.put(10, "ᠬᠠᠪᠢ ᠲᠥᠰᠦᠷ ᠲᠦ ᠮᠣᠳᠤᠴᠢᠨ ᠭᠡᠪᠡᠯ ᠭᠠᠭᠴᠠᠬᠠᠨ ᠬᠠᠮᠠᠷ ᠯᠣᠳᠤᠨ ᠪᠣᠯᠬᠤ ᠳᠠᠭᠠᠨ ᠮᠥᠷᠦ ᠪᠡᠨ ᠵᠦᠳᠡᠭᠦᠦ ᠪᠥᠭᠯᠡᠵᠦ᠂ ᠴᠣ᠋ ᠴᠢᠮᠠᠢ ᠠᠮᠢᠳᠤᠷᠠᠵᠤ ᠪᠠᠢᠵᠠᠢ᠃");
		
		Iterator it = map.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry pair = (Map.Entry) it.next();
			ps.setInt(1, (Integer)pair.getKey());
			ps.setString(2, pair.getValue().toString());
			ps.executeUpdate();
		}

		ps.close();
		conn.commit();
		conn.close();
	}

}
