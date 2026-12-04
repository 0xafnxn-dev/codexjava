package com.kodewala.constructor;

public class Driver {

	public static void main(String[] args) {
		Account acc1 = new Account(25, "Afnan");
		Account acc3 = new Account(445, "afnan", "gokak", 7786);
		Account acc2 = new Account();
		Account acc4 = new Account();

		
		  System.out.println("Driver.main()");  
		  System.out.println("name : "+ acc1.name +"\namount : "+ acc1.amount); 
		  System.out.println("name : "+acc2.name +"\namount : "+ acc2.amount);
		 
	}

}
