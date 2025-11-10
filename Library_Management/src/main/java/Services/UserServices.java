package Services;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import Entity.User;


public class UserServices {
	private static String url = "jdbc:postgresql://localhost:5432/schoolmanagement";
    private static Connection connection;
    static int id=1;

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
        String sql = "insert into users1 values (?,?,?,?,?)";

        try (PreparedStatement psmt = connection.prepareStatement(sql)) {
            psmt.setInt(1, user.getId());
            psmt.setString(2, user.getName());
            psmt.setString(3, user.getEmail());
            psmt.setString(4, user.getPassword());
            psmt.setString(5, user.getRole());
            res = psmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return res;
    }
public int update(String name, int id) {
	int res=0;
	String sql = "UPDATE users1 SET name=? WHERE id=?";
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
	String sql  = "DELETE from users1 where id=?";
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
	String sql = "SELECT * from students";
		try {
			Statement stm = connection.createStatement();
			ResultSet resultSet=stm.executeQuery(sql);
			while(resultSet.next()) {
//				list.add(new Students(resultSet.getInt(1),resultSet.getString(2),resultSet.getInt(3), resultSet.getString(4),resultSet.getString(5)));
				list.add(new User(resultSet.getInt(1),resultSet.getString(2),resultSet.getString(3), resultSet.getString(4) ));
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
			list.add(new User(rs.getInt(1),rs.getString(2),rs.getString(3), rs.getString(4)
					));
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
