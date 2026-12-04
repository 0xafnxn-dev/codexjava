package com.kodewala.control.flow3;

import java.util.Scanner;

public class Driver {

	public static void main(String[] args) 
	{
		MakeMyTrip makeMyTrip = new MakeMyTrip();
		
		System.out.println("welcome to MakeMyTRIP ");
		
		/*
		 * Scanner sc = new Scanner(System.in); double budget = sc.nextDouble();
		 */
		
		double budget = Double.parseDouble(args[0]);
		
	double togetDiscount = makeMyTrip.getDiscountForTrip(budget);
		
		System.out.println("Total amount to be paid : "+( budget - togetDiscount));

	}

}
