package com.kodewala.constructor;

public class Student 
{
	String name;
	String accountType;
	String country;
	
	
	Student ()
	{
		this("guest_user101");
	}
	
	Student(String _name)
	{
		this(_name,"Free_user","IN");
		
	}
	
	 Student(String _name, String _accountType, String _country)
	{
		 super();
		 this.name = _name;
		 this.accountType = _accountType;
		 this.country = _country;
		
	}

}
