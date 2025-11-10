package com.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Engine1 {
	@Id
	private int eid ;
	private String fuel;
	private int cc;
	@OneToOne
	private Car1 car1;
	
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

	public Car1 getCar1() {
		return car1;
	}

	public void setCar1(Car1 car1) {
		this.car1 = car1;
	}

	
	
}
