package Oracle_sql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class sample {
	private static String url ="jdbc:oracle:thin:@localhost:1521/orcl";
	// it communicate the school database
	private static String user="scott";
	private static String password="tiger";
	
	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			try {
				Connection connection= DriverManager .getConnection(url,user, password);
				String sql="INSERT into student values(103,'ASHUTOSH',24)"; 
//				String sql1="INSERT into student values(101,'Deepak',21)"; 
//				String sql1="DELETE from student where id=101";


				
				 Statement st=connection.createStatement();
				 st.execute(sql);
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
