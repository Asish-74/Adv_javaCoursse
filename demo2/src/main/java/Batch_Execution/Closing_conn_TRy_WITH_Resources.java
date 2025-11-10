package Batch_Execution;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Closing_conn_TRy_WITH_Resources {
	private static String url="jdbc:postgresql://localhost:5432/school?user=postgres&password=123";
	public static void main(String[] args) {
			try(Connection connection = DriverManager.getConnection(url)){
				String sql= "DELETE from student where id=1006";
				Statement statement= connection.createStatement();
				statement.execute(sql);
				System.out.println("Data Deleted.........");
			}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
