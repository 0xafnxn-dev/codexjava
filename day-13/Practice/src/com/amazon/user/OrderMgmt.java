package com.amazon.user;

public class OrderMgmt {

	private int orderAmount = 15000;

	public String customerName = "Afnan";

	protected int orderId = 101;

	String deliveryStatus = "Processing";

	public void placeOrder() {
		System.out.println("OrderMgmt.placeOrder() Start");
		System.out.println("customer with Name : " + customerName + "    order ID : " + orderId + " is Order Placed");
		System.out.println("OrderMgmt.placeOrder() End");
	}

	private void cancelOrder() {
		System.out.println("OrderMgmt.cancelOrder() Start");
		System.err.println("customer with Name : " + customerName + "   order ID : " + orderId + " is Order Canceled");
		System.out.println("OrderMgmt.cancelOrder() End");
	}

	protected void trackOrder() {
		System.out.println("OrderMgmt.trackOrder() Start");
		System.out.println("Customer Name : " + customerName + "   your Order ID is :" + orderId);
		System.out.println("OrderMgmt.trackOrder() End");
	}

	void showDeliveryStatus() {
		System.out.println("OrderMgmt.showDeliveryStatus() start");
		System.out.println(" Your Delivery Status " + deliveryStatus);
		System.out.println("OrderMgmt.showDeliveryStatus() End");

	}

}
