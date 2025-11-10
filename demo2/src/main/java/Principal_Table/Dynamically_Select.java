package Principal_Table;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Dynamically_Select {
	private static String url="jdbc:postgresql://localhost:5432/school";
	private static String user="postgres";
	private static String password="123";
	public static void main(String[] args) {
		try {
//			Class.forName("org.postgresql.Driver");
			Connection connection =DriverManager.getConnection(url,user, password);
			String sql="SELECT * FROM PRINCIPAL WHERE AGE=?";
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			Scanner sc= new Scanner(System.in);
			System.out.println("Enter the Age:: ");
			preparedStatement.setInt(1,sc.nextInt());
		    ResultSet resultSet	=preparedStatement.executeQuery();
			while(resultSet.next()) {
				System.out.println("Principal id: "+ resultSet.getInt(1));
				System.out.println("Principal Name: "+ resultSet.getString(2));
				System.out.println("Principal Age: "+ resultSet.getInt(3));
				System.out.println("Principal Salary: "+ resultSet.getLong(4));
				System.out.println("Principal Gender: "+ resultSet.getString(5));
				System.out.println("Principal PhoneNo: "+ resultSet.getLong(6));
				System.out.println("Principal Address: "+ resultSet.getString(7));
				System.out.println("==============");
			}
			System.out.println("data saved");
			connection.close();
		}catch(SQLException e) {
			e.printStackTrace();
		}
}
}
