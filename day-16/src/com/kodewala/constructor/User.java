package com.kodewala.constructor;

public class User 
{
	String userName;
	String userId;
	String mobile;
	
	 User(String _userName, String _userId, String _mobile) 
	 {
		 this();
		 System.out.println("User.User() START");
		this.userName = _userName;
		this.userId = _userId;
		this.mobile = _mobile;
		System.out.println("User.User()  END"+this.userName);
	 }
	 User()
	 {
		 this("Rohan");
		 System.out.println("User.....no args");
	 }
	 User(String _userName1)
	 {
		 System.out.println("User.User() Start");
		 this.userName = _userName1;
		 System.out.println("User.end"+ this.userName);
	 }
}