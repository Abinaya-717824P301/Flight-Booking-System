package com.wipro.flight.util;

import java.sql.*;

public class DBUtil {

	public static Connection getDBConnection() {
		Connection con = null;
		String url = "jdbc:oracle:thin:@localhost:1521:xe";
		String username = "Servlet";
		String password = "Servlet";
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			con = DriverManager.getConnection(url, username, password);
			return con;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;

	}
}
