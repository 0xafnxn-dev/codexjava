package com.amazon.user;

public class Driver 
{
	public static void main(String[] args) 
	{
		System.out.println("Driver.main() Start");
		
		//calling placeOrder() method of OrderMgmt class
		
		OrderMgmt obj = new OrderMgmt();
		OrderMgmt objmgmt = new OrderMgmt();
		
		obj.placeOrder("iphone 18");
		
		System.out.println("Driver.main() End");
		
		System.out.println(obj.order);
		System.out.println(objmgmt.order);
		
	}

}
