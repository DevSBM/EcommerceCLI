package com.shopcli.ecommerce.validation;

import java.util.function.Predicate;

import com.shopcli.ecommerce.model.Customer;
import com.shopcli.ecommerce.service.CustomerService;

public final class CustomerValidation {

    private CustomerValidation() {}

    public static final Predicate<String> VALID_CUSTOMER_NAME =
            name -> name != null
                    && name.trim().length() >= 2
                    && name.trim().length() <= 100;

    private static CustomerService customerService = new CustomerService();
                    

//  public static final Predicate<String> VALID_MOBILE_NUMBER = mobile -> mobile != null && mobile.matches("[6-9]\\d{9}");

    public static final Predicate<String> VALID_MOBILE_NUMBER = mobile -> mobile != null && mobile.matches("\\d{10}");

    public static final Predicate<String> VALID_EMAIL =
            email -> {
            	
            	Customer existingCustomer = customerService.getCustomerByEmail(email);
            	if(existingCustomer!=null) {
            		System.err.println("Email already exists!!");
            		return false;
            	}
            	boolean result = (email != null && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"));
            	if(result==false) {
            		System.err.println("Enter a valid email.");
            	}
            	return result;
            };

    public static final Predicate<String> VALID_ADDRESS =
            address -> address != null
                    && address.trim().length() >= 5
                    && address.trim().length() <= 250;
}