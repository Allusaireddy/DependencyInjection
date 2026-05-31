package com.demo;

public class Order {
	
	private int orderId;
	private String orderName;
	
	//dependent objects
	private Customer customer;
	private Item item;
	
	public Order(int orderId, String orderName, Customer customer, Item item) {
		super();
		this.orderId = orderId;
		this.orderName = orderName;
		this.customer = customer;
		this.item = item;
	}
	
	public void displayOrderDetails()
	{
		System.out.println("OrderDetails");
		System.out.println("--------------");
		System.out.println("Order Id :"+orderId);
		System.out.println("Order Name :"+orderName);
		System.out.println();
		customer.displayCustomerDetails();
		System.out.println();
		item.displayItems();
	}
	
	

}
