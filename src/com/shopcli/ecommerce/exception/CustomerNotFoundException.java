package com.shopcli.ecommerce.exception;

public class CustomerNotFoundException extends Exception {
	
	private static final long serialVersionUID = 1L;

	public CustomerNotFoundException() {
		super("Customer you are searching for does not exist.");
	}
	
}
