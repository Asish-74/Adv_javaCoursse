package demoHibernate.Entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Engine {
@Id
private int eid;
private String fuel;
private int cc;
public int getEid() {
	return eid;
}
public void setEid(int eid) {
	this.eid = eid;
}
public String getFuel() {
	return fuel;
}
public void setFuel(String fuel) {
	this.fuel = fuel;
}
public int getCc() {
	return cc;
}
public void setCc(int cc) {
	this.cc = cc;
}

}
