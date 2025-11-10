package demoServlets.entity;

public class Students {
private int id;
private String name;
private int age;
private String password;
private String confrimpassword;

@Override
public String toString() {
	return "Students [id=" + id + ", name=" + name + ", age=" + age + "]";
}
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
public int getAge() {
	return age;
}
public void setAge(int age) {
	this.age = age;
}


public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public String getConfrimpassword() {
	return confrimpassword;
}
public void setConfrimpassword(String confrimpassword) {
	this.confrimpassword = confrimpassword;
}
public Students(int id, String name, int age ,String password, String confrimpassword) {
	super();
	this.id = id;
	this.name = name;
	this.age = age;
	this.password=password;
	this.confrimpassword=confrimpassword;
}
public Students(int id, String name, int age ) {
	super();
	this.id = id;
	this.name = name;
	this.age = age;
}
public Students() {
}

}
