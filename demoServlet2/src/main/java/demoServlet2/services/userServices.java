package demoServlet2.services;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import demoServlet2.enity.User;



public class userServices {
	 private static String url = "jdbc:postgresql://localhost:5432/schoolmanagement";
	    private static Connection connection;

	    static {
	        try {
	            // Explicitly load the driver
	            Class.forName("org.postgresql.Driver");

	            // Establish connection
	            connection = DriverManager.getConnection(url, "postgres", "123");

	            System.out.println("✅ Database connected successfully.");
	        } catch (Exception e) {
	            System.out.println("❌ Database connection failed.");
	            e.printStackTrace();
	        }
	    }

	    public int save(User user) {
	        int res = 0;
	        String sql = "insert into bank values (?,?,?,?,?,?,?,?,?)";

	        try (PreparedStatement psmt = connection.prepareStatement(sql)) {
	            psmt.setInt(1, user.getAccount_number());
	            psmt.setString(2, user.getName());
	            psmt.setInt(3, user.getAge());
	            psmt.setString(4, user.getGender());
	            psmt.setLong(5, user.getMobile());
	            psmt.setString(6, user.getEmail());
	            psmt.setString(7, user.getPassword());
	            psmt.setString(8, user.getBrnach_name());
	            psmt.setDouble(9, user.getBalance());
	            res = psmt.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return res;
	    }
	public int update(String name, int id) {
		int res=0;
		String sql = "UPDATE bank SET name=? WHERE id=?";
		try {
		PreparedStatement psmt=	connection.prepareStatement(sql);
		psmt.setString(1,name);
		psmt.setInt(2, id);
		res=psmt.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return res;
	}
	public int delete(int id) {
		int res=0;
		String sql  = "DELETE from bank where id=?";
		try {
			PreparedStatement psmt=	connection.prepareStatement(sql);
			psmt.setInt(1, id);
			res=psmt.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}
	public List<User> fetchall() {
		List<User> list=new ArrayList<User>();
		String sql = "SELECT * from bank";
			try {
				Statement stm = connection.createStatement();
				ResultSet resultSet=stm.executeQuery(sql);
				while(resultSet.next()) {
					list.add(new User(resultSet.getInt(1),resultSet.getString(2),resultSet.getInt(3),resultSet.getString(4),resultSet.getLong(5),resultSet.getString(6), resultSet.getString(7), resultSet.getString(8), resultSet.getDouble(9)));
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
			return list;
	}
	
	public List<User> fetchByPass(String email, String password) {
		List<User> list=new ArrayList<User>();
		String sql = "SELECT * from bank where emailid=? AND password=?";
			try {
				PreparedStatement ps = connection.prepareStatement(sql);
		        ps.setString(1,email);
		        ps.setString(2, password);
		        ResultSet resultSet = ps.executeQuery();
				while(resultSet.next()) {
//					list.add(new Students(resultSet.getInt(1),resultSet.getString(2),resultSet.getInt(3), resultSet.getString(4),resultSet.getString(5)));
					list.add(new User(resultSet.getInt(1),resultSet.getString(2),resultSet.getInt(3),resultSet.getString(4),resultSet.getLong(5),resultSet.getString(6), resultSet.getString(7), resultSet.getString(8), resultSet.getDouble(9)));
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
			return list;
	}
	
	public void exit() {
		try {
			connection.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}


