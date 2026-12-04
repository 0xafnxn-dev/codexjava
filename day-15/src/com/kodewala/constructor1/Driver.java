package com.kodewala.constructor1;

class Invoice extends Object
{
	static int gst = 18;
	int amount;
	String itemName;
	String billingAddress;
	String customerId;
	String customerName;
	
	
	/**
	 * @param _amount
	 * @param _itemName
	 * @param _billingAddress
	 * @param _customerId
	 * @param _customerName
	 */
	
	
	 Invoice(int _amount,String _itemName,String _billingAddress,String _customerId,String _customerName)
	{
		this.amount = _amount;
		this.itemName = _itemName;
		this.billingAddress = _billingAddress;
		this.customerId = _customerId;
		this.customerName = _customerName;
		
		/*
		 * System.out.println("Invoice.Invoice()");
		 * System.out.println("Invoice.Invoice()");
		 */
	
	}
}



public class Driver {

	public static void main(String[] args) 
	{
		Invoice.gst = 23;
 		Invoice inv = new Invoice(180000, "IPhone", "BTM Layout,Banglore", "c4343", "Jhon");
 		Invoice inv1 = new Invoice(14545, "Samsung", "hubli", "d3423", "chris");
		
		System.out.println("first invoice: "+inv.amount+","+inv.customerId+","+inv.gst);
		System.out.println("second invoice: "+inv1.amount+","+inv1.customerId+","+inv1.gst);

	}

}
