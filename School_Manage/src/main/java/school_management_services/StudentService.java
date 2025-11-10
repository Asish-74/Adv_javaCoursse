package school_management_services;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import school_management_entity.School;
import school_management_entity.Students;

public class StudentService {
	 private static String url = "jdbc:postgresql://localhost:5432/schooldb";
	    private static String user = "postgres";
	    private static String pswd = "123";
	    private static Connection connection;

	    static {
	        try {
	            Class.forName("org.postgresql.Driver"); // load driver
	            connection = DriverManager.getConnection(url, user, pswd);
	            System.out.println(" Database Connected");
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    public int save(Students student) {
	        int res = 0;
	        String sql = "INSERT INTO students (id, name, age) VALUES (?,?,?)";
	        try {
	            PreparedStatement psmt = connection.prepareStatement(sql);
	            psmt.setInt(1, student.getId());
	            psmt.setString(2, student.getName());
	            psmt.setInt(3, student.getAge());
	            res = psmt.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return res;
	    }
	public int update(String name, int id) {
		int res=0;
		String sql = "UPDATE students SET name=? WHERE id=?";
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
		String sql  = "DELETE from students where id=?";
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
