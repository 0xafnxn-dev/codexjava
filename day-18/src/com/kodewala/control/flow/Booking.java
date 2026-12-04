package com.kodewala.control.flow;

// This class is responsible for accepting booking from user

public class Booking 
{
	public String doBOoking(String from, String to, int noOfpax)
	{
		String pnr = null;
		if(noOfpax > 6)// if this true then only below condition will get executed...
		{
			System.err.println("As per IRCTC policy,only 6 pax are allowd per PNR");
			
	}
	else	{
		pnr = "444548748766";
		System.out.println("comfirming the booking : "+ pnr);
		System.out.println("Status : CONFIRMED");
		System.out.println("SEAT : 23 A1");
	}
	//.....
	//.........
	
		return pnr;
	}
}
