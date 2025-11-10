package demoServlet3.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import demoServlet3.entity.User;

public class userServicess {
	private static String url = "jdbc:postgresql://localhost:5432/schoolmanagement";
	private static Connection connection;
	static {
		try {
			Class.forName("org.postgresql.Driver");
			connection = DriverManager.getConnection(url, "postgres", "123");
			System.out.println("Database Connected");
		} catch (ClassNotFoundException e) {

			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public int save(User user) {
		int res = 0;
		String sql = "insert into users values(?,?,?,?,?,?)";
		try {
			PreparedStatement psmt = connection.prepareStatement(sql);
			psmt.setInt(1, user.getId());
			psmt.setString(2, user.getUsername());
			psmt.setInt(3, user.getAge());
			psmt.setString(4, user.getEmailid());
			psmt.setString(5, user.getPassword());
			psmt.setString(6, user.getAddress());
			res = psmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}

	public int delete(String emailid) {
		int res = 0;
		String sql = "DELETE from users where emailid=?";
		try {
			PreparedStatement psmt = connection.prepareStatement(sql);
			psmt.setString(1, emailid);
			res = psmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}

	public int update(String emailid, String password) {
		int res = 0;
		String sql = "UPDATE users SET password=? where emailid=? ";
		try {
			PreparedStatement psmt = connection.prepareStatement(sql);
			psmt.setString(1, emailid);
			psmt.setString(2, password);
			res = psmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}

	public List<User> fetchAll() {
		List<User> list = new ArrayList<User>();
		String sql = "SELECT * from users";
		try {
			PreparedStatement psmt = connection.prepareStatement(sql);
			ResultSet rs = psmt.executeQuery();
			while (rs.next()) {
				list.add(new User(rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getString(4), rs.getString(5),
						rs.getString(6)));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	
	public List<User> fetchByPassword(String emailid, String password) {
		List<User> list = new ArrayList<User>();
		String sql = "SELECT * from users where emailid=? AND password=?";
		try {
			PreparedStatement psmt = connection.prepareStatement(sql);
			psmt.setString(1, emailid);
	        psmt.setString(2, password);
			ResultSet rs = psmt.executeQuery();
			while (rs.next()) {
				list.add(new User(rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getString(4), rs.getString(5),
						rs.getString(6)));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}	

//	public void exit() {
//		try {
//			connection.close();
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//	}

}
