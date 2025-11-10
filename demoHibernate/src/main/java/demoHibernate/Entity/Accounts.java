package demoHibernate.Entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Accounts {
@Id
private int acid;
private String acname;
private int acbalance;
public int getAcid() {
	return acid;
}
public void setAcid(int acid) {
	this.acid = acid;
}
public String getAcname() {
	return acname;
}
public void setAcname(String acname) {
	this.acname = acname;
}
public int getAcbalance() {
	return acbalance;
}
public void setAcbalance(int acbalance) {
	this.acbalance = acbalance;
}

}
