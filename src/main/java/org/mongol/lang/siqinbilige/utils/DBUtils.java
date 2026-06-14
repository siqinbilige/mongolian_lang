package org.mongol.lang.siqinbilige.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBUtils {
	public static final String DB_DRIVER	= "org.postgresql.Driver";
	public static final String DB_URL		= "jdbc:postgresql://localhost:5432/mongolian_lang";
	public static final String DB_USER		= "languser";
	public static final String DB_PASSWORD	= "languser1234567890";

	public static void runSQL( String sql ) {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rset = null;

        try{
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            conn.setAutoCommit(false);
            stmt = conn.createStatement();
            stmt.executeUpdate(sql);
            conn.commit();
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        finally {
            try {
                if(rset != null)rset.close();
                if(stmt != null)stmt.close();
                if(conn != null)conn.close();
            }
            catch (SQLException e){
                e.printStackTrace();
            }

        }
    }

	public static void runSQL( String [] sqls ) {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rset = null;

        try{
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            conn.setAutoCommit(false);
            stmt = conn.createStatement();

            for (String sql: sqls) {           
                stmt.executeUpdate(sql);
            }

            conn.commit();
        }
        catch (SQLException e){
            e.printStackTrace();
        } finally {
            try {
                if(rset != null)rset.close();
                if(stmt != null)stmt.close();
                if(conn != null)conn.close();
            }
            catch (SQLException e){
                e.printStackTrace();
            }

        }
    }

}
