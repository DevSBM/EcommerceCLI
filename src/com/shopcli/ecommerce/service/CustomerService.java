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


//	Handles customer-related operations
public class CustomerService {
	private CustomerRepository customerRepository = new CustomerRepository();
	
	
	// Registers a new customer.
	public void registerCustomer(Customer c) {
		customerRepository.addCustomer(c);
		System.out.println(c);
		System.out.println("Customer Registered");
	}
	
	// Displays the details of a customer using their ID.
	public void viewCustomerDetails(int customerId) {
		try {			
			System.out.println(customerRepository.getCustomerById(customerId).toString());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	
	// Displays details of all registered customers.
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
	
	
	// Searches for a customer by ID and returns the result.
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
	
	
	// Returns a customer without printing their details.
	public Customer getCustomerById(int customerId) {
		try {			
			Customer existingCustomer = customerRepository.getCustomerById(customerId);
			return existingCustomer;
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return null;
	}
	
	
	// Finds a customer using their email address.
	public Customer getCustomerByEmail(String email) {
		return customerRepository.getCustomerByEmail(email);
	}
	
	
	// Updates the address of an existing customer.
	public void updateCustomerAddress(int customerId,String newCustomerAddress) {
		
		try {			
			Customer c = customerRepository.getCustomerById(customerId);
			customerRepository.updateCusomerAddress(c, newCustomerAddress);
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
