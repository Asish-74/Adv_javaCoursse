package com.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Doctor {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
private String dname ;
@Column(unique = true, nullable = false)
private String demail;
@Column(nullable = false)
private String dpassword;
private String specialist;
@ManyToOne
private Admin admin;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getDname() {
	return dname;
}
public void setDname(String dname) {
	this.dname = dname;
}
public String getDemail() {
	return demail;
}
public void setDemail(String demail) {
	this.demail = demail;
}
public String getDpassword() {
	return dpassword;
}
public void setDpassword(String dpassword) {
	this.dpassword = dpassword;
}
public String getSpecialist() {
	return specialist;
}
public void setSpecialist(String specialist) {
	this.specialist = specialist;
}
public Admin getAdmin() {
	return admin;
}
public void setAdmin(Admin admin) {
	this.admin = admin;
}

}
