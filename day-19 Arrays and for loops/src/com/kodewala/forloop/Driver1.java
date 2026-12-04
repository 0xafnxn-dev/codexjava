package com.kodewala.forloop;

public class Driver1 {

	public static void main(String[] args) 
	{
	
			String cities[] = new String[7];
			
			cities[0] =  "Bangalore";
			cities[1] =  "Chennai";
			cities[2] =  "Sirinagar";
			cities[3] =  "Mumbai";
			cities[4] =  "Delhi";
			cities[5] =  "Surat";
			cities[6] =  "Simla";
			
			for(int index = 0; index <cities.length;index++)
			{
				if(cities[index].startsWith("S"))
				{
					System.out.println("cities starting with 'S' : "+cities[index]);
				}
			}
		

	}

}
