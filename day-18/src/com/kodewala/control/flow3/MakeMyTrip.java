package com.kodewala.control.flow3;

public class MakeMyTrip 

{
	double discount = 0;
	public double getDiscountForTrip(double budget)
	{
		System.out.println("your budget for trip is : "+budget);
		if(budget <= 5000)
		{
			System.out.println("No discount");
		}
		else if (budget > 5000 && budget < 10000)
		{
			discount = (budget *10)/100;
			System.out.println("you will get 10% discount of amount "+ discount);
		}
		else if (budget >  10000)
		{
			discount = (budget * 15) / 100;
			System.out.println("you will get 15% discount of amount "+ discount);
		}
		// Each customer can receive up to ₹1,250 off.
		if(discount > 1250)
		{
			return 1250;
		}
		else
		{
			return discount;
		}
		
	}

}
