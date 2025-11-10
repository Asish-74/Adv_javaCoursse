package demoHibernate.demo;

import java.util.Scanner;
import demoHibernate.Entity.Student;
import demoHibernate.Service.StudentService;

public class TestDriver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();
        boolean flag = true;

        System.out.println("Welcome to School Management System!!");

        while (flag) {
            System.out.println("1. Enter 1 to save student data");
            System.out.println("2. Enter 2 to delete student data");
            System.out.println("3. Enter 3 to update student data");
            System.out.println("4. Enter 4 to Fetch Data !!");
            System.out.println("5. Enter 5 to exit !!");

            int input = sc.nextInt();
            switch (input) {

                case 1:
                    Student student = new Student();

                    System.out.println("Enter Student Id : ");
                    student.setId(sc.nextInt());
                    sc.nextLine(); // consume newline

                    System.out.println("Enter Student Name : ");
                    student.setName(sc.nextLine());

                    System.out.println("Enter Student Age : ");
                    student.setAge(sc.nextInt());

                    service.save(student);
                    break;

                case 2:
                    System.out.println("Enter Student id to delete : ");
                    service.delete(sc.nextInt());
                    break;
                case 3:
                    System.out.println("Enter Student id to update : ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline
                    service.update(id);
                    break;
                case 4:
                	service.fetchAll();
                	break;
                case 5:
                    System.out.println("Thanks for using!!!");
                    flag = false;
                    break;
                default:
                    System.out.println("Invalid input!!!");
            }
        }
        sc.close();
    }
}
