package demoHibernate.demo;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import demoHibernate.Entity.Accounts;
import demoHibernate.Entity.Bank;
import demoHibernate.Entity.Car;
import demoHibernate.Entity.Engine;
import demoHibernate.Service.Bank_AccountServices;

public class BankDriver {
public static void main(String[] args) {
//  EntityManagerFactory factory= Persistence.createEntityManagerFactory("asish");
//  EntityManager manager= factory.createEntityManager();
//  EntityTransaction transaction=manager.getTransaction();
//	
//	Bank bank= new Bank();
//	bank.setId(101);
//	bank.setName("SBI");
//	
//	
//	Accounts ac1 = new Accounts();
//	ac1.setAcid(101);
//	ac1.setAcname("Asish");
//	ac1.setAcbalance(500000);
//	
//	Accounts ac2 = new Accounts();
//	ac2.setAcid(102);
//	ac2.setAcname("Deepak");
//	ac2.setAcbalance(550000);
//	
//	List<Accounts> accounts= new ArrayList<Accounts>();
//	accounts.add(ac1);
//	accounts.add(ac2);
//	
//	
//	transaction.begin();
//	manager.persist(bank);
//	bank.setAccounts(accounts);
//	manager.persist(ac1);
//	manager.persist(ac2);
//	transaction.commit();
	Scanner sc = new Scanner(System.in);
	Bank_AccountServices services= new Bank_AccountServices();
	boolean flag= true;
	
	System.out.println("Welcome to Car Management System!!");
	while (flag) {
		System.out.println("1. Enter 1 to save Bank with Accounts : ");
		System.out.println("2. Enter 2 to delete Bank : ");
		System.out.println("3. Enter 3 to delete Account : ");
//		System.out.println("4. Enter 4 to fetch car : ");
		System.out.println("5. Enter 5 to Update Bank with Accounts  : ");
		System.out.println("6.Enter 6 to Exit !!");
		System.out.println("Enter your Choice : ");
		int input = sc.nextInt();
		switch (input) {

		case 1:
			// Students student= new Students();
			Bank bank=new Bank();
			System.out.println("Enter Bank Id : ");
			bank.setId(sc.nextInt());
			sc.nextLine();
			System.out.println("Enter Bank Name : ");
			bank.setName(sc.nextLine());
			List<Accounts> acList= new ArrayList<Accounts>();
			
			
			boolean flag2=true;
			while(flag2) {
					Accounts accounts= new Accounts();
					System.out.println("Create Accounts....");
					System.out.println("Enter Account Id : ");
					accounts.setAcid(sc.nextInt());
					System.out.println("Enter Account name: ");
					sc.nextLine();
					accounts.setAcname(sc.nextLine());
					System.out.println("Enter Account Balance : ");
					accounts.setAcbalance(sc.nextInt());
					
					acList.add(accounts);
					services.saveAccounts(accounts); // after add the casecade we dont call this metho djust call the parent method where the persist method are used for parent data saving
					System.out.println("for add more account Press 1 , else click Another number");
					int key=sc.nextInt();
					if(key!=1) flag2= false; 
			}
			bank.setAccounts(acList);
			services.saveBank(bank);
			break;
			
		case 2:
//			Bank bank2 = new Bank();
			System.out.println("Enter Bank Id : ");
			int bankId=sc.nextInt();
			services.deleteBank(bankId);
			break;
		case 3:
			System.out.println("Enter Bank Id : ");
			int bid=sc.nextInt();
			System.out.println("Enter Account Id : ");
			int acid=sc.nextInt();
			services.deleteAcount(bid, acid);
			break;
//		case 5:
//			Bank bank3=new Bank();
//			System.out.println("Enter Bank Id : ");
//			bank3.setId(sc.nextInt());
//			
			
		case 6:
			flag=false;
			System.out.println("thanks for using");
			break;
			
		default:
			System.out.println("invalid input");

		}
	}
	
	
	
	
}
}
