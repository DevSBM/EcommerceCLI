package com.shopcli.ecommerce.main;

import com.shopcli.ecommerce.model.Customer;
import com.shopcli.ecommerce.model.Product;
import com.shopcli.ecommerce.service.CustomerService;
import com.shopcli.ecommerce.service.ProductService;

public class DataSeeder {
	public static void seed() {
		ProductService productService = new ProductService();
        CustomerService customerService = new CustomerService();

        // Seed Products
        Product[] products = {
            new Product(1, "iPhone 15", "Electronics",
                    "Apple", 69999.00, 10),

            new Product(2, "Galaxy S24", "Electronics",
                    "Samsung", 74999.00, 15),

            new Product(3, "MacBook Air M2", "Laptops",
                    "Apple", 99999.00, 5),

            new Product(4, "Sony WH-1000XM5", "Accessories",
                    "Sony", 29999.00, 8),

            new Product(5, "Dell Inspiron 15", "Laptops",
                    "Dell", 58999.00, 12),

            new Product(6, "Logitech MX Master 3S", "Accessories",
                    "Logitech", 8999.00, 20),

            new Product(7, "OnePlus 12", "Electronics",
                    "OnePlus", 64999.00, 7),

            new Product(8, "Samsung 55-inch TV", "Television",
                    "Samsung", 54999.00, 6)
        };

        for (Product product : products) {
            productService.addProduct(product);
        }

        // Seed Customers
        Customer[] customers = {

        	    new Customer(1, "Rahul Sharma",
        	            "rahul@example.com", "9876543210",
        	            "Bangalore, Karnataka"),

        	    new Customer(2, "Priya Patel",
        	            "priya@example.com", "9876543211",
        	            "Mumbai, Maharashtra"),

        	    new Customer(3, "Arjun Reddy",
        	            "arjun@example.com", "9876543212",
        	            "Chennai, Tamil Nadu"),

        	    new Customer(4, "Sneha Nair",
        	            "sneha@example.com", "9876543213",
        	            "Hyderabad, Telangana"),

        	    new Customer(5, "Vikram Singh",
        	            "vikram@example.com", "9876543214",
        	            "Pune, Maharashtra")
        	};

        for (Customer customer : customers) {
            customerService.registerCustomer(customer);
        }

        System.out.println("Application dummy data seeded!");
	}
}
