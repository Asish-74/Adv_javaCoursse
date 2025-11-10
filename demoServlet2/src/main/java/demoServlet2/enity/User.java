package demoServlet2.enity;

public class User {
private int account_number;
private String name;
private int age;
private String gender;
private long mobile;
private String email;
private String password;
private String brnach_name;
private double balance;


public int getAccount_number() {
	return account_number;
}
public void setAccount_number(int account_number) {
	this.account_number = account_number;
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
public String getGender() {
	return gender;
}
public void setGender(String gender) {
	this.gender = gender;
}
public long getMobile() {
	return mobile;
}
public void setMobile(long mobile) {
	this.mobile = mobile;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public String getBrnach_name() {
	return brnach_name;
}
public void setBrnach_name(String brnach_name) {
	this.brnach_name = brnach_name;
}
public double getBalance() {
	return balance;
}
public void setBalance(double balance) {
	this.balance = balance;
}
public User(int account_number, String name, int age, String gender, long mobile, String email, String password,
		String brnach_name, double balance) {
	this.account_number = account_number;
	this.name = name;
	this.age = age;
	this.gender = gender;
	this.mobile = mobile;
	this.email = email;
	this.password = password;
	this.brnach_name = brnach_name;
	this.balance = balance;
}
//public User() {
//	
//}




}
