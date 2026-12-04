package com.kodewala.control.flow5;

public class DeliveryCalculator 
{
	
	void orderProcess()
	{
		FoodOrder foodOrder = new FoodOrder(350, false);
		
		double fees = calculateFee(foodOrder);
		
		System.out.println("Processing the order........");
		System.out.println("your order amount is : "+ foodOrder.amount);
		
		double total = foodOrder.amount + fees;
		System.out.println("The amount to be paid : "+ total);
				
	}
	
	double calculateFee(FoodOrder foodOrder)
	{
		double fee = 0;
		//we are checking the whether the delivery will be free or charged based on the data we recived and we return back the data to claculateFee 
		
		//we check whether the customer is member or no first
		if(foodOrder.member == true)
		{
			fee = 0;
			System.out.println("free delivery as u are our member ");
		}
		else if(foodOrder.amount >= 500) {
			fee = 0;
			System.out.println("As your order above is 500 so free deliver, Congratulations!");
		}
		else {
			fee = 40;
			System.out.println("Additional delivery charges of '40' rupees ");
		
		}
		return  fee;
	}
	
}
