package com.jdbc.jdbc_servlet_api_crud_operation.controller.prepared_statement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.jdbc.jdbc_servlet_api_crud_operation.connection.MyJdbcConnection;

public class DisplayStudentController {
	
	public static void main(String[] args) {
		Connection conn = null;
		
		try {
			conn = MyJdbcConnection.getMyJdbcConnection();
			
			String displayStudentQuery = "select * from student";
			PreparedStatement ps = conn.prepareStatement(displayStudentQuery);
			
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				
				System.out.println("============================================");
				System.out.println("                 Student");
				System.out.println("============================================\n");
				
				System.out.println("ID " + rs.getInt("ID"));
				System.out.println("Name " + rs.getString("Name"));
				System.out.println("Age "+rs.getInt("Age"));
				System.out.println("Date Of Birth "+rs.getDate("DOB"));
				System.out.println("Phone Number "+rs.getLong("Phone_Number"));
				System.out.println("Email ID "+rs.getString("EmailID"));
				System.out.println("Address "+rs.getString("Address"));
				
				System.out.println("\n---------------------------------------------\n\n\n\n");
				
				
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
	}

}
