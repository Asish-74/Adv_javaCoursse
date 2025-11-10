package demoHibernate.demo;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import demoHibernate.Entity.Car;
import demoHibernate.Entity.Engine;
import demoHibernate.Service.CarServices;

public class CarDriver {
	
//	public static void main(String[] args) {
//		EntityManagerFactory factory = Persistence.createEntityManagerFactory("asish");
//	    EntityManager manager = factory.createEntityManager();
//	    EntityTransaction transaction = manager.getTransaction();
//	    
//	    Car car= new Car();
//	    car.setId(101);
//	    car.setName("BMW");
//	    car.setPrice(784999);
//	    
//	    Engine engine=new Engine();
//	    engine.setEid(1);
//	    engine.setFuel("Petrol");
//	    engine.setCc(3200);
//	    
//	    car.setEngine(engine);
//	    transaction.begin();
//	    manager.persist(car);
//	    manager.persist(engine);
//	    transaction.commit();
//	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		//StudentService service= new StudentService();
		CarServices carService=new CarServices();
		boolean flag= true;


//		boolean flag = true;
		System.out.println("Welcome to Car Management System!!");
		while (flag) {
			System.out.println("1. Enter 1 to save Car with engine : ");
			System.out.println("2. Enter 2 to delete engine : ");
			System.out.println("3. Enter 3 to delete car : ");
			System.out.println("4. Enter 4 to fetch car : ");
			System.out.println("5.Enter 5 to Exit !!");
			System.out.println("Enter your Choice : ");
			int input = sc.nextInt();
			switch (input) {

			case 1:
				// Students student= new Students();
				Car car = new Car();
				System.out.println("Enter Car Id : ");
				car.setId(sc.nextInt());
				sc.nextLine();
				System.out.println("Enter Car Name : ");
				car.setName(sc.nextLine());
				System.out.println("Enter Car Price : ");
				car.setPrice(sc.nextInt());
				Engine engine = new Engine();
				System.out.println("Create Engine....");
				System.out.println("Enter Engine Id : ");
				engine.setEid(sc.nextInt());
				System.out.println("Enter Engine fuel type : ");
				sc.nextLine();
				engine.setFuel(sc.nextLine());
				System.out.println("Enter Engine cc : ");
				engine.setCc(sc.nextInt());
				carService.saveEngine(engine);
				System.out.println("setting engine...");
				car.setEngine(engine);
				carService.saveCar(car);
				break;
				
			case 2:
				System.out.println("Enter carId");
				int carId=sc.nextInt();
				System.out.println("Enter engineId");
				int eId=sc.nextInt();
				
				carService.deleteEngine(carId, eId);
				System.out.println("Engine Deleted");
				break;
			case 3:
				System.out.println("Enter carId");
				int id=sc.nextInt();
				
				
				carService.deleteCar(id);
				System.out.println("car Deleted");
				break;
				
			case 4:
				System.out.println("Enter carId");
				int cId=sc.nextInt();
				carService.fetchCar(cId);
				break;
				
			case 5 :
				
				
			case 6:
				flag=false;
				System.out.println("thanks");
				break;
				
			default:
				System.out.println("invalid input");

			}
		}
	}
}
	
    
    
