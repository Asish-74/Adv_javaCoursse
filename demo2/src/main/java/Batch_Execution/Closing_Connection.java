package Batch_Execution;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Closing_Connection {
private static String url="jdbc:postgresql://localhost:5432/school?user=postgres&password=123";
private static Connection connection;
public static void main(String[] args) {
	try {
		connection=DriverManager.getConnection(url);
//		String sql="INSERT INTO STUDENT VALUEs(1006,'Manu', 23)";
		String sql="INSERT INTO STUDENT VALUEs('manu','Manu', 'manu')";  
		// this statement is througing error but still it will close by finally block
		Statement statement= connection.createStatement();
		statement.execute(sql);
	}catch(SQLException e){
		e.printStackTrace();
	}
	finally {
		try {
			connection.close();
			System.out.println("Connection closed......");
		}
		 catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	// we can use also try-with-resourse
}
}
