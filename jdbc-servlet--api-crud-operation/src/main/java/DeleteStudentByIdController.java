import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.jdbc.jdbc_servlet_api_crud_operation.connection.MyJdbcConnection;

public class DeleteStudentByIdController {
	
	public static void main(String[] args) {
		Connection conn = null;
		try {
			conn = MyJdbcConnection.getMyJdbcConnection();
			
			Statement st = conn.createStatement();
			
			String deleteStudentByIdQuery = "delete from student where id = 102";
			int a = st.executeUpdate(deleteStudentByIdQuery);
			if(a!=0){
				System.out.println("no of row affected......"+a);
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}finally {
			if(conn!=null) {
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
		
	}

}
