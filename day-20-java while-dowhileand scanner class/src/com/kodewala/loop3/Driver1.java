package com.kodewala.loop3;

public class Driver1 {

	public static void main(String[] args) {
		int[] numbers = { 10, -25, 35, -40, 50, -15, 75, -60, 85, -90, 12, -32, 45, -55, 65, -78, 95, -100, 22, -48 };

		
		
		//multiply +ve number by 10
		
		for(int index = 0; index < numbers.length; index++)
		{
			int currentNumber = numbers[index];
			
			if(currentNumber < 0 )
			{
				continue; //skip the current iteration
			}
			System.out.println(currentNumber*10);
		}
	}

}
