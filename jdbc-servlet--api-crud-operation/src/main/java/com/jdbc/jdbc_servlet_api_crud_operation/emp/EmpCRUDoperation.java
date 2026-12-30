package com.jdbc.jdbc_servlet_api_crud_operation.emp;

import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.jdbc.jdbc_servlet_api_crud_operation.connection.MyJdbcConnection;

public class EmpCRUDoperation {

	public static boolean registration(String name, String email, Date dob, Date doj, int exp, String job, double sal) {
		Connection conn = null;
		boolean flag = false;
		try {
			conn = MyJdbcConnection.getMyJdbcConnection();

			Statement st = conn.createStatement();
			String getEmpIDQuery = "Select * from employee";
			ResultSet res = st.executeQuery(getEmpIDQuery);res.next();
			int id = 100;
			if (res.isLast()) {// ye work nahi kar raha??
				id = 101;
			} else {
				
				while(res.next()) {
					id = res.getInt("EmpID");
				}
				id += 1;
			}

			String insertEmployeeQuery = "insert into employee(EmpID, Ename, EmailID, DOB, DOJ, Experience, Designation, Salary) values("
					+ id + ",'" + name + "','" + email + "','" + dob + "','" + doj + "'," + exp + ",'" + job + "',"
					+ sal + ")";
			int a = st.executeUpdate(insertEmployeeQuery);
			if (a != 0) {
				flag = true;
			}

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		} finally {
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
		if(flag) {
			System.out.println("\nRegistration Successfully!!!\n");
		}
		return flag;
	}

	public static boolean empdeletionbyID(int id) {

		boolean flag = false;

		Connection conn = null;

		try {
			conn = MyJdbcConnection.getMyJdbcConnection();
			
			Statement st = conn.createStatement();
			String deleteStudentByIdQuery = "delete from employee where EmpID = "+id;
			int a = st.executeUpdate(deleteStudentByIdQuery);
			if(a != 0)
				flag = true;
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
		if(flag) {
			System.out.println("\nGiven ID is removed from our DataBase!!!\n");
		}

		return flag;

	}

	public static void printAllEmployees() {
		
		Connection conn;
		
		try {
			conn = MyJdbcConnection.getMyJdbcConnection();
			
			Statement st = conn.createStatement();
			String getEmpIDQuery = "Select * from employee";
			ResultSet res = st.executeQuery(getEmpIDQuery);
			
			System.out.println("- - - - - - - - - - - - - - - - - - - - - - - - -");
			System.out.println("                Employee Details");
			System.out.println("- - - - - - - - - - - - - - - - - - - - - - - - -");
			
			while(res.next()) {
				
				System.out.println("\nID : "+res.getInt("EmpID"));
				System.out.println("Name : "+res.getString("Ename"));
				System.out.println("Email : "+res.getString("EmailID"));
				System.out.println("Date of Birth : "+res.getDate("DOB"));
				System.out.println("Date of Joining : "+res.getDate("DOJ"));
				System.out.println("Experience(in years) : "+res.getInt("Experience"));
				System.out.println("Designation : "+res.getString("Designation"));
				System.out.println("Salary : "+res.getDouble("Salary")+"\n");
				
			}
			
		} catch (ClassNotFoundException |SQLException e) {
			e.printStackTrace();
		}
		
	}

	public static void searchEmpByID(int id) {
		
		Connection conn = null;
		
		try {
		conn = MyJdbcConnection.getMyJdbcConnection();
		
		Statement st = conn.createStatement();
		String getEmpIDQuery = "Select * from employee";
		ResultSet res = st.executeQuery(getEmpIDQuery);
		
		boolean flag = false;
		
		while(res.next()) {
			
			if(id == res.getInt("EmpID")) {
				
				flag = true;
				
				System.out.println("\n- - - - - - - - - - - - - - - - - - - - - - - - -");
				System.out.println("                Employee Detail");
				System.out.println("- - - - - - - - - - - - - - - - - - - - - - - - -");
				
				System.out.println("\nID : "+res.getInt("EmpID"));
				System.out.println("Name : "+res.getString("Ename"));
				System.out.println("Email : "+res.getString("EmailID"));
				System.out.println("Date of Birth : "+res.getDate("DOB"));
				System.out.println("Date of Joining : "+res.getDate("DOJ"));
				System.out.println("Experience(in years) : "+res.getInt("Experience"));
				System.out.println("Designation : "+res.getString("Designation"));
				System.out.println("Salary : "+res.getDouble("Salary")+"\n");
				
			}
		}
		if(!flag) // difference between print statement and throw keyword
			System.out.println("ID not Found!!!\n");
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
	}

	public static void updateEnameByID(int id, String name) {
		
		Connection conn = null;
		
		try {
			conn = MyJdbcConnection.getMyJdbcConnection();
			
			Statement st = conn.createStatement();
			String updateEname = "update employee set Ename = '"+name+"' where EmpID = "+id;
			int res = st.executeUpdate(updateEname);
			if(res != 0) {
				System.out.println("Updated Successfully!!!\n");
			}else
				System.out.println("Something is wrong...\n");
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
	}

	public static void updateEmailByID(int id, String email) {
		
		Connection conn = null;
		
		try {
			conn = MyJdbcConnection.getMyJdbcConnection();
			
			Statement st = conn.createStatement();
			String updateEmail = "update employee set EmailID = '"+email+"' where EmpID = "+id;
			int res = st.executeUpdate(updateEmail);
			if(res != 0) {
				System.out.println("Updated Successfully!!!\n");
			}else
				System.out.println("Something is wrong...\n");
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}





	}

	public static void updateDOBByID(int id, Date DOB) {
	
	Connection conn = null;
	
	try {
		conn = MyJdbcConnection.getMyJdbcConnection();
		
		Statement st = conn.createStatement();
		String updateDOB = "update employee set DOB = '"+DOB+"' where EmpID = "+id;
		int res = st.executeUpdate(updateDOB);
		if(res != 0) {
			System.out.println("Updated Successfully!!!\n");
		}else
			System.out.println("Something is wrong...\n");
	} catch (ClassNotFoundException | SQLException e) {
		e.printStackTrace();
	}finally {
		try {
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	}

	public static void updateExperienceByID(int id, int exp) {
		
		Connection conn = null;
		
		try {
			conn = MyJdbcConnection.getMyJdbcConnection();
			
			Statement st = conn.createStatement();
			String updateExp = "update employee set Experience = "+exp+" where EmpID = "+id;
			int res = st.executeUpdate(updateExp);
			if(res != 0) {
				System.out.println("Updated Successfully!!!\n");
			}else
				System.out.println("Something is wrong...\n");
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	public static void updateDesignationByID(int id, String job) {
		
		Connection conn = null;
		
		try {
			conn = MyJdbcConnection.getMyJdbcConnection();
			
			Statement st = conn.createStatement();
			String updateJob = "update employee set Designation = '"+job+"' where EmpID = "+id;
			int res = st.executeUpdate(updateJob);
			if(res != 0) {
				System.out.println("Updated Successfully!!!\n");
			}else
				System.out.println("Something is wrong...\n");
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	public static void updateSalaryByID(int id, double sal) {
		
		Connection conn = null;
		
		try {
			conn = MyJdbcConnection.getMyJdbcConnection();
			
			Statement st = conn.createStatement();
			String updateSal = "update employee set Salary = "+sal+" where EmpID = "+id;
			int res = st.executeUpdate(updateSal);
			if(res != 0) {
				System.out.println("Updated Successfully!!!\n");
			}else
				System.out.println("Something is wrong...\n");
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}

