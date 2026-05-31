package com.demo;

public class Item {
	
	private int itemId;
	private String itemName;
	private int itemPrice;
	
	public Item(int itemId, String itemName, int itemPrice) {
		super();
		this.itemId = itemId;
		this.itemName = itemName;
		this.itemPrice = itemPrice;
	}

	public void displayItems()
	{
		System.out.println("Item details");
		System.out.println("--------------");
		System.out.println("Item Id :"+itemId);
		System.out.println("Item Name :"+itemName);
		System.out.println("Item Price :"+itemPrice);
		 
		
	}

}
