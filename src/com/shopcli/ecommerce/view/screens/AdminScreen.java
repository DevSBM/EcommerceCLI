package com.shopcli.ecommerce.view.screens;

import java.util.List;
import java.util.Scanner;

import com.shopcli.ecommerce.interfaces.Screen;
import com.shopcli.ecommerce.model.Order;
import com.shopcli.ecommerce.model.Product;
import com.shopcli.ecommerce.service.CustomerService;
import com.shopcli.ecommerce.service.OrderService;
import com.shopcli.ecommerce.service.ProductService;
import com.shopcli.ecommerce.view.forms.product.AddProductForm;
import com.shopcli.ecommerce.view.forms.product.DeleteProductForm;
import com.shopcli.ecommerce.view.screens.product.SearchProductsScreen;
import com.shopcli.ecommerce.view.screens.product.UpdateProductScreen;

public class AdminScreen implements Screen {

    private Scanner scanner;
    private Screen mainMenu;
    private ProductService productService;
    private CustomerService customerService;
    private OrderService orderService;

    public AdminScreen(Scanner scanner, Screen mainMenu) {
        this.scanner = scanner;
        this.mainMenu = mainMenu;
        productService = new ProductService();
        customerService = new CustomerService();
        orderService = new OrderService();
    }

    @Override
    public void render() {

        System.out.println("\n========== ADMIN MENU ==========");

        System.out.println("1. Add Product");
        System.out.println("2. View Products");
        System.out.println("3. Search Product");
        System.out.println("4. Update Product");
        System.out.println("5. Delete Product");
        System.out.println("6. View Customers");
        System.out.println("7. View All Orders");
        System.out.println("8. Go Back");

        System.out.print("Enter your choice: ");
    }

    @Override
    public Screen handleInput() {

        String choice = scanner.nextLine();

        switch (choice) {

            case "1":
                {
                	AddProductForm addProductForm = new AddProductForm();
                	Product newProduct = addProductForm.collectDetails();
                	
                	productService.addProduct(newProduct);
                	
                	return this;
                }

            case "2":
            {
            	List<Product> allProducts = productService.getAllProducts();
            	for(Product p: allProducts) {
            		System.out.println(p);
            	}
            	return this;
            }

            case "3":
                return new SearchProductsScreen(scanner, this);

            case "4":
                return new UpdateProductScreen(scanner,productService, this);

            case "5":
                {
                	DeleteProductForm deleteProductForm = new DeleteProductForm();
                	int productId = deleteProductForm.collectDetails();
                	productService.deleteProduct(productId);
                	return this;
                }

            case "6":
            {
            	customerService.viewAllCustomers();
                return this;}

            case "7":
            {
            	List<Order> allOrders =  orderService.getAllOrders();
            	for(Order o: allOrders) {
            		System.out.println(o);
            	}
            	if(allOrders.size()==0) {
            		System.out.println("No orders found!!");
            	}
                return this;
            }
            case "8":
                return mainMenu;

            default:
                System.out.println("Invalid choice!");
                return this;
        }
    }
}