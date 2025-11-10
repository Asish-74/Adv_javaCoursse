package demo2jdbc.demo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class FetchData2 {
	private static String url="jdbc:postgresql://localhost:5432/school";
	private static String user="postgres";
	private static String password="123";
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
//			DriverManager.registerDriver(driver);
			System.out.println("Driver Loaded...");
			Connection connection=DriverManager.getConnection(url, user, password);
//			String sql ="SELECT NAME, AGE FROM PRINCIPAL";
			String sql ="SELECT * FROM PRINCIPAL where age>21";
			Statement statement = connection.createStatement(); // used for executing the queries
			//4th step 
			ResultSet resultset= statement.executeQuery(sql);
			while(resultset.next()) {
				System.out.println(resultset.getString(2)+ "  ||   "+ resultset.getInt(3));
//				System.out.println("======================");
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
