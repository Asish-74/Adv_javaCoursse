package com.Entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Car1 {
	@Id
	private int cid;
	private String name;
	private long price;

	@OneToOne(mappedBy = "car1", cascade = CascadeType.ALL)
	private Engine1 engine1;

	public int getCid() {
		return cid;
	}

	public void setCid(int cid) {
		this.cid = cid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public long getPrice() {
		return price;
	}

	public void setPrice(long price) {
		this.price = price;
	}

	public Engine1 getEngine1() {
		return engine1;
	}

	public void setEngine1(Engine1 engine1) {
		this.engine1 = engine1;
	}

	
}
