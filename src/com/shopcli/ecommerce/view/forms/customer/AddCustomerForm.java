package com.shopcli.ecommerce.view.forms.customer;

import com.shopcli.ecommerce.model.Customer;
import com.shopcli.ecommerce.view.forms.Form;
import static com.shopcli.ecommerce.validation.CustomerValidation.*;

public class AddCustomerForm implements Form<Customer> {
	@Override
	public Customer collectDetails() {
		String customerName = input.readString("Enter your name: ",
		        VALID_CUSTOMER_NAME,
		        "Name must contain between 1 and 100 characters.");
		
		String customerEmail = input.readString("Enter your email: ",VALID_EMAIL,
		        "");
		
		String customerMobileNo = input.readString("Enter your mobile no: ",
		        VALID_MOBILE_NUMBER,
		        "Please enter a valid 10-digit mobile number.");
		
		
		
		String customerAddress = input.readString("Enter your address: ",
		        VALID_ADDRESS,
		        "Address must contain between 5 and 250 characters.");
		
		Customer customer = new Customer(0, customerName, customerEmail, customerMobileNo, customerAddress);
		
		return customer;
	}
	
}
