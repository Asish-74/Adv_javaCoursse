package scool_management_driver;

import java.util.List;
import java.util.Scanner;

import school_management_entity.School;
import school_management_services.SchoolService;

public class schoolDriver {
public static void main(String[] args) {
	SchoolService scService= new SchoolService(); // for saved method it created
	boolean flag=true;
	
	Scanner sc= new Scanner(System.in);
	System.out.println("Wellcome to My School");	
	while(flag) {
		System.out.println("Insert details->(1) || Update Details -> (2) || Fetch Details -> (3) || for Delete ->(4) || for Exit->(5)");
		System.out.println("Enter your Choice:: ");
		int choice= sc.nextInt();
		switch(choice) {
		case 1: // SAVE School records 
			System.out.println("Eneter id :: ");
			int id=sc.nextInt();
			
			System.out.println("Enter the Name:: ");
			String name=sc.next();
			
			System.out.println("Enter the Address:: ");
			String Address=sc.next();
			School school =new School();
			school.setId(id);
			school.setName(name);
			school.setAddress(Address);
			
			int res= scService.save(school);
			if(res!=0) {
				System.out.println("Data Saved.....");
			}
			else {
				System.out.println("not Saved!!!!");
			}
			break;
			
		case 2:  // UPDATE SCHOOL DATA 
			System.out.println("Enter the Name to Update:: ");
			String scname=sc.next();
			System.out.println("Eneter id :: ");
			int scid=sc.nextInt();
			
			int res1=scService.update(scname, scid);
			if(res1!=0) System.out.println("Data Updated.......");
			else System.out.println("data Not Updated.........");
			break;
		case 3: // view school data 
			List<School> list= scService.fetchall();
			if(list!=null) {
				for(School ele:list) {
					System.out.println(ele);
				}
			}
			else {
				System.out.println("Data not found");
			}
			break;
		case 4: //
			System.out.println("Enter the id to be delete:: ");
			int scid1= sc.nextInt();
			int res2=scService.delete(scid1);
			if(res2!=0) System.out.println("Data Deleted.......");
			else System.out.println("data Not Deleted.........");
			break;
		case 5:
			scService.exit();
			flag=false;
			break;
		}
	}
	sc.close();
}
}
