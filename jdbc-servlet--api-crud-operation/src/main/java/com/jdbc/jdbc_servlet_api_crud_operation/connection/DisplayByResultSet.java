package com.jdbc.jdbc_servlet_api_crud_operation.connection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;

public class DisplayByResultSet {
	
	public static void main(String[] args) {
		Connection conn = null;
		try {
			conn = MyJdbcConnection.getMyJdbcConnection();
			
			Statement st = conn.createStatement();
			
			String displayAllStudentQuery = "Select * from student";
			
			ResultSet resSet = st.executeQuery(displayAllStudentQuery);
			
			while(resSet.next()) {
				
				int a = 0;
				int id = resSet.getInt("ID");
				String name = resSet.getString("Name");
				int age = resSet.getInt("Age");
				Date dob = resSet.getDate("DOB");
				long phoneNum = resSet.getLong("Phone_Number");
				String email = resSet.getString("EmailID");
				String address = resSet.getString("Address");
				
				System.out.println("============================================");
				System.out.println("                 Student");
				System.out.println("============================================\n");
				
				System.out.println("ID " + id);
				System.out.println("Name " + name);
				System.out.println("Age "+age);
				System.out.println("Date Of Birth "+dob);
				System.out.println("Phone Number "+phoneNum);
				System.out.println("Email ID "+email);
				System.out.println("Address "+address);
				
				System.out.println("\n---------------------------------------------\n\n\n\n");
				
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
	}

}
