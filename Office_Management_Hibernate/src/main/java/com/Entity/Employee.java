package com.Entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Employee {
@Id
private int eid;
private String ename;
private String role ;

@OneToMany
List<Task> task;

public int getEid() {
	return eid;
}

public void setEid(int eid) {
	this.eid = eid;
}

public String getEname() {
	return ename;
}

public void setEname(String ename) {
	this.ename = ename;
}

public String getRole() {
	return role;
}

public void setRole(String role) {
	this.role = role;
}

public List<Task> getTask() {
	return task;
}

public void setTask(List<Task> task) {
	this.task = task;
}

}
