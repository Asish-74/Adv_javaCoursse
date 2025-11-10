package demoServlet3.entity;

public class User {
	private int userid;
	private String username;
	private int age;
	private String emailid;
	private String password;
	private String address;
	public int getId() {
		return userid;
	}
	public void setId(int id) {
		this.userid = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getEmailid() {
		return emailid;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public User(int id, String username, int age, String emailid, String password, String address) {
		this.userid = id;
		this.username = username;
		this.age = age;
		this.emailid = emailid;
		this.password = password;
		this.address = address;
	}
	public User() {

	}
	

}
