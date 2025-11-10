package demo2jdbc.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class dybamic_Test2 {
private static String url="jdbc:postgresql://localhost:5432/school";
private static String user="postgres";
private static String password="123";
public static void main(String[] args) {
	try {
		Connection connection=DriverManager.getConnection(url, user, password);
		String sql = "INSERT INTO principal  VALUES (?, ?, ?, ?, ?, ?, ?)";



		PreparedStatement preStatement= connection .prepareStatement(sql);
		Scanner sc= new Scanner(System .in);
		
		//id, name,age,salary, gender, phoneNo,address
		System.out.print("Enter the id: ");
        preStatement.setInt(1, sc.nextInt());
        sc.nextLine();

        System.out.print("Enter the name: ");
        preStatement.setString(2, sc.nextLine());

        System.out.print("Enter the age: ");
        preStatement.setInt(3, sc.nextInt());

        System.out.print("Enter the salary: ");
        preStatement.setLong(4, sc.nextLong());

        sc.nextLine(); 

        System.out.print("Enter the gender: ");
        preStatement.setString(5, sc.nextLine());

        System.out.print("Enter the phone number: ");
        preStatement.setLong(6, sc.nextLong());
        sc.nextLine(); 

        System.out.print("Enter the address: ");
        preStatement.setString(7, sc.nextLine());

        preStatement.execute();
        System.out.println("Data saved successfully.");
		
	}catch(SQLException e) {
		e.printStackTrace();
	}
}
}
