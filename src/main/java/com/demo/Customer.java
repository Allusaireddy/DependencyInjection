package com.demo;
//constructor injection
public class Customer {

	private int cusid;
	private String cusName;
	private String cusMobile;
	private String cusadd;
	public Customer(int cusid, String cusName, String cusMobile, String cusadd) {
		super();
		this.cusid = cusid;
		this.cusName = cusName;
		this.cusMobile = cusMobile;
		this.cusadd = cusadd;
	}
	
	public void displayCustomerDetails()
	{
		System.out.println("customer details");
		System.out.println("-----------------");
		System.out.println("customer Id :"+cusid);
		System.out.println("customer Name :"+cusName);
		System.out.println("customer Mobile :"+cusMobile);
		System.out.println("customer Address :"+cusadd);	
		
	}
	
	
}
