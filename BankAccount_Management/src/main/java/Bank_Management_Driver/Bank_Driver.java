package Bank_Management_Driver;

import java.util.Scanner;
import Bank_Management_Entity.Bank;
import Bank_Management_services.Bank_Services;

public class Bank_Driver {
	public static void main(String[] args) {
		Bank_Services bkServices = new Bank_Services();
		Scanner sc = new Scanner(System.in);

		System.out.println("Insert details->(1) || Update Details -> (2) || Fetch Details -> (3) || Delete ->(4) || Exit->(5)");
		System.out.print("Enter your Choice: ");
		int choice = sc.nextInt();

		switch (choice) {
		case 1:
			System.out.print("Enter Bank Account Number: ");
			long Ac_no = sc.nextLong();
			sc.nextLine(); // consume newline

			System.out.print("Enter Customer Name: ");
			String Name = sc.nextLine();

			System.out.print("Enter Phone Number: ");
			long Phone = sc.nextLong();

			Bank bank = new Bank();
			bank.setAc_no(Ac_no);
			bank.setName(Name);
			bank.setPhone(Phone);

			bkServices.insert(bank);
			break;

		case 2:
		case 3:
		case 4:
		case 5:
			System.out.println("Feature not implemented yet.");
			break;

		default:
			System.out.println("Invalid Choice.");
		}

		sc.close();
	}
}
