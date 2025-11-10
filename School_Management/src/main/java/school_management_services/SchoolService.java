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

public class SchoolService {
//	private static Scanner sc= new Scanner(System.in);
	private static String url = "jdbc:postgresql://localhost:5432/schoolmanagement?user=postgres&password=123";
	private static Connection connection;
	
	public SchoolService() {
		System.out.println("Object created...");
	}
	static {
		try {
			Class.forName("org.postgresql.Driver");
		connection=	DriverManager.getConnection(url);
		}catch(SQLException e) {
			e.printStackTrace();
		}
		catch(ClassNotFoundException e)  {
			e.printStackTrace();
		}
		
	}
	public int save(School school) {
		int res=0;
		String sql = "INSERT into school values(?,?,?)";
		try {
		PreparedStatement psmt=	connection.prepareStatement(sql);
		psmt.setInt(1, school.getId());
		psmt.setString(2,school.getName());
		psmt.setString(3, school.getAddress());
		res=psmt.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return res;
	}
	
	
	public int update(String name, int id) {
		int res=0;
		String sql = "UPDATE school set name=? where id=?";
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
	public int delete(int id ) {
		int res=0;
		String sql = "DELETE from school where id=?";
		try {
		PreparedStatement psmt=	connection.prepareStatement(sql);
		psmt.setInt(1, id);
		res=psmt.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return res;
	}
	public List<School> fetchall() {
		List<School> list=new ArrayList<School>();
		String sql = "SELECT * from school";
		
			try {
				Statement stm = connection.createStatement();
				ResultSet resultSet=stm.executeQuery(sql);
				while(resultSet.next()) {
//					int id=resultSet.getInt(1);
//					String name=resultSet.getString(2);
//					String address=resultSet.getString(3);	
//					School school= new School(id,name,address);
					list.add(new School(resultSet.getInt(1),resultSet.getString(2),resultSet.getString(3)));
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
