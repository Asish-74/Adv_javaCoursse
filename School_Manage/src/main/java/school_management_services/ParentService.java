package school_management_services;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import school_management_entity.Parent;

public class ParentService {
	private static String url="jdbc:postgresql://localhost:5432/schoolmanagement?user=postgres&password=123";
	private static Connection connection;
	
	static {
		try {
			connection=DriverManager.getConnection(url);
		} catch (SQLException e) {
			e.printStackTrace();
		} 
	}
	public  int save(Parent parent) {
		int res=0;
		String sql="INSERT into parents values(?,?,?)";
		try {
			PreparedStatement psmt=connection.prepareStatement(sql);
			psmt.setInt(1, parent.getId());
			psmt.setString(2, parent.getPname());
			psmt.setString(3, parent.getSname());
			res=psmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}
	public int update(String name, int id) {
		int res=0;
		String sql = "UPDATE parent SET parent_name=? WHERE parent_id=?";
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
		String sql  = "DELETE from parents where parent_id=?";
		try {
			PreparedStatement psmt=	connection.prepareStatement(sql);
			psmt.setInt(1, id);
			res=psmt.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}
	public List<Parent> fetchall() {
		List<Parent> list=new ArrayList<Parent>();
		String sql = "SELECT * from parents";
			try {
				Statement stm = connection.createStatement();
				ResultSet resultSet=stm.executeQuery(sql);
				while(resultSet.next()) {
					list.add(new Parent(resultSet.getInt(1),resultSet.getString(2),resultSet.getString(3)));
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
