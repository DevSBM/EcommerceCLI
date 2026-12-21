package com.shopcli.ecommerce.view.forms.customer;

import com.shopcli.ecommerce.model.Customer;
import com.shopcli.ecommerce.view.forms.Form;

public class AddCustomerForm implements Form<Customer> {
	@Override
	public Customer collectDetails() {
		String customerName = input.readString("Enter your name: ");
		String customerMobileNo = input.readString("Enter your mobile no: ");
		String customerEmail = input.readString("Enter your email: ");
		String customerAddress = input.readString("Enter your address: ");
		Customer customer = new Customer(0, customerName, customerEmail, customerMobileNo, customerAddress);
		return customer;
	}
	
}
