package com.kodewala.constructor;

/*
 *  This class represent the  Netflix user
*/


public class User 
{
	String name;
	String type;
	String country;
	/**
	 * @param name
	 * @param type
	 * @param country
	 */
	User(String name, String type, String country) {
		super();
		this.name = name;
		this.type = type;
		this.country = country;
	}
	
	User() 
	{
		//system is setting / init default values
		this("User123xstr", "guest_user", "IN");
	}

}
