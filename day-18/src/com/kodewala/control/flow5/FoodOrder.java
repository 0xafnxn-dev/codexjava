package com.kodewala.control.flow5;

public class FoodOrder 
{
	double amount;
	boolean member;
	/**
	 * @param amount
	 * @param member
	 */
	FoodOrder(double amount, boolean member) {
		super();
		this.amount = amount;
		this.member = member;
		
		System.out.println("Amount :" + this.amount +"\nmember :"+ this.member);
	}
	
	
	

}
