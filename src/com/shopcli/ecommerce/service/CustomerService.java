package com.shopcli.ecommerce.service;

import java.util.List;

import com.shopcli.ecommerce.model.Customer;
import com.shopcli.ecommerce.repository.CustomerRepository;

//Requirements:
//9. Register a customer.
//10. View customer details.
//11. Search customer by ID.
//12. Update customer address.
//13. View all customers.

public class CustomerService {
	private CustomerRepository customerRepository = new CustomerRepository();
	
	public void registerCustomer(Customer c) {
		customerRepository.addCustomer(c);
		System.out.println(c);
		System.out.println("Customer Registered");
	}
	public void viewCustomerDetails(int customerId) {
		try {			
			System.out.println(customerRepository.getCustomerById(customerId).toString());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public void viewAllCustomers() {
		System.out.println("------------- ALL CUSTOMERS -------------");
		try {			
			List<Customer> allCustomers = customerRepository.getAllCustomers();
			for(Customer c: allCustomers) {
				System.out.println(c);
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public Customer searchCustomerById(int customerId) {
		try {			
			Customer existingCustomer = customerRepository.getCustomerById(customerId);
			System.out.println(existingCustomer.toString());
			return existingCustomer;
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return null;
	}
	
	public Customer getCustomerById(int customerId) {
		try {			
			Customer existingCustomer = customerRepository.getCustomerById(customerId);
			return existingCustomer;
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return null;
	}
	
	public Customer getCustomerByEmail(String email) {
		return customerRepository.getCustomerByEmail(email);
	}
	
	public void updateCustomerAddress(int customerId,String newCustomerAddress) {
		
		try {			
			Customer c = customerRepository.getCustomerById(customerId);
			customerRepository.updateCusomerAddress(c, newCustomerAddress);
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
