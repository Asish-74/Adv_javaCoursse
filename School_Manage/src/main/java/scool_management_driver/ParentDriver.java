package scool_management_driver;

import java.util.List;
import java.util.Scanner;

import school_management_entity.Parent;
import school_management_services.ParentService;


public class ParentDriver {
public static void main(String[] args) {
	ParentService psc=new ParentService();
	boolean flag = true;
	
	Scanner sc= new Scanner (System.in);
	while(flag) {
		System.out.println("Insert details->(1) || Update Details -> (2) || for Delete -> (3) || Fetch Details ->(4) || for Exit->(5)");
		System.out.print("Enter your Choice:: ");
		int inp=sc.nextInt();
		
		switch (inp) {
		case 1:// insert
			System.out.println("Enter the Id:: ");
			int id=sc.nextInt();
			
			sc.nextLine();
			System.out.println("Enter the Parent Name:: ");
			String pname=sc.nextLine();
			
			System.out.println("Enter the Student Name:: ");
			String sname=sc.nextLine();
			
			Parent parent=new Parent();
			parent.setId(id);
			parent.setPname(pname);
			parent.setSname(sname);
			
			int res1=psc.save(parent);
			if(res1!=0) System.out.println("Data Saved...........");
			else System.out.println("Data not Saved.............");
			break;
			
		case 2:// update
			sc.nextLine();
			System.out.println("Enter the Name to Update:: ");
			String scname=sc.nextLine();
			System.out.print("Eneter id :: ");
			int scid=sc.nextInt();
			
			int res2=psc.update(scname, scid);
			if(res2!=0) System.out.println("Data Updated.......");
			else System.out.println("data Not Updated.........");
			break;
			
			case 3:// delete
				System.out.print("Enter the ID:: ");
				int scid2=sc.nextInt();
				
				if (psc.delete(scid2)!=0) System.out.println("Data Deleted .........");
				else System.out.println("data not deleted........");
				break;
			case 4:  // fetch
				List<Parent> list= psc.fetchall();
				if(list!=null) {
					for(Parent ele:list) {
						System.out.println(ele);
					}
				}
				else {
					System.out.println("Data not found");
				}
				break;
				
			case 5:// exit
				flag=false;
				psc.exit();
				break;
		default:
			break;
		}
	}
	sc.close();

}
}
