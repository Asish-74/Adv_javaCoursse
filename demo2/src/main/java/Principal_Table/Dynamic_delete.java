package Principal_Table;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Dynamic_delete {
	private static String url="jdbc:postgresql://localhost:5432/school";
	private static String user="postgres";
	private static String password="123";
	public static void main(String[] args) {
		try {
//			Class.forName("org.postgresql.Driver");
			Connection connection =DriverManager.getConnection(url,user, password);
			String sql="DELETE FROM PRINCIPAL WHERE ID=? ";
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setInt(1, 106);
			preparedStatement.execute();
			System.out.println("data saved");
			connection.close();
		}catch(SQLException e) {
			e.printStackTrace();
		}
}
}
