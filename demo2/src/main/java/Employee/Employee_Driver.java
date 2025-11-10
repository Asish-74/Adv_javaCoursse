package Employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Employee_Driver {
	private static String url = "jdbc:postgresql://localhost:5432/school?user=postgres&password=123";

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1(Insert) || 2(Update) || 3(Delete) || 4(fetch) ");
		int a = sc.nextInt();
		switch (a) {
		case 1:
			Insert();
			break;
		case 2:
			Update();
			break;
		case 3:
			Delete();
			break;
		case 4:
			fetch();
			break;
		default:
			System.out.println("Invalid");
			sc.close();
		}
	}

	public static void Insert() {
		try {
			Connection connection = DriverManager.getConnection(url);
			String sql = "INSERT INTO employee values(?,?,?,?)";
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the id:: ");
			preparedStatement.setInt(1, sc.nextInt());
			sc.nextLine();
			System.out.println("Enter the Name:: ");
			preparedStatement.setString(2, sc.nextLine());
			System.out.println("Enter the Age:: ");
			preparedStatement.setInt(3, sc.nextInt());
			System.out.println("Enter the Salary:: ");
			preparedStatement.setLong(4, sc.nextLong());
			System.out.println("Data Inserted ..........");
			preparedStatement.execute();
			sc.close();
			connection.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void Update() {
		try (Scanner sc = new Scanner(System.in); Connection connection = DriverManager.getConnection(url)) {
			System.out.println(
					"For Name-> enter(1),For Age-> enter(2),For Salary-> enter(3), For Name & Age & Salary-> enter(4):: ");
			int inp = sc.nextInt();
			switch (inp) {
			case 1:
				String sql1 = "UPDATE employee SET name=? WHERE id=?";
				PreparedStatement preparedStatement1 = connection.prepareStatement(sql1);
				System.out.println("Enter the Name:: ");
				preparedStatement1.setString(1, sc.nextLine());
				sc.nextLine();
				System.out.println("Enter the ID:: ");
				preparedStatement1.setInt(2, sc.nextInt());
				int res1 = preparedStatement1.executeUpdate();
				if (res1 != 0)
					System.out.println("Data Updated ..........");
				else
					System.out.println("Data is not Updated...........");
				connection.close();
				break;
			case 2:
				String sql2 = "UPDATE employee SET age=? WHERE id=?";
				PreparedStatement preparedStatement2 = connection.prepareStatement(sql2);
				System.out.println("Enter the Age:: ");
				preparedStatement2.setInt(1, sc.nextInt());
				System.out.println("Enter the ID:: ");
				preparedStatement2.setInt(2, sc.nextInt());
				int res2 = preparedStatement2.executeUpdate();
				if (res2 != 0)
					System.out.println("Data Updated ..........");
				else
					System.out.println("Data is not Updated...........");
				connection.close();
				break;
			case 3:
				String sql3 = "UPDATE employee SET salary=? WHERE id=?";
				PreparedStatement preparedStatement3 = connection.prepareStatement(sql3);
				System.out.println("Enter the Salary:: ");
				preparedStatement3.setLong(1, sc.nextLong());
				System.out.println("Enter the ID:: ");
				preparedStatement3.setInt(2, sc.nextInt());
				int res3 = preparedStatement3.executeUpdate();
				if (res3 != 0)
					System.out.println("Data Updated ..........");
				else
					System.out.println("Data is not Updated...........");
				connection.close();
				break;
			case 4:
				String sql4 = "UPDATE employee SET name=?, age=?, salary=? WHERE id=?";
				PreparedStatement preparedStatement4 = connection.prepareStatement(sql4);
				System.out.println("Enter the Name:: ");
				preparedStatement4.setString(1, sc.nextLine());
				System.out.println("Enter the Age:: ");
				preparedStatement4.setInt(2, sc.nextInt());
				System.out.println("Enter the Salary:: ");
				preparedStatement4.setLong(3, sc.nextLong());
				System.out.println("Enter the id:: ");
				preparedStatement4.setInt(4, sc.nextInt());
				int res4 = preparedStatement4.executeUpdate();
				if (res4 != 0)
					System.out.println("Data Updated ..........");
				else
					System.out.println("Data is not Updated...........");
				connection.close();
				break;
			}
			sc.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void Delete() {
		try {
			Connection connection = DriverManager.getConnection(url);
			String sql = "DELETE  FROM employee WHERE ID=?";
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the id:: ");
			preparedStatement.setInt(1, sc.nextInt());
			System.out.println("Data Deleted ..........");
			preparedStatement.execute();
			sc.close();
			connection.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void fetch() {
		try (Scanner sc = new Scanner(System.in); Connection connection = DriverManager.getConnection(url)) {
			System.out.println(
					"For fetch Name->(1) || fetch Age->(2) || fetch Salary->(3) || fecth ALl->(4) || fecth all(writting querry) ->5 ");
			int inp = sc.nextInt();
			switch (inp) {
			case 1:
				String sql1 = "SELECT name FROM employee";
				PreparedStatement preparedStatement1 = connection.prepareStatement(sql1);
				ResultSet resultSet1 = preparedStatement1.executeQuery();
				while (resultSet1.next()) {
					System.out.println("Employee id:: " + resultSet1.getString(1));
				}
				connection.close();
				break;
			case 2:
				String sql2 = "SELECT age FROM employee";
				PreparedStatement preparedStatement2 = connection.prepareStatement(sql2);
				ResultSet resultSet2 = preparedStatement2.executeQuery();
				while (resultSet2.next()) {
					System.out.println("Employee id:: " + resultSet2.getInt(1));
				}
				connection.close();
				break;
			case 3:
				String sql3 = "SELECT salary FROM employee";
				PreparedStatement preparedStatement3 = connection.prepareStatement(sql3);
				ResultSet resultSet3 = preparedStatement3.executeQuery();
				while (resultSet3.next()) {
					System.out.println("Employee id:: " + resultSet3.getLong(1));
				}
				connection.close();
				break;
			case 4:
				String sql4 = "SELECT * FROM employee";
				PreparedStatement preparedStatement4 = connection.prepareStatement(sql4);
				ResultSet resultSet4 = preparedStatement4.executeQuery();
				while (resultSet4.next()) {
					System.out.println("Employee id:: " + resultSet4.getInt(1));
					System.out.println("Employee Name:: " + resultSet4.getString(2));
					System.out.println("Employee Age:: " + resultSet4.getInt(3));
					System.out.println("Employee Salary:: " + resultSet4.getLong(4));
					System.out.println("=============================");
				}
				connection.close();
				break;
			case 5:
				System.out.println("Write a querry");
				sc.nextLine();
				String quer = sc.nextLine();
				String sql5 = quer;
				PreparedStatement preparedStatement5 = connection.prepareStatement(sql5);
				ResultSet resultSet5 = preparedStatement5.executeQuery();
				while (resultSet5.next()) {
					System.out.println("Employee id:: " + resultSet5.getInt(1));
					System.out.println("Employee Name:: " + resultSet5.getString(2));
					System.out.println("Employee Age:: " + resultSet5.getInt(3));
					System.out.println("Employee Salary:: " + resultSet5.getLong(4));
					System.out.println("=============================");
				}
			default:
				System.out.println("invalid Input..........");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}