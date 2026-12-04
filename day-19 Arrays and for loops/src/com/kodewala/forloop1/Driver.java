package com.kodewala.forloop1;

public class Driver {

	public static void main(String[] args) 
	{
		SbiBalance balance1 = new SbiBalance("farooq", 1450, "125484516");
		SbiBalance balance2 = new SbiBalance("Nazeer", 1200, "8464534451");
		SbiBalance balance3 = new SbiBalance("Masoom", 2504	, "54884949");
		
		
		SbiBalance user[] = new SbiBalance[3];
		
		
		user[0] = balance1;
		user[1] = balance2;
		user[2] = balance3;
		
		
		for(int i = 0; i< user.length; i++)
		{
			if(user[i].balance < 2000)
			{
				System.out.println(user[i].name + " : "+user[i].balance);
			}
		}
	}
}
