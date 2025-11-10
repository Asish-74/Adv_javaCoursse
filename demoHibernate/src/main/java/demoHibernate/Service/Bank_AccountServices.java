package demoHibernate.Service;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.OneToMany;
import javax.persistence.Persistence;

import demoHibernate.Entity.Accounts;
import demoHibernate.Entity.Bank;

public class Bank_AccountServices {
    private EntityManagerFactory factory;
    private EntityManager manager;
    private EntityTransaction transaction;

    public Bank_AccountServices() {
        factory = Persistence.createEntityManagerFactory("asish");
        manager = factory.createEntityManager();
        transaction = manager.getTransaction();
    }

    public void saveBank(Bank bank) {
        transaction.begin();
        manager.persist(bank);
        transaction.commit();
        System.out.println("Bank saved!!!");
    }

    public void saveAccounts(Accounts accounts) {
        transaction.begin();
        manager.persist(accounts);
        transaction.commit();
        System.out.println("Account saved!!!");
    }
    
    public void updateBank(int id) {
    	transaction.begin();
    	Bank bank=manager.find(Bank.class, id);
    	if(bank!=null) {
//    		bank.setName("...."); for update the name of bank 
    		List<Accounts> list=bank.getAccounts();
    		for(Accounts accounts:list) {
    			accounts.setAcbalance(accounts.getAcbalance()+100);
    			manager.merge(accounts);
    		}
    		manager.merge(bank);
    		transaction.commit();
    		
    	}
    }
    
    public void deleteAcount(int bid, int acid) {
    	transaction.begin();
    	Bank bank = manager.find(Bank.class, bid);
    	if(bank!=null) {
    		Accounts ac= manager.find(Accounts.class, acid);
    		if(ac!=null) {
    			bank.getAccounts().remove(ac); // delete the account object inside the account table by using list method 
    			// this statement in third table changes are seen 
    			//delete account
    			manager.remove(ac);
    			manager.merge(bank);
    			System.out.println("Data removed");
    	    	transaction.commit();
    	    	
    		}
    	}
    	
    }
    
//    public void updateAccount(int id) {
//    	Accounts actoupdate=null;
//    	
//    	transaction.begin();
//    	Bank bank=manager.find(Bank.class, id);
//    	if(bank!=null) {
////    		bank.setName("...."); for update the name of bank 
//    		List<Accounts> list=bank.getAccounts();
//    		for(Accounts accounts:list) {
//    			accounts.setAcbalance(accounts.getAcbalance()+100);
//    			manager.merge(accounts);
//    		}
//    		manager.merge(bank);
//    		transaction.commit();
//    		
//    	}
//    }
    
    
//    public void deleteAc(int acid ) {
//    	transaction.begin();
//    	Accounts accounts= manager.find(Accounts.class, acid);
//    	if(accounts!=null) {
//    		manager.remove(accounts);
//    		
//    	}
//    }
    public void deleteBank(int bankId) {
    	transaction.begin();
    	Bank bank= manager.find(Bank.class, bankId);
    	if(bank!=null) {
    		manager.remove(bank); // i am using  @OneToMany(cascade = CascadeType.ALL)
    		transaction.commit();
    	}
    }
}
