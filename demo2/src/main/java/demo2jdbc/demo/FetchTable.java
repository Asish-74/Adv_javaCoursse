package demo2jdbc.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;



public class FetchTable {
	private static String url="jdbc:postgresql://localhost:5432/school";
	private static String user="postgres";
	private static String password="123";
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
//			DriverManager.registerDriver(driver);
			System.out.println("Driver Loaded...");
			Connection connection=DriverManager.getConnection(url, user, password);
			String sql ="SELECT * FROM STUDENT WHERE AGE=22 ";
			Statement statement = connection.createStatement();
			//4th step 
			ResultSet resultset= statement.executeQuery(sql);
			while(resultset.next()) {
				System.out.println("STUDENT ID IS "+ resultset.getInt(1));
				System.out.println("STUDENT NAME IS "+ resultset.getString(2));
				System.out.println("STUDENT AGE IS "+ resultset.getInt(3));
				System.out.println("======================");
			}
			connection.close();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
}
