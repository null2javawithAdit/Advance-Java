package com.jdbc.jdbc_servlet_api_crud_operation.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MyJdbcConnection {
	
public static Connection getMyJdbcConnection() throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		String url = "jdbc:mysql://localhost:3306/jdbc_1st";
		String username = "root";
		String password = "Adit@1234";
		
		Connection conn  = DriverManager.getConnection(url, username, password);
		
		return conn;
		
		// ALSO
		//return DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_1st", "root", "Adit@1234");
	}

}
