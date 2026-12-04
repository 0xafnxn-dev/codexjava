package com.kodewala.constructor1;

public class Driver {

	public static void main(String[] args) {
		ElectronicsProduct electronicsProduct = new ElectronicsProduct("Iphone", 45000, "cx23311", 2);
		
		 System.out.println(electronicsProduct.name);
		 System.out.println(electronicsProduct.price);
		 System.out.println(electronicsProduct.productId);
		 System.out.println(electronicsProduct.warranty);
	}

}
