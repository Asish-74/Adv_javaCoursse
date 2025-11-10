package com.Driver;

import com.Entity.Car1;
import com.Entity.Engine1;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

//import com.Entity.Car1;

public class CarEngine_Driver {
public static void main(String[] args) {
	EntityManagerFactory factory = Persistence.createEntityManagerFactory("asish");
	EntityManager manager = factory.createEntityManager();
	EntityTransaction transaction = manager.getTransaction();
	
	
//	insering data 
//	Car1 car= new Car1();
//	car.setCid(1);
//	car.setName("Benz");
//	car.setPrice(8998786);
//	
//	Engine1 engine= new Engine1();
//	engine.setEid(101);
//	engine.setFuel("Petrol");
//	engine.setCc(3900);
//	
//	car.setEngine1(engine);
//	engine.setCar1(car);
//	transaction.begin();
//	manager.persist(car);
//	transaction.commit();
	
	
	// Fetching data 
	
//	transaction.begin();
//	Car1 car = manager.find(Car1.class, 1);
//	if(car!=null) {
//		Engine1 engine= car.getEngine1();
//		System.out.println(car.getName()+" has "+engine.getFuel());
//	}
//	
//	Engine1 engine1=manager.find(Engine1.class, 101);
//	if(engine1!=null) {
//		Car1 car1 =engine1.getCar1();
//		System.out.println(car1.getName()+ " has cc is "+ engine1.getCc());
//	}
	
//	Deleting car is not possible 
	// bcz Foreign key constraint error
	// but it possible if we use cascadeType in car 
	
//	transaction.begin();
//	Car1 car1= manager.find(Car1.class, 2);
//	if(car1!=null) {
//		manager.remove(car1);
//		transaction.commit();
//	}
	
	
	transaction.begin();
	Engine1 engine2 = manager.find(Engine1.class, 102);
	if(engine2!=null) {
		manager.remove(engine2);
		transaction.commit();
	}
	
}
}
