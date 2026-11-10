package com.amazon.user;

public class Driver {

	public static void main(String[] args) {
		OrderMgmt orderobj = new OrderMgmt();
		OrderMgmt orderobj2 = new OrderMgmt();
		orderobj2.customerName = "Rahul";

		System.out.println("Driver.main() " + orderobj.customerName);
		System.out.println("Driver.main() " + orderobj.orderId);
		System.out.println("Driver.main() " + orderobj.deliveryStatus);

		orderobj.placeOrder();
		orderobj2.placeOrder();

		orderobj.trackOrder();

		orderobj.showDeliveryStatus();

		
		
		
//		  System.out.println("Driver.main() " + orderobj.orderAmount);
//		  
//		  orderobj.cancelOrder();
		 
		 
		 

	}

}
