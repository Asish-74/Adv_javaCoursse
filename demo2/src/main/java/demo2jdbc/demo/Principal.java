package demo2jdbc.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Principal {
	private static String url ="jdbc:postgresql://localhost:5432/school";
	private static String user="postgres";
	private static String password="123";
	
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			try {
				Connection connection= DriverManager .getConnection(url,user, password);
//				String sql="INSERT into Principal values(105,'xyz',22)"; 
//				String sql1="INSERT into student values(101,'Deepak',21)"; 
//				String sql1="DELETE from student where id=101";
//				
				String sql="INSERT into Principal values(105,'KUMBHKARN',35, 2000000,'M' , 9999999998, 'LANKA')";
				String sql1="UPDATE principal set gender='M' wher id=101 ";
				String sql2="DELETE from principal where id=105";
				 Statement st=connection.createStatement();
				 st.execute(sql);
//				 st.execute(sql1);
//				 st.execute(sql2);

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
