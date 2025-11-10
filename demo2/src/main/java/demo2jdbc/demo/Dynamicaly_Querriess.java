package demo2jdbc.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Dynamicaly_Querriess {
	private static String url="jdbc:postgresql://localhost:5432/school";
	private static String user="postgres";
	private static String password="123";
	public static void main(String[] args) {
		try {
//			Class.forName("org.postgresql.Driver");
			Connection connection =DriverManager.getConnection(url,user, password);
			String sql="INSERT INTO student  VALUES (?, ?, ?)";
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setInt(1, 108);
			preparedStatement.setString(2,"Hanuman");
			preparedStatement.setInt(3, 28);
			preparedStatement.execute();
			System.out.println("data saved");
			connection.close();
		}catch(SQLException e) {
			e.printStackTrace();
		}
//		catch(ClassNotFoundException e) {
//			e.printStackTrace();
//		}
	}
}
