package com.kodewala.constructor;

public class Account {
	int amount; // person 1 -->200, person 2 --> 10000;
	String name;

	Account(int _amount, String _name) {
		this.amount = _amount;
		this.name = _name;
	}

	Account()
	{
		System.out.println("Account.Account()");
	}
	
	Account(int _amount,String _name,String _name1,int _amount1)
	{
		this.amount = _amount; // this --> represnt the current object
		this.name = _name;
	
		System.out.println(this.amount+" "+this.name);
	}
	
	
}

