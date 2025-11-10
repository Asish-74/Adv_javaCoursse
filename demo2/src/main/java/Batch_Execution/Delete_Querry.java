package Batch_Execution;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Delete_Querry {
	private static String url = "jdbc:postgresql://localhost:5432/school?user=postgres&password=123";

	public static void main(String[] args) {
		try {
			Connection connection = DriverManager.getConnection(url);
			String sql = "DELETE FROM STUDENT WHERE ID=?";
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the ID");
			preparedStatement.setInt(1, sc.nextInt());
			preparedStatement.addBatch();
			
			System.out.println("Enter the ID");
			preparedStatement.setInt(1, sc.nextInt());
			preparedStatement.addBatch();
			preparedStatement.executeBatch();
			
			System.out.println("Data Deleted.......");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}