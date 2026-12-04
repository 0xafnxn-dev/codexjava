package com.kodewala.arrays1;

public class Driver2 {

	public static void main(String[] args) {

		User user1 = new User("afnan", "948784489");
		User user2 = new User("sohel", "984794454");
		User user3 = new User("zuheb", "894498449");
		User user4 = new User("mehrban", "978441845");
		User user5 = new User("farooq", "748488479");
		
		
		
		User user[] = new User[5];
		
		
		user[0] = user1;
		user[1] = user2;
		user[2] = user3;
		user[3] = user4;
		user[4] = user5;

		System.out.println(user);
	}

}
