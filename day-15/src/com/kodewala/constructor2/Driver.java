package com.kodewala.constructor2;

public class Driver {

	public static void main(String[] args) 
	{
		NotificationService notificationservice = new NotificationService();
				
		notificationservice.sendNotification("sms");
		notificationservice.sendNotification("email");
		notificationservice.sendNotification("other");
		

	}

}
