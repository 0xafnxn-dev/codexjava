package com.kodewala.control.flow4;

public class MovieTicketDiscount 
{
	public double ticketPrice = 700;
	
	
	public void getDiscount()
	{
		TicketsCount count = new TicketsCount(5);
		var totalTicketsPrice = calculateTotal(count.ticketCount);
		DiscountPrice discountPrice = new DiscountPrice();
		var discount = discountPrice.calculateDiscount(totalTicketsPrice , count.ticketCount);
		System.out.println("processing...............");
		var finalAmountOfTicket = calculateFinalAmount(totalTicketsPrice, discount);
		System.out.println("The final Amount to be Paid :"+ finalAmountOfTicket);
		System.out.println("Thank you");
	}
	


	double calculateTotal( double ticketCount )
	{
		
		System.out.println("Price of the Ticket is : 700");
		double total =   ticketCount * ticketPrice;
		System.out.println(total);
		return total;
		
	}
	
	 double calculateFinalAmount(double totalTickeksPrice, double discount)
	 {
		 double finalAmount = totalTickeksPrice - discount;
		 System.out.println(totalTickeksPrice+ "-"+ discount);
		 return finalAmount;
		 
	 }

}
