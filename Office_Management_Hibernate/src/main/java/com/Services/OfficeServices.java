package com.Services;



import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.Entity.Employee;
import com.Entity.Manager;
import com.Entity.Task;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class OfficeServices {
	private static EntityManagerFactory factory;
	private static EntityManager manager;
	private static EntityTransaction transaction;
	static {
		factory = Persistence.createEntityManagerFactory("asish");
		manager = factory.createEntityManager();
	    transaction = manager.getTransaction();
	}
	
	public void mgrSave(Manager mgr) {
		transaction.begin();
		manager.persist(mgr);
		transaction.commit();
	}
	
	public void empSave(Employee emp) {
		transaction.begin();
		manager.persist(emp);
		transaction.commit();
	}
	
	public void taskSave(Task task) {
		transaction.begin();
		manager.persist(task);
		transaction.commit();
	}
	
	public void viewTaskbyMgr(int mid) {
		transaction.begin();
		Manager mgr=manager.find(Manager.class,  mid);
		if(mgr!=null) {
			Query query=manager.createQuery("select t from Task t");
			List<Task> resultList=query.getResultList();
			for(Task task: resultList) {
				System.out.println("Task id: "+task.getTid()+ " Task Name: " + task.getTname()+" Task Status: "+ task.getStatus());
			}
		}
		else {
			System.out.println("The id is invalid ");
		}
		transaction.commit();
		
	}
	public void viewTaskbyEmp(int eid) {
		transaction.begin();
		Employee emp=manager.find(Employee.class,  eid);
		if(emp!=null) {
			System.out.println(emp.getEid()+" "+ emp.getEname());
			System.out.println("=====================");
			List<Task> tasks=emp.getTask();
			if(tasks!=null) {
				for(Task task2:tasks) {
					System.out.println(""+task2.getTname());
				}
			}
		}
		else {
			System.out.println("The id is invalid ");
		}
		transaction.commit();	
	}
	
	public void taskUpdate(int mid, int eid) {
		transaction.begin();
		Manager mgr = manager.find(Manager.class, mid);
		if(mgr!=null) {
			Employee emp =manager.find(Employee.class, eid);
			if(emp!=null) {
				List<Task> task = emp.getTask();
				if(task!=null) {
					List<Task> todelete= new ArrayList<Task>(); // to store the tasks which you want to delte and avoid the concurent exception
					for(Task t:task) {
						String statusList=t.getStatus();
						statusList=statusList.toLowerCase();
						if(statusList!=null && statusList.equals("success")) {
//							System.out.println(statusList);
//							task.remove(t);
							todelete.add(t);
						}else {
							System.out.println(" Task is "+statusList+" where task id is: "+t.getTid());
						}
					}
					for(Task t1:todelete) {
						task.remove(t1); // it remove form the list 
						manager.remove(t1); // it remove from the database
					}
				}
				manager.merge(emp);
			}
			manager.merge(mgr);
			transaction.commit();
		}
	}
//	
//	public void viewTaskbyEmp(int eid) {
//		transaction.begin();
//		Employee emp=manager.find(Employee.class,  eid);
//		if(emp!=null) {
//			Query query=manager.createQuery("select t.tname from Task t where t.employee.eid=:eid");
//			query.setParameter("eid", eid);
//			List<String> taskName=query.getResultList();
//			if(!taskName.isEmpty()) {
//				for(String name:taskName) {
//					System.out.println( " Task Name: " + name);
//				}
//			}else System.out.println("There is no Task");
//			
//			
//		}
//		else {
//			System.out.println("The id is invalid ");
//		}
//		transaction.commit();	
//	}
	
//	public void giveTask(int mid,int eid) {	
//		Manager mgr=manager.find(Manager.class, mid);
//		if(mgr!=null) {
//			List<Employee> list=new ArrayList<Employee>();
//			for(Employee e:list) {
////				e.setTask(null);
//				Employee emp=manager.find(Employee.class, eid);
//				if(emp!=null) {
//					List<Task> tasks= new ArrayList<Task>();
//					Task t=new Task();
//					int tid =t.getTid();
//					String tname=t.getTname();
//					String status=t.getStatus();
////					tasks.add(t.setTid(tid));
////					tasks.addAll(t.setTname("create form"));
//				}
//			}
//			if(list!=null) {
//				Employee emp=manager.find(Employee.class, eid);
//				List<Task> tasks= new ArrayList<Task>();
//				
//				emp.setTask(tasks);
//			}
//		}
//	}
	
}
