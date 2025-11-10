package com.Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Owner {
@Id
private int id;
private String name ;

@OneToMany(mappedBy = "owner", cascade = CascadeType.ALL)
private List< Pets> pet;

public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public List<Pets> getPet() {
	return pet;
}

public void setPet(List<Pets> pet) {
	this.pet = pet;
}



}
