package demoHibernate.Service;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import demoHibernate.Entity.Car;
import demoHibernate.Entity.Engine;


public class CarServices {
	private static EntityManagerFactory factory;
	private static EntityManager manager;
	private static EntityTransaction transaction;
	Scanner sc =  new Scanner(System.in);
	static {
		factory=Persistence.createEntityManagerFactory("asish");
		 manager=factory.createEntityManager();
		//System.out.println("table created!!");
		 transaction=manager.getTransaction();
	}
	public void saveCar(Car car) {
		transaction.begin();
		manager.persist(car);
		System.out.println("data saved!!!");
		transaction.commit();		
	}
	public void saveEngine(Engine engine) {
		transaction.begin();
		manager.persist(engine);
		System.out.println("data saved!!!");
		transaction.commit();		
	}
	
//	public void update(int carId, int eId ) {
////		Engine engine =manager.find(Engine.class, id);
////		if(engine!=null) {
////			transaction.begin();
////			manager.merge(engine);
////			transaction.commit();
////		}
//		
//		transaction.begin();
//		Car car =manager.find(Car.class, carId);
//		if(car!=null) {
////			we can update car also
//			Engine engine=car.getEngine();
//			if(engine!=null) {
//				engine.setFuel(fuel);
//			}
//			manager.merge(engine);
//			transaction.commit();
//		}
//		
//	}
	
	public void deleteEngine(int carId, int engineId) {
		transaction.begin();
		 Car car=manager.find(Car.class, carId);
		Engine engine= manager.find(Engine.class, engineId);
		if(car!=null) {
			car.setEngine(null);
			if(engine!=null) {
				manager.remove(engine);
				transaction.commit();
			}
		}
		
	}
	public void deleteCar(int carId) {
		transaction.begin();
		Car car=manager.find(Car.class, carId);
		if(car!=null) {
				manager.remove(car);
				transaction.commit();
		}
		
	}
	
	public void fetchCar(int id) {
		Car car=manager.find(Car.class, id);
		if(car!=null) {
			System.out.println(car.getId() + " "+ car.getName()+" "+ car.getPrice());
		}
		
	}
}
