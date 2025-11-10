//package scool_management_driver;
//
//import java.util.List;
//import java.util.Scanner;
//
//import school_management_entity.Students;
//import school_management_services.StudentService;
//
//public class StudentsDriver {
//public static void main(String[] args) {
//	StudentService scr=new StudentService();
//	boolean flag = true;
//	
//	Scanner sc= new Scanner (System.in);
//	while(flag) {
//		System.out.println("Insert details->(1) || Update Details -> (2) || for Delete -> (3) || Fetch Details ->(4) || for Exit->(5)");
//		System.out.print("Enter your Choice:: ");
//		int inp=sc.nextInt();
//		
//		switch (inp) {
//		case 1:// insert
//			System.out.println("Enter the Id:: ");
//			int id=sc.nextInt();
//			
//			sc.nextLine();
//			System.out.println("Enter the Name:: ");
//			String name=sc.nextLine();
//			
//			System.out.println("Enter rhe Age:: ");
//			int age=sc.nextInt();
//			
//			Students student=new Students();
//			student.setId(id);
//			student.setName(name);
//			student.setAge(age);
//			
//			int res1=scr.save(student);
//			if(res1!=0) System.out.println("Data Saved...........");
//			else System.out.println("Data not Saved.............");
//			break;
//			
////		case 2:// update
////			sc.nextLine();
////			System.out.println("Enter the Name to Update:: ");
////			String scname=sc.nextLine();
////			System.out.print("Eneter id :: ");
////			int scid=sc.nextInt();
////			
////			int res2=scr.update(scname, scid);
////			if(res2!=0) System.out.println("Data Updated.......");
////			else System.out.println("data Not Updated.........");
////			break;
////			
////			case 3:// delete
////				System.out.print("Enter the ID:: ");
////				int scid2=sc.nextInt();
////				
////				if (scr.delete(scid2)!=0) System.out.println("Data Deleted .........");
////				else System.out.println("data not deleted........");
////				break;
////			case 4:  // fetch
////				List<Students> list= scr.fetchall();
////				if(list!=null) {
////					for(Students ele:list) {
////						System.out.println(ele);
////					}
////				}
////				else {
////					System.out.println("Data not found");
////				}
////				break;
////				
////			case 5:// exit
////				flag=false;
////				scr.exit();
////				break;
//		default:
//			break;
//		}
//	}
//	sc.close();
//}
//}
