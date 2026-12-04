package com.kodewala.control.flow4;

public class DiscountPrice 
{
	double calculateDiscount( double total,double ticketCount)
	{
	
	
	double getdiscount = 0;
	if(ticketCount > 0 && ticketCount <= 2)
	{
		System.out.println("No Discont! Buy more to get Discount ");
	}
	else if(ticketCount > 2 && ticketCount <= 5)
	{
		getdiscount = (total * 10) / 100;
		System.out.println("yepppp you get 10% of discount : "+ getdiscount);
	}	
	else if(ticketCount >= 6 )
		{
		/**
		 * we have set the cap to 300 (ps - the maximun discount will be 300) 
		 */
			getdiscount = (total * 15) / 100;
			System.out.println("yepppp you get 15% of discount : "+ getdiscount);
		if(getdiscount > 300)
		{
			return 300;
		}
		else 
		{
			return getdiscount;
		}
		
		}
		return getdiscount;
	}
}
