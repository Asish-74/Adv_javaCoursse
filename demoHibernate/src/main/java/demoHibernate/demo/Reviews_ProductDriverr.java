package demoHibernate.demo;

import java.util.Scanner;

import demoHibernate.Entity.Product;
import demoHibernate.Entity.Reviews;
import demoHibernate.Service.Reviews_ProductServices;

public class Reviews_ProductDriverr {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	Reviews_ProductServices services=new Reviews_ProductServices();
	boolean flag= true;
	System.out.println("Welcome to Car Management System!!");
	while(flag) {
		System.out.println("1. Enter 1 to save  Reviews With Product: ");
//		System.out.println("2. Enter 2 to Fetch Task by Manager : ");
//		System.out.println("3. Enter 3 to Fetch Task by Employee : ");
//		System.out.println("2. Enter 2 to delete Bank : ");
//		System.out.println("3. Enter 3 to delete car : ");
//		System.out.println("4. Enter 4 to fetch car : ");
//		System.out.println("5. Enter 5 to Update Bank with Accounts  : ");
		System.out.println("5.Enter 5 to Exit !!");
		System.out.println("Enter your Choice : ");
		int input = sc.nextInt();
		switch (input) {
		case 1:
			Product product =new Product();
			System.out.println("enter the product id: ");
			product.setPid(sc.nextInt());
			System.out.println("Enter the product name: ");
			product.setPname(sc.nextLine());
			sc.nextLine();
			System.out.println("Enter the Product Price: ");
			product.setPrice(sc.nextInt());
			services.saveProduct(product);
			
			Reviews reviews= new Reviews();
			boolean flag2= true;
			while(flag2) {
				System.out.println("Enter the Reviws ID: ");
				reviews.setRid(sc.nextInt());
				sc.nextLine();
				System.out.println("Enter the Reviws Message: ");
				reviews.setMsg(sc.nextLine());
				reviews.setProduct(product);
				System.out.println("for add more Reviews Press 1 , else click Another number");
				int key=sc.nextInt();
				if(key!=1) flag2= false;
				services.saveReviews(reviews); 
			}		
			break;
		case 6:
			flag=false;  
			break;
		default:
			break;
		}
	}
}
}
