package demo2jdbc.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Dynamic_Update {
	private static String url="jdbc:postgresql://localhost:5432/school";
	private static String user="postgres";
	private static String password="123";
	public static void main(String[] args) {
		try {
//			Class.forName("org.postgresql.Driver");
			Connection connection =DriverManager.getConnection(url,user, password);
			String sql="UPDATE STUDENT SET NAME=? WHERE ID=? ";
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setString(1,"Raghupati RajaRam");
			preparedStatement.setInt(2, 107);
			preparedStatement.execute();
			System.out.println("data saved");
			connection.close();
		}catch(SQLException e) {
			e.printStackTrace();
		}
}
}
