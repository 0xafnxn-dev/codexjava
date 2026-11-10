 package com.amazon.user;

public class OrderMgmt 
{
	int order = 12000;
	
	public void placeOrder(String itemName)
	{
		System.out.println("OrderMgmt.placeOrder() Start");
		
		OrderMgmt objmgmt = new OrderMgmt();
		//using private variable with in the same class
		
		System.out.println("Order value is : "+ objmgmt.order +" "+ itemName);
		
		System.out.println("OrderMgmt.placeOrder() End");

		
	}

}
