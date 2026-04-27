package com.college.dao;
import java.sql.*;

public class DBConnection {
	public static Connection getConnection() {
	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver");

	        Connection con = DriverManager.getConnection(
	            "jdbc:mysql://localhost:3306/college_db",
	            "root",
	            "root"
	        );

	        System.out.println("✅ DB CONNECTED SUCCESSFULLY");

	        return con;

	    } catch (Exception e) {
	        System.out.println("❌ DB CONNECTION FAILED");
	        e.printStackTrace();
	    }
	    return null;
	}
}