package com.shopcli.ecommerce.view.screens;

import java.util.List;
import java.util.Scanner;

import com.shopcli.ecommerce.enums.SearchProductBy;
import com.shopcli.ecommerce.interfaces.Screen;
import com.shopcli.ecommerce.model.Customer;
import com.shopcli.ecommerce.model.Product;
import com.shopcli.ecommerce.service.CartService;
import com.shopcli.ecommerce.service.CustomerService;
import com.shopcli.ecommerce.service.OrderService;
import com.shopcli.ecommerce.service.ProductService;
import com.shopcli.ecommerce.view.forms.customer.AddCustomerForm;
import com.shopcli.ecommerce.view.forms.utils.InputHelper;

public class UserScreen implements Screen {

    private Scanner scanner;
    private Screen mainMenu;
    final private InputHelper inputHelper;
    
    private CustomerService customerService;
    private ProductService productService;
    private CartService cartService;
    private OrderService orderService;
    
    int loggedInCustomerId = 1;
    

    public UserScreen(Scanner scanner, Screen mainMenu) {
        this.scanner = scanner;
        this.mainMenu = mainMenu;
        
        inputHelper = new InputHelper(scanner);
        
        customerService = new CustomerService();
        cartService = new CartService();
        productService = new ProductService();
        
        
        orderService = new OrderService();
    }

    @Override
    public void render() {

        System.out.println("\n========== CUSTOMER MENU ==========");

        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. View All Products");
        System.out.println("4. Search Product");
        System.out.println("5. Add Product to Cart");
        System.out.println("6. View Cart");
        System.out.println("7. Remove Product from Cart");
        System.out.println("8. Place Order");
        System.out.println("9. View My Orders");
        System.out.println("10. Cancel Order");
        System.out.println("11. Logout");

        System.out.print("Enter your choice: ");
    }

    @Override
    public Screen handleInput() {

        String choice = scanner.nextLine();

        switch (choice) {

            case "1":
            	AddCustomerForm  addCustomerForm = new AddCustomerForm();
            	Customer newCustomer = addCustomerForm.collectDetails();
            	customerService.registerCustomer(newCustomer);
                return this;

            case "2":
            	{
            		loggedInCustomerId = inputHelper.readInt("Enter customer id to login with: ");
            		Customer c = customerService.searchCustomerById(loggedInCustomerId);
            		if(c==null) {
            			System.out.println("Customer not found!!");
            		}
            		return this;
            	}

            case "3":
            {
            	List<Product> allProducts = productService.getAllProducts();
            	
            	for(Product p: allProducts) {
            		System.out.println(p);
            	}
            	
                return this;
            }

            case "4":
            {
            	String searchValue = inputHelper.readString("Enter Search Value: ");
            	List<Product> result = productService.searchProducts(SearchProductBy.NAME, searchValue);
            	
            	for(Product p: result) {
            		System.out.println(p);
            	}
            	
                return this;
            }

            case "5":
            	{
            		int productId = inputHelper.readInt("Enter product id to add: ");
            		cartService.addToCart(loggedInCustomerId,productId);
            		return this;
            	}

            case "6":
            {
            	cartService.viewCartForCustomer(loggedInCustomerId);
                return this;
            }

            case "7":
            	int productId = inputHelper.readInt("Enter product id to remove: ");
            	cartService.removeCartItem(loggedInCustomerId, productId);
                return this;

            case "8":
            	orderService.placeOrder(loggedInCustomerId);
                return this;

            case "9":
            	orderService.viewAllOrderByCustomer(loggedInCustomerId);
                return this;

            case "10":
            	int orderId = inputHelper.readInt("Enter orderId to cancel...");
            	orderService.cancelOrder(orderId);
                return this;

            case "11":
            	System.out.println("Logging out...");
                return mainMenu;

            default:
                System.out.println("Invalid choice!");
                return this;
        }
    }
}
