package com.kodewala.switch1;

import java.util.Scanner;

public class Driver {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number you want to choose");
		int number = sc.nextInt();
		identifyDay(number);

	}
	public static void identifyDay(int number)
	{
		switch (number) {
		case 1:
			System.out.println("MON");
			break;
		case 2:
			System.out.println("Tue");
			break;
		case 3:
			System.out.println("Wed");
			break;
		case 4:
			System.out.println("Thur");
			break;
		case 5:
			System.out.println("Fri");
			break;
		case 6:
			System.out.println("Sat");
			break;
		case 7:
			System.out.println("Sun");
			break;
		default:
			System.out.println("Enter the correct number");
		}
	}

}
