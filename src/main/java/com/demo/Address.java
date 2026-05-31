package com.demo;
// setter injection
public class Address {
	
	private int hnum;
	private String street;
	private String state;
	private String pincode;
	
	public int getHnum() {
		return hnum;
	}
	public void setHnum(int hnum) {
		this.hnum = hnum;
	}
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getPincode() {
		return pincode;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	@Override
	public String toString() {
		return "Address [hnum=" + hnum + ", street=" + street + ", state=" + state + ", pincode=" + pincode + "]";
	}
	
	

}

