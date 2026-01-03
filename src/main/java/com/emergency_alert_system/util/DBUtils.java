package com.emergency_alert_system.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DBUtils {
//	 
//         // below two lines are used for connectivity.
//         Class.forName("com.mysql.cj.jdbc.Driver");
//         connection = DriverManager.getConnection(
//             "jdbc:mysql://localhost:3306/mydb",
//             "mydbuser", "mydbuser");
//
	private final String URL = "jdbc:mysql://localhost:3306/emergency_medical_alert_project";
	private final String USERNAME = "root";
	private final String PASSWORD = "1234";
	private final String DRIVER = "com.mysql.cj.jdbc.Driver";

	// Step-1
	public Connection getConnection() throws ClassNotFoundException, SQLException {
		Class.forName(DRIVER);
		Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
		System.out.println("Connection created..");
		return connection;
	}

	// Step-4
	public void close(Connection connection, PreparedStatement pstmt) throws SQLException {

		if(pstmt!=null) {
			pstmt.close();
		}
		if(connection!=null) {
			connection.close();
		}
		
	}

	public static void main(String[] args) {
		DBUtils dbUtils = new DBUtils();
		try {
			dbUtils.getConnection();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
