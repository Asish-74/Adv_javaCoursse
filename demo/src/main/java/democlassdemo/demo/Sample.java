package democlassdemo.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Sample {
	private static String url ="jdbc:postgresql://localhost:5432/school";
	// it communicate the school database
	private static String user="postgres";
	private static String password="123";
	
public static void main(String[] args) {
	
	//1 step(optional) implicitly loading and registering
	try {
		Class.forName("org.postgresql.Driver"); // registered by register() present in static block
		System.out.println("Driver Loaded");
//		step-2  // Establishing Communication
		try {
			Connection connection= DriverManager .getConnection(url,user, password);
			// Connection is a interface it used for getting abstraction
			System.out.println("Connection is Established");
		} catch (SQLException e) {
//			System.out.println("Connection is not established");
			e.printStackTrace();
		}
		
		
	} catch (ClassNotFoundException e) {
//		System.out.println("Wrong fully qualified of driver");
		e.printStackTrace();
	}
}
}
