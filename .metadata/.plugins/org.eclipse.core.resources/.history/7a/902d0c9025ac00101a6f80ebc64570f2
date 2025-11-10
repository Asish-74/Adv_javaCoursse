package com.Services;

import java.util.List;
import java.util.Scanner;

import com.Entity.Admin;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class AdminServices {
	private static EntityManagerFactory factory;
	private static EntityManager manager;
	private static EntityTransaction transaction;
	Scanner sc = new Scanner(System.in);
	static {
		factory = Persistence.createEntityManagerFactory("asish");
		manager = factory.createEntityManager();
		transaction = manager.getTransaction();
	}
	
	public void save(Admin admin) {
		transaction.begin();
		manager.persist(admin);
		transaction.commit();
	}
	public List<Admin> fetch(String email, String password) {
		Query query = manager.createQuery("FROM Admin a where a.email= :email AND a.password= :password");
		query.setParameter("email", email);
		query.setParameter("password", password);
		List<Admin> resultList= query.getResultList();
		return  resultList;
	}
}
