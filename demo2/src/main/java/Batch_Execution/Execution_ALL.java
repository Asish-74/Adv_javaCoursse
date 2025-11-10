package Batch_Execution;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Execution_ALL {
	private static String url = "jdbc:postgresql://localhost:5432/school?user=postgres&password=123";

	public static void main(String[] args) {
		try {

			Connection connection = DriverManager.getConnection(url);
			
			// execute()  : It returns boolean vlaue and used  for insert , update, delete operation
//       String sql="INSERT INTO STUDENT VALUEs(1002,'Chandarama', 23)";
//		Statement statement= connection.createStatement();
//		statement.execute(sql);
//		connection.close();
			
//			executeQuerry() it is used for only fetch the data from table means select Querry
//			String sql="select * from student where age=22";
//			Statement statement=connection.createStatement();
//			ResultSet resultSet= statement.executeQuery(sql);
//			while(resultSet.next()) {
//				System.out.println("Student id "+ resultSet.getInt(1));
//				System.out.println("Student Name "+ resultSet.getString(2));
//				System.out.println("Student Age "+ resultSet.getInt(3));
//				System.out.println("==============================");
//			}
//			connection.close();
			
//			executUpdate() :used  for insert , update, delete operation , it return integer value (1 or 0)
			String sql="INSERT INTO STUDENT VALUEs(1005,'Chandramukhi', 24)";
			Statement statement=connection.createStatement();
			statement.executeUpdate(sql);
//		int row=statement.executeUpdate(sql);
//		System.out.println(row);
		System.out.println("Data Saved..........");
		connection.close();
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
}
