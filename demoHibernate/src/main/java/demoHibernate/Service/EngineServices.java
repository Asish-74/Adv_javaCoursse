package demoHibernate.Service;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import demoHibernate.Entity.Car;
import demoHibernate.Entity.Engine;

public class EngineServices {
    private static EntityManagerFactory factory;
    private static EntityManager manager;
    private static EntityTransaction transaction;

    static {
        factory = Persistence.createEntityManagerFactory("asish");
        manager = factory.createEntityManager();
        transaction = manager.getTransaction();
    }

    Scanner sc = new Scanner(System.in);

    public void save(Engine engine) {
        manager.persist(engine);
    }

    public void delete(int eid, int carId) {
        Engine engine = manager.find(Engine.class, eid);
        Car car = manager.find(Car.class, carId);

        if (car != null && engine != null) {
            transaction.begin();
            car.setEngine(null);
            manager.remove(engine);
            transaction.commit();
            System.out.println("Engine deleted successfully!");
        } else {
            System.out.println("Invalid Engine or Car id!");
        }
    }

    public void update(int eid) {
        Engine engine = manager.find(Engine.class, eid);
        if (engine != null) {
            transaction.begin();
            System.out.println("Enter new Fuel type:");
            String newFuel = sc.nextLine();
            engine.setFuel(newFuel);
            manager.merge(engine);
            transaction.commit();
            System.out.println("Engine updated successfully!");
        } else {
            System.out.println("Invalid Engine id!!");
        }
    }

    public void fetchAll() {
        System.out.println("Enter Engine id:");
        int id = sc.nextInt();
        Query query = manager.createQuery("from Engine e where e.eid = :eid");
        query.setParameter("eid", id);
        List<Engine> resultList = query.getResultList();
        for (Engine e : resultList) {
            System.out.println(e.getEid() + " " + e.getFuel() + " " + e.getCc());
        }
    }
}
