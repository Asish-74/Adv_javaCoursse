package com.Services;


import java.util.List;
import java.util.Scanner;

import com.Entity.Owner;
import com.Entity.Pets;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OwnerPetServices {
	private static EntityManagerFactory factory;
	private static EntityManager manager;
	private static EntityTransaction transaction;
	Scanner sc = new Scanner(System.in);
	static {
		factory = Persistence.createEntityManagerFactory("asish");
		manager = factory.createEntityManager();
		transaction = manager.getTransaction();
	}
	public void saveOwner(Owner owner) {
		transaction.begin();
		manager.persist(owner);
		transaction.commit();
	}
	
	public void savePets_ExistingOwner(int id, Pets pet) {
		transaction.begin();
		Owner owner = manager.find(Owner.class, id);
		if (owner != null) {
			List<Pets> lists = owner.getPet();
			pet.setOwner(owner);
			lists.add(pet);
			owner.setPet(lists); 
			 manager.persist(pet);
		}
		transaction.commit();
	}
	public void fetchByOwner(int oid) {
		Owner owner = manager.find(Owner.class, oid);
		if(owner!=null) {
			List<Pets> list= owner.getPet();
//			System.out.println(owner.getName());
			for(Pets pets:list) System.out.println(owner.getName()+" has "+ pets.getPname());
		}else System.out.println("The owner id does not Exist...");
	}
	public void fetchByPet(int pid) {
		 Pets pets = manager.find(Pets.class, pid);
		 if(pets!=null) {
			 Owner owner = pets.getOwner();
			 System.out.println("Pets id is "+pets.getPid()+" and it's name is "+pets.getPname()+" and it's owner is "+ owner.getName() );
		 }
	}
	
	public void ddeleteOwnerWithPets(int oid) {
		transaction.begin();
		Owner owner = manager.find(Owner.class, oid);
		if(owner!=null) {
			manager.remove(owner);
			transaction.commit();
		}else System.out.println("The owner id does not Exist...");
	}
	public void deletePet(int pid) {
	    transaction.begin();
	    Pets pets = manager.find(Pets.class, pid);
	    if (pets != null) {
	        Owner owner = pets.getOwner();
	        if (owner != null) {
	            owner.getPet().remove(pets); // remove the pet from the owner's list
	            owner.setPet(owner.getPet()); // update list back
	        }
	        pets.setOwner(null);
	        manager.remove(pets);
	        transaction.commit();
	        System.out.println("Pet deleted successfully!");
	    } else {
	        System.out.println("Pet not found!");
	        transaction.rollback();
	    }
	}

}
