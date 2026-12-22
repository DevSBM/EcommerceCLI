package com.shopcli.ecommerce.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.shopcli.ecommerce.exception.CustomerNotFoundException;
import com.shopcli.ecommerce.model.Customer;

public class CustomerRepository {
	private static Map<Integer, Customer> customersMap = new HashMap<Integer, Customer>();
	private static int CUSTOMER_COUNT = 0;
	
	public void addCustomer(Customer newCustomer) {
		
		CUSTOMER_COUNT+=1;
		newCustomer.setCustomerId(CUSTOMER_COUNT);
		
		customersMap.put(newCustomer.getCustomerId(), newCustomer);
	}
	
	public void removeCustomer(Customer c) throws CustomerNotFoundException {
		Customer existingCustomer = customersMap.get(c.getCustomerId());
		
		if(existingCustomer!=null) {			
			customersMap.remove(c.getCustomerId());	
		}
		else {
			throw new CustomerNotFoundException();
		}
	}
	
	public List<Customer> getAllCustomers() {
		return new ArrayList<Customer>(customersMap.values());
	}
	
	public Customer getCustomerById(int id) throws CustomerNotFoundException {
		Customer existingCustomer = customersMap.get(id);
		if(existingCustomer==null) {
			throw new CustomerNotFoundException();
		}
		return existingCustomer;
	}
	
	public Customer getCustomerByEmail(String email) {
		for(Customer c: customersMap.values()) {
			if(c.getEmail().trim().equals(email.trim())) {
				return c;
			}
		}
		
		return null;
	}
	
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
