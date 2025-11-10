package Batch_Execution;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Insert_Querry {
	private static String url="jdbc:postgresql://localhost:5432/school";
	private static String user="postgres";
	private static String password="123";
	public static void main(String[] args) {
		try {
//			Class.forName("org.postgresql.Driver");
			Connection connection =DriverManager.getConnection(url,user, password);
			String sql="INSERT into Student values(?, ? , ?)";
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setInt(1, 1001);
			preparedStatement.setString(2,"Chandan");
			preparedStatement.setInt(3, 29);
			preparedStatement.addBatch();
			
			preparedStatement.setInt(1, 1002);
			preparedStatement.setString(2,"Chandrama");
			preparedStatement.setInt(3, 25);
			preparedStatement.addBatch();
			
			preparedStatement.setInt(1, 1004);
			preparedStatement.setString(2,"Chandu");
			preparedStatement.setInt(3, 21);
			preparedStatement.addBatch();
	
		int[]batch	=preparedStatement.executeBatch();
		for(int i=0; i<batch.length; i++) {
			System.out.println("row effected "+ batch[i]);
		}
			System.out.println("Data inserted....");
			connection.close();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}		
}
