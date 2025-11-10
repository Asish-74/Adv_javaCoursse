package com.Services;


import java.util.List;
import java.util.Scanner;

import com.Entity.Admin;
import com.Entity.Doctor;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class DoctorServices {
	private static EntityManagerFactory factory;
	private static EntityManager manager;
	private static EntityTransaction transaction;
	Scanner sc = new Scanner(System.in);
	static {
		factory = Persistence.createEntityManagerFactory("asish");
		manager = factory.createEntityManager();
		transaction = manager.getTransaction();
	}
	
	public void save(Doctor doctor, String adminEmail) {
		transaction.begin();
		try {
			
			Query query = manager.createQuery("select a.id from Admin a where a.email = :email");
			query.setParameter("email", adminEmail);
			Integer adminId = (Integer) query.getSingleResult(); // we found the admin Id 
			
			Admin admin = manager.find(Admin.class, adminId);
			if(admin!=null) {
				doctor.setAdmin(admin);
				manager.persist(doctor);
				transaction.commit();
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public Doctor fetch(String email, String password) {
		Doctor doctor =null;
		transaction.begin();
		Query query = manager.createQuery("select d from Doctor d where d.demail = :email  AND d.dpassword= :password");
		query.setParameter("email", email);
		query.setParameter("password", password);
		 List<Doctor> doctors = query.getResultList(); 

		    if (!doctors.isEmpty()) {
		    	transaction.commit();
		    	return doctors.get(0); 
		    } else {
		    	transaction.commit();
		    	return null; 
		    }
	}
	
}
