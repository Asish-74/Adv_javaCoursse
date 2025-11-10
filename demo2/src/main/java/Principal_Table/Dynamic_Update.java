package Principal_Table;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Dynamic_Update {
	private static String url="jdbc:postgresql://localhost:5432/school";
	private static String user="postgres";
	private static String password="123";
	public static void main(String[] args) {
		try {
//			Class.forName("org.postgresql.Driver");
			Connection connection =DriverManager.getConnection(url,user, password);
			String sql="UPDATE PRINCIPAL SET NAME=? WHERE ID=? ";
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			Scanner sc= new Scanner(System.in);
			System.out.println("Enter the Name:: ");
			preparedStatement.setString(1, sc.nextLine());
			System.out.println("Enter the ID:: ");
			preparedStatement.setInt(2,sc.nextInt());
			
			preparedStatement.execute();
			System.out.println("data saved");
			connection.close();
		}catch(SQLException e) {
			e.printStackTrace();
		}
}
}
