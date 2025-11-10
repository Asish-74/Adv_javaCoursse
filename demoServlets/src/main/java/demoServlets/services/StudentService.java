package demoServlets.services;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import demoServlets.entity.*;

public class StudentService {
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

	    public int save(Students student) {
	        int res = 0;
	        String sql = "insert into students values (?,?,?,?,?)";

	        try (PreparedStatement psmt = connection.prepareStatement(sql)) {
	            psmt.setInt(1, student.getId());
	            psmt.setString(2, student.getName());
	            psmt.setInt(3, student.getAge());
	            psmt.setString(4, student.getPassword());
	            psmt.setString(5, student.getConfrimpassword());
	            res = psmt.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return res;
	    }
	public int update(String name, int id) {
		int res=0;
		String sql = "UPDATE students SET studentname=? WHERE studentid=?";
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
		String sql  = "DELETE from students where studentid=?";
		try {
			PreparedStatement psmt=	connection.prepareStatement(sql);
			psmt.setInt(1, id);
			res=psmt.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}
	public List<Students> fetchall() {
		List<Students> list=new ArrayList<Students>();
		String sql = "SELECT * from students";
			try {
				Statement stm = connection.createStatement();
				ResultSet resultSet=stm.executeQuery(sql);
				while(resultSet.next()) {
//					list.add(new Students(resultSet.getInt(1),resultSet.getString(2),resultSet.getInt(3), resultSet.getString(4),resultSet.getString(5)));
					list.add(new Students(resultSet.getInt(1),resultSet.getString(2),resultSet.getInt(3)));
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
			return list;
	}
	
	public List<Students> fetchByPass(String username, String password) {
		List<Students> list=new ArrayList<Students>();
		String sql = "SELECT * from students where studentname=? AND password=?";
			try {
				PreparedStatement ps = connection.prepareStatement(sql);
		        ps.setString(1, username);
		        ps.setString(2, password);
		        ResultSet resultSet = ps.executeQuery();
				while(resultSet.next()) {
//					list.add(new Students(resultSet.getInt(1),resultSet.getString(2),resultSet.getInt(3), resultSet.getString(4),resultSet.getString(5)));
					list.add(new Students(resultSet.getInt(1),resultSet.getString(2),resultSet.getInt(3)));
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
			return list;
	}
	
	
	public List<Students> fetchByName() {
		List<Students> list=new ArrayList<Students>();
		String sql = "SELECT * FROM students ORDER BY studentname ASC";
			try {
				PreparedStatement ps = connection.prepareStatement(sql);
		        ResultSet resultSet = ps.executeQuery();
				while(resultSet.next()) {
//					list.add(new Students(resultSet.getInt(1),resultSet.getString(2),resultSet.getInt(3), resultSet.getString(4),resultSet.getString(5)));
					list.add(new Students(resultSet.getInt(1),resultSet.getString(2),resultSet.getInt(3)));
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
			return list;
	}
	
	
	public List<Students> fetchByAge() {
		List<Students> list=new ArrayList<Students>();
		String sql = "SELECT * FROM students ORDER BY studentage ASC";
			try {
				PreparedStatement ps = connection.prepareStatement(sql);
		        ResultSet resultSet = ps.executeQuery();
				while(resultSet.next()) {
//					list.add(new Students(resultSet.getInt(1),resultSet.getString(2),resultSet.getInt(3), resultSet.getString(4),resultSet.getString(5)));
					list.add(new Students(resultSet.getInt(1),resultSet.getString(2),resultSet.getInt(3)));
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
			return list;
	}
	
	public List<Students> fetchById() {
		List<Students> list=new ArrayList<Students>();
		String sql = "SELECT * FROM students ORDER BY studentid ASC";
			try {
				PreparedStatement ps = connection.prepareStatement(sql);
		        ResultSet resultSet = ps.executeQuery();
				while(resultSet.next()) {
//					list.add(new Students(resultSet.getInt(1),resultSet.getString(2),resultSet.getInt(3), resultSet.getString(4),resultSet.getString(5)));
					list.add(new Students(resultSet.getInt(1),resultSet.getString(2),resultSet.getInt(3)));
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

