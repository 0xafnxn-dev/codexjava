package com.kodewala.constructor;
	/*
	 * Imagine you are developing a student registration system for an online
	 * learning platform called KodeWala Academy.
	 * 
	 * The platform allows three types of registration:
	 * 
	 * Guest Student — Student registers without providing any details.
	 * 
	 * Basic Student — Student provides only their name.
	 * 
	 * Premium Student — Student provides their name, account type, and country.
	 * 
	 * Your task is to implement this system using constructor overloading,
	 * constructor chaining, this, this(), super(), and object creation.
	 */	
public class Driver {
	
	public static void main(String[] args) 
	{
		Registration registration = new Registration();
		 
		System.out.println("Welcome to Institute!");
		
		registration.studentRegistration();

	}

}
