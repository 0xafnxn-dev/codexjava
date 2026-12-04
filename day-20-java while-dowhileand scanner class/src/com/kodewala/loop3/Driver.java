package com.kodewala.loop3;


public class Driver {

	public static void main(String[] args) 
	{

		String[] cities = { "Lucknow", "Bangalore", "Mumbai", "Delhi", "Chennai", "Hyderabad", "Kolkata", "Pune",
				"Ahmedabad", "Jaipur", "Surat", "Bangalore", "Belagavi", "Bangalore", "Mysore", "Mangalore", "Patna",
				"Bangalore", "Indore", "Chandigarh" };
		
		for(int index = 0; index< cities.length; index++)
		{
			String curentCity = cities[index];
			if(curentCity.equals("Bangalore"))
			{
				System.out.println("Bangalore is the part of the city list");
				break;
			}
		}

	}

}
