import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.jdbc.jdbc_servlet_api_crud_operation.connection.MyJdbcConnection;

public class InsertStudentController {
	
	public static void main(String[] args) {
		
		Connection conn = null;
		
		try {
			conn = MyJdbcConnection.getMyJdbcConnection();
			
			Statement st = conn.createStatement();
			
			String insertStudentQuery = "insert into student(ID, Name, Age, DOB, Phone_Number, EmailID, Address) values(102, 'Adit Sharma', 25, '2001-08-04', 8888888888, 'aditsharma1122@gmail.com', 'A-12/260, Rajveer Colony, Delhi-110096')";
			int a=st.executeUpdate(insertStudentQuery);
			if(a!=0) {
				System.out.println("no of row affected......"+a);
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		finally {
			if(conn!=null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}
		
	}

}
