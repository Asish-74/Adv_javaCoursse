package com.Driver;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.Entity.Employee;
import com.Entity.Manager;
import com.Entity.Task;
import com.Services.OfficeServices;

public class OfficeDriver {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	OfficeServices service=new OfficeServices();
	boolean flag= true;
//	System.out.println("Welcome to Car Management System!!");
	
	while(flag) {
		System.out.println("1. Enter 1 to save Manager with Employees : ");
		System.out.println("2. Enter 2 to Fetch Task by Manager : ");
		System.out.println("3. Enter 3 to Fetch Task by Employee : ");
//		System.out.println("2. Enter 2 to delete Bank : ");
//		System.out.println("3. Enter 3 to delete car : ");
//		System.out.println("4. Enter 4 to fetch car : ");
//		System.out.println("5. Enter 5 to Update Bank with Accounts  : ");
		System.out.println("5.Enter 6 to Exit !!");
		System.out.println("Enter your Choice : ");
		int input = sc.nextInt();
		switch (input) {
		case 1:
			Manager mgr= new Manager();
			System.out.println("Enter the Manager ID: ");
			mgr.setId(sc.nextInt());
			sc.nextLine();
			System.out.println("Enter the Manager Name: ");
			mgr.setName(sc.nextLine());
			
			List<Employee> empList= new ArrayList<Employee>();
			boolean flag2=true;
			while(flag2) {
				Employee emp = new Employee();
				System.out.println("Enter the Employee ID: ");
				emp.setEid(sc.nextInt());
				sc.nextLine();
				System.out.println("Enter the Employee Name: ");
				emp.setEname(sc.nextLine());
				System.out.println("Enter the Employee Role: ");
				emp.setRole(sc.nextLine());
//				sc.nextLine();
				boolean flag3 =true;
				List<Task> taskList= new ArrayList<Task>();
				while(flag3) {
					Task task= new Task();
					System.out.println("Enter the Task Id: ");
					task.setTid(sc.nextInt());
					
					sc.nextLine();
					System.out.println("Enter the Task Name: ");
					task.setTname(sc.nextLine());
					
					System.out.println("Enter the Task Status: ");
					task.setStatus(sc.nextLine());
					
					System.out.println("for add more Task Press 1 , else click Another number");
					int key=sc.nextInt();
					if(key!=1) flag3= false;
					taskList.add(task);
					service.taskSave(task);
				}
				empList.add(emp);
				emp.setTask(taskList);
				System.out.println("for add more Employee Press 1 , else click Another number");
				int key=sc.nextInt();
				if(key!=1) flag2= false;
				service.empSave(emp);
			}
			mgr.setEmp(empList);
			service.mgrSave(mgr);
			break;
		case 2:
			System.out.println("Enter the Manager ID To Fetch Details of Task: ");
			service.viewTaskbyMgr(sc.nextInt());
			break;
		case 3:
			System.out.println("Enter the Employee ID To Fetch Details of Task: ");
			service.viewTaskbyEmp(sc.nextInt());
			break;
		case 4 :
			System.out.println("Enter the Manager id to check & update the task ");
			int mid=sc.nextInt();
			System.out.println("Enter the Employee id");
			int eid= sc.nextInt();
			service.taskUpdate(mid, eid);
			break;
		case 6:
			flag=false;
			break;
		default: System.out.println("Thank you for using");
			break;
		}
	}
}
}
