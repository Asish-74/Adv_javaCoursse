package demoHibernate.Service;

import java.util.List;
import java.util.Scanner;

import javax.persistence.Query;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import demoHibernate.Entity.Student;

public class StudentService {
    private static EntityManagerFactory factory;
    private static EntityManager manager;
    private static EntityTransaction transaction;
    Scanner sc = new Scanner(System.in);

    static {
        factory = Persistence.createEntityManagerFactory("asish");
        manager = factory.createEntityManager();
        transaction = manager.getTransaction();
    }

    public void save(Student student) {
        transaction.begin();
        manager.persist(student);
        transaction.commit();
        System.out.println("Data saved!!!");
    }

    public void delete(int id) {
        Student student = manager.find(Student.class, id);
        if (student != null) {
            transaction.begin();
            manager.remove(student);
            transaction.commit();
            System.out.println("Student deleted");
        } else {
            System.out.println("Invalid id!!");
        }
    }

    public void update(int id) {
        Student student = manager.find(Student.class, id);
        if (student != null) {
            transaction.begin();
            System.out.println("Enter new Name : ");
            String newName = sc.nextLine();
            student.setName(newName);
            manager.merge(student);
            transaction.commit();
            System.out.println("Student updated");
        } else {
            System.out.println("Invalid id!!");
        }
    }
    
    public void fetchAll() {
    	System.out.println("enter the id");
    	int id=sc.nextInt();
    	sc.nextLine();
//    	System.out.println("Enter the name");
//    	String name= sc.nextLine();
//    	Query query= manager.createQuery("from Student s where s.id=?1 and s.name = ?2");
//    	Query query= manager.createQuery("from Student s where s.id=?1"); // postional parameter
//    	Query query= manager.createQuery("from Student"); // named parameter
//    	Query query= manager.createQuery("from Student s where s.age>=:age and s.name=:name"); // named parameter
//    	query.setParameter(1, id);
//    	query.setParameter(1, "Asish Khuntia");
//    	query.setParameter(2, name);
    	
    	Query query = manager.createQuery("from Car c  where c.id = :id"); // named parameter
        query.setParameter("id", id);
    	List<Student> resultList=query.getResultList();
    	for(Student student:resultList ) {
    		System.out.println(student.getId() + " "+ student.getName()+ " "+student.getAge());
    	}
    }
}
