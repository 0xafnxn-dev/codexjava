package com.kodewala.loop1;

import java.util.Scanner;

public class Driver {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in); 
		//between 0 to 100
		int luckyNumber = 13;
		int userEntered = 0;
		
		
		while(luckyNumber != userEntered)
		{
		System.out.println("Please enter the number.......");	
		 userEntered = sc.nextInt();
		 
		 
		 if(userEntered == luckyNumber)
		 {
			 System.out.println("you won!!!!!");
		 }
		 else {
			 System.err.println("Please try again");
		 }
		}
		


	}

}
