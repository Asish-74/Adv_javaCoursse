package demo2jdbc.demo;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Sample {
	private static String url ="jdbc:postgresql://localhost:5432/school";
	// it communicate the school database
	private static String user="postgres";
	private static String password="123";
	
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			try {
				Connection connection= DriverManager .getConnection(url,user, password);
				String sql="INSERT into student values(105,'xyz',22)"; 
//				String sql1="INSERT into student values(101,'Deepak',21)"; 
//				String sql1="DELETE from student where id=101";
				
				 Statement st=connection.createStatement();
				 st.execute(sql);
//				 st.execute(sql1);
				 System.out.println("data inserted...");
				 connection.close();
			}catch(SQLException e){
				e.printStackTrace();
			}
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
}
