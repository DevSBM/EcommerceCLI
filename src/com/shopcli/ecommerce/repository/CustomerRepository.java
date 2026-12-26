package com.shopcli.ecommerce.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.shopcli.ecommerce.exception.CustomerNotFoundException;
import com.shopcli.ecommerce.model.Customer;


// Manages customer data
public class CustomerRepository {
	private static Map<Integer, Customer> customersMap = new HashMap<Integer, Customer>();
	private static int CUSTOMER_COUNT = 0;
	
	// Adds a new customer and assigns a unique ID.
	public void addCustomer(Customer newCustomer) {
		
		CUSTOMER_COUNT+=1;
		newCustomer.setCustomerId(CUSTOMER_COUNT);
		
		customersMap.put(newCustomer.getCustomerId(), newCustomer);
	}
	
	// Removes the customer from the memory.
	public void removeCustomer(Customer c) throws CustomerNotFoundException {
		Customer existingCustomer = customersMap.get(c.getCustomerId());
		
		if(existingCustomer!=null) {			
			customersMap.remove(c.getCustomerId());	
		}
		else {
			throw new CustomerNotFoundException();
		}
	}
	
	
	// Returns a list of all registered customers.
	public List<Customer> getAllCustomers() {
		return new ArrayList<Customer>(customersMap.values());
	}
	
	
	// Finds a customer using their ID.
	public Customer getCustomerById(int id) throws CustomerNotFoundException {
		Customer existingCustomer = customersMap.get(id);
		if(existingCustomer==null) {
			throw new CustomerNotFoundException();
		}
		return existingCustomer;
	}
	
	// Finds a customer using their email address.
	public Customer getCustomerByEmail(String email) {
		for(Customer c: customersMap.values()) {
			if(c.getEmail().trim().equals(email.trim())) {
				return c;
			}
		}
		
		return null;
	}
	
	// Updates the address of an existing customer.
	public void updateCusomerAddress(Customer c, String newAddress) throws CustomerNotFoundException {
		Customer existingCustomer = customersMap.get(c.getCustomerId());
		
		if(existingCustomer!=null) {			
			customersMap.put(c.getCustomerId(), existingCustomer);
		}
		else {
			throw new CustomerNotFoundException();
		}
	}
}
