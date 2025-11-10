package com.Driver;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.Entity.Owner;
import com.Entity.Pets;
import com.Services.OwnerPetServices;

public class Owner_Pet_Driever {
	public static void main(String[] args) {
		OwnerPetServices services = new OwnerPetServices();
		Scanner sc = new Scanner(System.in);
		boolean flag = true;
		while (flag) {
			System.out.println("Enter 1 To save Data: ");
			System.out.println("Enter 2 To Save more Pets in Existing Owner: ");
			System.out.println("Enter 3 To Fetch Details of  Owner: ");
			System.out.println("Enter 4 To Fetch Details of  Pet: ");
			System.out.println("Enter 5 To Delete Owner with Pets: ");
			System.out.println("Enter 6 To Delete  Pets: ");
			System.out.println("Enter 7 To exit: ");
			int key = sc.nextInt();
			switch (key) {
			case 1:
				Owner owner = new Owner();
				System.out.println("Now Enter the Owner Details");
				System.out.println("Enter the Owner ID : ");
				int oid = sc.nextInt();
				owner.setId(oid);
				sc.nextLine();
				System.out.println("Enter the Owner Name: ");
				owner.setName(sc.nextLine());

				List<Pets> list = new ArrayList<Pets>();
				boolean flag2 = true;

				while (flag2) {
					Pets pets = new Pets();
					System.out.println("Enter the Pet Details");
					System.out.println("Enter the Pet ID : ");
					int pid = sc.nextInt();
					pets.setPid(pid);
					sc.nextLine();
					System.out.println("Enter the Pet Name: ");
					pets.setPname(sc.nextLine());
					System.out.println("Enter the Pet Type: ");
					pets.setType(sc.next());
					pets.setOwner(owner);
					list.add(pets);
					System.out.println("if you want to add more pets then click 1 else click any number: ");
					int inp = sc.nextInt();
					if (inp != 1)
						flag2 = false;
				}
				owner.setPet(list);
				services.saveOwner(owner);
				System.out.println("Owner and pet deatils saved");
				System.out.println("========================================");
				break;
			case 2:
			    System.out.println("Add Pets Existing Owner");
			    System.out.println("Enter the Owner ID: ");
			    int id = sc.nextInt();
			    boolean flag3 = true;

			    while (flag3) {
			        Pets pets = new Pets();
			        System.out.println("Enter the Pet Details");

			        System.out.println("Enter the Pet ID : ");
			        pets.setPid(sc.nextInt());
			        sc.nextLine(); // consume newline

			        System.out.println("Enter the Pet Name: ");
			        pets.setPname(sc.nextLine());

			        System.out.println("Enter the Pet Type: ");
			        pets.setType(sc.next());

			        // Save the pet to the existing owner (service will set owner)
			        services.savePets_ExistingOwner(id, pets);

			        System.out.println("If you want to add more pets, press 1, else any other number: ");
			        int inp = sc.nextInt();
			        if (inp != 1) flag3 = false;
			    }
			    System.out.println("========================================");
			    break;

			case 3:
				Owner owner2=new Owner();
				System.out.println("Enter the Owner id to Fetch Details: ");
				int oid2=sc.nextInt();
				owner2.setId(oid2);
				services.fetchByOwner(oid2);
				System.out.println("========================================");
				break;
			case 4:
				Pets pets= new Pets();
				System.out.println("Enter the Pets ID to Fetch the Name of Owner: ");
				int pid= sc.nextInt();
				pets.setPid(pid);
				services.fetchByPet(pid);
				System.out.println("========================================");
				break;
			case 5:
				System.out.println("Enter the Owner id: ");
				services.ddeleteOwnerWithPets(sc.nextInt());
				break;
			case 6:
				System.out.println("Enter the Pet id: ");
				services.deletePet(sc.nextInt());
				System.out.println("========================================");
				break;
			case 7: 
				System.out.println("thank you for using");
				System.out.println("========================================");
				flag=false;
				break;
			default:
				break;
			}
		}
		sc.close();
	}
}
