package demoHibernate.demo;


import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import demoHibernate.Entity.Student;
import demoHibernate.Entity.Teacher;

public class Driverrr {
//	public static void main(String[] args) {
//		// establishing to database
//		EntityManagerFactory factory = Persistence.createEntityManagerFactory("asish");
//		System.out.println("Factory created: " + factory);
//
//		//to perform curd operation
//		EntityManager manager = factory.createEntityManager();
//		System.out.println("EntityManager created: " + manager);
//
//		Student student = new Student();
//		student.setId(104);
//		student.setName("narayan");
//		student.setAge(22);
//		
//		// commit
//		EntityTransaction transaction = manager.getTransaction();
//		System.out.println(manager+ " Student tables created");
//		int id=101;
//		Student st=manager.find(Student.class, id );
//		if(st!=null) {
//			transaction.begin();
//			manager.persist(student); //executing the query
//			transaction.commit();
//			System.out.println("Student ID: "+st.getId()+" Student Name: "+st.getName()+" Student age: "+ st.getAge());
//		}else {
//			System.out.println("invalid id");
//		}
//		
//		
////		for teacher entity
//		Teacher teacher= new Teacher();
//		teacher.setId(1);
//		teacher.setName("Girish");
//		teacher.setAge(28);
//		EntityTransaction transaction1 = manager.getTransaction();
//		int id2=1;
//		Teacher th=manager.find(Teacher.class, id2);
//		if(th!=null) {
//			transaction1.begin();
//			manager.persist(teacher);
//			transaction1.commit();
//			System.out.println("Teacher ID: "+th.getId()+" Teacher Name: "+th.getName()+" Teacher age: "+ th.getAge());
//		}else {
//		}
//	}
	
	public static void main(String[] args) {
        // Step 1: Create EntityManagerFactory using persistence.xml unit "asish"
		// establishing connection to database
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("asish");
        System.out.println("Factory created: " + factory);

        // Step 2: Create EntityManager to interact with database
        EntityManager manager = factory.createEntityManager();
        System.out.println("EntityManager created: " + manager);

        // ---------------- For Student Entity ----------------
        Student student = new Student();
        student.setId(105);
        student.setName("Pratap Rana");
        student.setAge(35);

        // Step 3: Begin Transaction
        EntityTransaction transaction = manager.getTransaction();

        // Always begin transaction before persist/update/remove
        transaction.begin();

        // persist() → inserts object into DB
//        manager.persist(student);

        // Step 4: Commit the transaction (saves changes permanently)
//        transaction.commit();

        // find() → retrieves entity from DB based on primary key
        int id = 103; // we saved 104, so use 104
        Student st = manager.find(Student.class, id);
        if (st != null) {
        	
        	st.setName("Ashutosh Swain");
        	st.setAge(23);
        	manager.merge(st); // execute the update querry
        	System.out.println("data Updated");
        	transaction.commit();
        	
        	
            System.out.println("Student ID: " + st.getId() + 
                               " Student Name: " + st.getName() + 
                               " Student age: " + st.getAge());
        } else {
            System.out.println("Invalid Student ID");
        }

        // ---------------- For Teacher Entity ----------------
        Teacher teacher = new Teacher();
        teacher.setId(2);
        teacher.setName("Raveesh");
        teacher.setAge(45);

        // Step 5: Begin new transaction for Teacher
//        EntityTransaction transaction1 = manager.getTransaction();
        transaction.begin();
        
//        manager.remove(teacher); // for remove any record 
        // persist() → inserts Teacher object
        manager.persist(teacher);

        // Commit Teacher save
        transaction.commit();

        // Fetch teacher by ID
        int id2 = 2;
        Teacher th = manager.find(Teacher.class, id2);
        if (th != null) {
            System.out.println("	Teacher ID: " + th.getId() + 
                               " Teacher Name: " + th.getName() + 
                               " Teacher age: " + th.getAge());
        } else {
            System.out.println("Invalid Teacher ID");
        }

        // Step 6: Close EntityManager and Factory
        manager.close();
        factory.close();
    }
	
	
}
