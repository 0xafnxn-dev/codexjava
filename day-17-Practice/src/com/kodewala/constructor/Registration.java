package com.kodewala.constructor;

public class Registration 
{
   void studentRegistration()
   {
	   Student student1 = new Student();
       Student student2 = new Student("Afnan");
       Student student3 = new Student("Rahul", "Premium", "US");
	   
	   
	   System.out.println("hello");
	   System.out.println("student 1 free plan : " +" "+student1.name+","+student1.accountType+", "+student1.country );
	   System.out.println("--------------------------------------------------------------------------------------");
	   System.out.println("student 2 basic plan : " +" "+student2.name+", "+student2.accountType+", "+student2.country);
	   System.out.println("--------------------------------------------------------------------------------------");
	   System.out.println("student 3 premium plan : " +" "+student3.name+","+student3.accountType+", "+student3.country);
   }
}
