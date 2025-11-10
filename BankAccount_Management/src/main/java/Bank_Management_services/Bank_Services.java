package Bank_Management_services;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import Bank_Management_Entity.Bank;

public class Bank_Services {
	private static final String url = "jdbc:postgresql://localhost:5432/school?user=postgres&password=123";
	private static Connection connection;

	static {
		try {
			connection = DriverManager.getConnection(url);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void insert(Bank bank) {
		String sql = "INSERT INTO bank VALUES (?, ?, ?)";
		try {
			PreparedStatement psmt = connection.prepareStatement(sql);
			psmt.setLong(1, bank.getAc_no());
			psmt.setString(2, bank.getName());
			psmt.setLong(3, bank.getPhone());

			int res = psmt.executeUpdate();
			if (res != 0)
				System.out.println("Data Inserted");
			else
				System.out.println("Data Insertion Failed");

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
