package com.kodewala.control.flow1;

public class TripPlanner
{
	public void suggestPlan(String src, String dest, int budget)
	{
		if(budget <= 1000)
		{
			System.out.println("you can be in home only!!!");
		}
		else if (budget > 1000 && budget < 3000)
		{
		 System.out.println("you can visit within the city like lal bagh etc.... or you can watch movie near by");	
		}
		else if( budget > 3000 && budget <= 5000)
		{
			System.out.println("youc can hire a taxi and visit near by places like mysore etc....");
		}
		else
		{
			System.out.println("you can visit goa!");
		}
		
	}

}
