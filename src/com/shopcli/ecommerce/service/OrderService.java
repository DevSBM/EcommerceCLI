package com.shopcli.ecommerce.service;

import java.time.LocalDate;
import java.util.List;

import com.shopcli.ecommerce.enums.OrderStatus;
import com.shopcli.ecommerce.exception.InsufficientStockException;
import com.shopcli.ecommerce.model.CartItem;
import com.shopcli.ecommerce.model.Customer;
import com.shopcli.ecommerce.model.Order;
import com.shopcli.ecommerce.model.Product;
import com.shopcli.ecommerce.repository.OrderRepository;

//Requirements:
//21. Place an order.
//22. Generate a unique order ID.
//23. Clear the cart after a successful order.
//24. View order details.
//25. View all orders of a customer.
//26. Cancel an order


//	Handles order placement, tracking, and cancellation.
public class OrderService {
	private CustomerService customerService;
	private ProductService productService;
	private CartService cartService;
	
	private OrderRepository orderRepository;
	
	private static int ORDER_COUNTER = 0;
	
	
	// Initializes the services and order repository.
	public OrderService() {
		customerService = new CustomerService();
		productService = new ProductService();
		orderRepository = new OrderRepository();
		
		cartService = new CartService();
	}
	
	
	// Places an order after checking product availability.
	public Order placeOrder(int customerId) {
			
			Customer c =  customerService.getCustomerById(customerId);
			if(c==null) {
				System.err.println("Customer not found. Order is not placed.");
				return null;
			}
			
			List<CartItem> cartItems = c.getCustomerCart().getCartItems();
	        // Check if cart is empty
	        if (cartItems == null || cartItems.isEmpty()) {
	            System.err.println("Your cart is empty. Cannot place order.");
	            return null;
	        }

	        // Calculates the total order amount.
	        double totalAmount = 0;

	        for (CartItem item : cartItems) {
	        	try {					
	        		Product p = productService.getProductById(item.getProductId());
	        		if(p.getQuantity()>=item.getQuantity()) {	        			
	        			totalAmount += p.getPrice() * item.getQuantity();
	        		}
	        		else {
	        			throw new InsufficientStockException(p);
	        		}
				} catch (Exception e) {
					System.err.println(e.getMessage());
					System.err.println("Cannot place order. Returning...");
					return null;
				}
	        }
	        
//	        Reducing quantity for successfully placed products
	        for (CartItem item : cartItems) {
	        	try {					
	        		Product p = productService.getProductById(item.getProductId());
	        		p.setQuantity(p.getQuantity()-item.getQuantity());
				} catch (Exception e) {
					System.err.println(e.getMessage());
					System.err.println("Cannot place order. Returning...");
					return null;
				}
	        }
	        
	        // Generates a unique order ID.
	        ORDER_COUNTER++;

	        // Creates the order with its details.
	        Order order = new Order(
	                ORDER_COUNTER,
	                customerId,
	                totalAmount,
	                cartItems,
	                OrderStatus.PLACED,
	                LocalDate.now()
	        );

	        // Saving the order in repository
	        orderRepository.addOrder(order);
	        System.out.println("Order placed successfully!");
	        System.out.println("Order ID: " + order.getOrderId());
	        System.out.println("Total Amount: " + order.getTotalAmount());
	        
	        // Clears the customer's cart after placing the order.
	        cartService.clearCartItems(customerId);

	        return order;
	    }
	
	
	// Displays all orders placed by a customer.
	public List<Order> viewAllOrderByCustomer(int customerId) {
		Customer c =  customerService.getCustomerById(customerId);
		if(c==null) {
			System.out.println("Customer does not exist.");
			return null;
		}
		
		List<Order> customerOrders = orderRepository.getOrdersByCustomer(customerId);
		
		for(Order order: customerOrders) {
			System.out.println(order);
		}
		
		return customerOrders;
	}
	
	// Returns all orders in the system.
	public List<Order> getAllOrders(){
		return orderRepository.getOrders();
	}
	
	// Cancels an order by updating its status.
	public void cancelOrder(int orderId) {
		orderRepository.updateStatusForOrder(orderId, OrderStatus.CANCELLED);
	}
}
