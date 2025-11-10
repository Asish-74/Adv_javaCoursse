package school_management_entity;

public class Parent {
private int id;
private String pname;
private String sname;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getPname() {
	return pname;
}
public void setPname(String pname) {
	this.pname = pname;
}
public String getSname() {
	return sname;
}
public void setSname(String sname) {
	this.sname = sname;
}
@Override
public String toString() {
	return "Parent [id=" + id + ", pname=" + pname + ", sname=" + sname + "]";
}
public Parent(int id, String pname, String sname) {
	this.id = id;
	this.pname = pname;
	this.sname = sname;
}
public Parent() {
}

}
