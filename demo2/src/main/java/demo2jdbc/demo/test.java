package demo2jdbc.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// here i have done insert data and with fetch the data from table

public class test {
private static String url="jdbc:postgresql://localhost:5432/school";
private static String user="postgres";
private static String password="123";
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
		Connection connection =DriverManager.getConnection(url, user, password);
		String sql="INSERT INTO STUDENT VALUES(106, 'ALENA', 23)";
		String sql1="SELECT * FROM STUDENT";
		Statement statement =connection.createStatement();
		statement.execute(sql); // execute method always return boolean value
		System.out.println("data saved!!!!!!!!!!");
		
		ResultSet resultset= statement.executeQuery(sql1);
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
