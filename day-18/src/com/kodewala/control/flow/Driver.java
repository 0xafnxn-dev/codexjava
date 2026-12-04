package com.kodewala.control.flow;

public class Driver {

	public static void main(String[] args) {
		
		Booking booking = new Booking();
		
		String pnr = booking.doBOoking(null	, "DELHI", 5);
		
		System.out.println("PNR is "+ pnr);

	}

}
