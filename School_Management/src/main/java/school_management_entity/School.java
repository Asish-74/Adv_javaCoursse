package school_management_entity;

public class School {
	private int id;
	private String name ;
	private String Address;
	public School() {
		super();
	}
	@Override
	public String toString() {
		return "School [id=" + id + ", name=" + name + ", Address=" + Address + "]\n";
	}
	public School(int id, String name, String address) {
		super();
		this.id = id;
		this.name = name;
		Address = address;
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
	public String getAddress() {
		return Address;
	}
	public void setAddress(String address) {
		Address = address;
	}
	
	
}
