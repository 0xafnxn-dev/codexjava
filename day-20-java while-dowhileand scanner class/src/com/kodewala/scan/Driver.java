/**
 * 
 */
package com.kodewala.scan;

import java.util.Scanner;

/**
 * 
 */
public class Driver {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		
		Scanner	sc = new Scanner(System.in);
		
		System.out.println("Please enter the name : ");
		String name = sc.nextLine();
		
		
		System.out.println("Please enter Product Price......");
		int price = sc.nextInt(); //reading int -> thie will leave new line char \n
		
		sc.nextLine();   //consume the extra char
		System.out.println("Please enter delivrey address...");
		String address = sc.nextLine();
		
		System.out.println("Name is : "+ name);
		System.out.println("Price is : "+ price);
		System.out.println("Address	 is : "+ address);
		
		sc.close();
		
		
		

	}

}
