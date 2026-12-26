package com.shopcli.ecommerce.service;

import com.shopcli.ecommerce.exception.CustomerNotFoundException;
import com.shopcli.ecommerce.model.Cart;
import com.shopcli.ecommerce.model.CartItem;
import com.shopcli.ecommerce.model.Customer;
import com.shopcli.ecommerce.model.Product;
import com.shopcli.ecommerce.repository.CustomerRepository;
import com.shopcli.ecommerce.repository.ProductRepository;

//Requirements
//14. Add a product to the cart. (Done)
//15. Remove a product from the cart. (Done)
//16. Increase product quantity. (Done)
//17. Decrease product quantity. (Done)
//18. View the cart. (Done)
//19. Calculate the total cart value. (Done)
//20. Clear the cart (Done)


//Handles all cart-related operations for customers.
public class CartService {
	private CustomerRepository customerRepository;
	private ProductRepository productRepository;
	private ProductService productService;
	
	public CartService() {
		customerRepository = new CustomerRepository();
		productRepository = new ProductRepository();
		productService = new ProductService();
	}
	
	
	// Adds a product to the customer's cart.
	public void addToCart(int customerId,int productId) {
		try {
//        	Check if product is in stock
			Product productToAdd = productService.getProductById(productId);
			if((productToAdd==null) || (productToAdd.getQuantity()<=0)) {
				System.err.println("Product you are trying to add is out of stock!");
				return;
			}
			
			Cart cart = getCartForCustomer(customerId);
			
			
			// Increases the quantity if the product is already in the cart.
			// Otherwise, adds it as a new cart item.
			for (CartItem item : cart.getCartItems()) {

	            if (item.getProductId() == productId) {

	                item.setQuantity(item.getQuantity()+1);

	                System.out.println("Product quantity updated.");
	                return;
	            }
	        }
			
			CartItem cartItem = new CartItem(productId,1);
			cart.getCartItems().add(cartItem);
			
			System.out.println("Product added to cart!!");
			
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
	}
	
	
	// Increases the quantity of an existing cart item.
	public void increaseQuantity(int customerId,int productId) {
		try {
			Cart cart = getCartForCustomer(customerId);
			
			
			/**
			 * If the product already exists we will increase
			 * the quantity of the product item by 1 
			 * otherwise we will add the item to the cart
			 * **/
			
			for (CartItem item : cart.getCartItems()) {

	            if (item.getProductId() == productId) {
	                
//	            	To-Do: Check if product is in stock
	                item.setQuantity(item.getQuantity()+1);

	                System.out.println("Product quantity updated.");
	                return;
	            }
	        }
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
	}
	
	
	// Decreases the quantity and removes the item if it reaches zero.
	public void decreaseQuantity(int customerId,int productId) {
		try {
			Cart cart = getCartForCustomer(customerId);
			
			
			/**
			 * Decrease Quantity for already existing product
			 *  **/
			
			for (CartItem item : cart.getCartItems()) {

	            if (item.getProductId() == productId) {
	                
	                item.setQuantity(item.getQuantity()-1);
	                
	                if(item.getQuantity()==0) {
	                	removeCartItem(customerId,productId);
	                }

	                System.out.println("Product quantity updated.");
	                return;
	            }
	        }
			
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
	}

	// Removes a specific product from the customer's cart.
	public void removeCartItem(int customerId,int productId) {
		try {
			Cart cart = getCartForCustomer(customerId);
			
			
			cart.getCartItems().removeIf(item->item.getProductId()==productId);
			
			System.out.println("Product removed from cart!!");
			
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
	}
	
	// Removes all items from the customer's cart.
	public void clearCartItems(int customerId) {
		try {
			Cart cart = getCartForCustomer(customerId);
			
			System.out.println("Clearing cart items for customer: "+customerId);
			cart.getCartItems().clear();
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	
	// Calculates and displays the total value of the cart.
	public void calculateTotalCartValue(int customerId) {
		try {
			Cart cart = getCartForCustomer(customerId);
			double cartValue = 0;
			for(CartItem item: cart.getCartItems()) {
				try {
					Product p = productRepository.getProductById(item.getProductId());
					cartValue+=(item.getQuantity()*p.getPrice());
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}
			}
			System.out.println("Total Cart Value: "+cartValue);
			
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	// Displays cart items along with their prices and total value.
	public void viewCartForCustomer(int customerId) {
		try {
			Cart cart = getCartForCustomer(customerId);

	        double grandTotal = 0.0;
	        
			System.out.printf("%-8s %-20s %-12s %-8s %-12s%n",
	                "ID", "PRODUCT", "BRAND", "QTY", "PRICE");

	        System.out.println("--------------------------------------------------------------");

	        for (CartItem item : cart.getCartItems()) {
	            try {
	                Product p = productRepository.getProductById(
	                        item.getProductId());

	                int quantity = item.getQuantity();
	                double price = p.getPrice();
	                double subtotal = price * quantity;

	                grandTotal += subtotal;

	                System.out.printf("%-8d %-20s %-12s %-8d ₹%-11.2f%n",
	                        p.getProductId(),
	                        p.getProductName(),
	                        p.getBrand(),
	                        quantity,
	                        price);

	                System.out.printf("         Subtotal: ₹%.2f%n", subtotal);

	            } catch (Exception e) {
	                System.out.println("Error: " + e.getMessage());
	            }
	        }
			System.out.println("TOTAL CART VALUE: "+grandTotal);
		} catch (Exception e) {
			
		}
	}


	// Returns the cart belonging to the given customer.
	public Cart getCartForCustomer(int customerId) throws CustomerNotFoundException {
		Customer customer = customerRepository.getCustomerById(customerId);
		Cart cart = customer.getCustomerCart();
		
		return cart;
	}
}
