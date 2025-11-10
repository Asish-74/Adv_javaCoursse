package demoHibernate.Service;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import demoHibernate.Entity.Product;
import demoHibernate.Entity.Reviews;

public class Reviews_ProductServices {
	private static EntityManagerFactory factory;
	private static EntityManager manager;
	private static EntityTransaction transaction;
	static {
		factory = Persistence.createEntityManagerFactory("asish");
		manager = factory.createEntityManager();
	    transaction = manager.getTransaction();
	}
	
	public void saveProduct (Product product) {
		transaction.begin();
		manager.persist(product);
		transaction.commit();
	}
	public void saveReviews (Reviews review) {
		transaction.begin();
		manager.persist(review);
		transaction.commit();
	}
	
}
