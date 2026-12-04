package com.kodewala.constructor1;

public class ElectronicsProduct extends Product

{
	int warranty;

	public ElectronicsProduct(String _name, int _price, String _productId,int _warranty) {
		super(_name, _price, _productId);
		 this.warranty = _warranty;

	}
}
