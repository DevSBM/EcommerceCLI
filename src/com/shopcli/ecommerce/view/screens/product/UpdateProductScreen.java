package com.shopcli.ecommerce.view.screens.product;


import java.util.Scanner;

import com.shopcli.ecommerce.interfaces.Screen;
import com.shopcli.ecommerce.model.Product;
import com.shopcli.ecommerce.service.ProductService;
import com.shopcli.ecommerce.view.forms.utils.InputHelper;

public class UpdateProductScreen implements Screen {

    private final InputHelper input;
    private final ProductService productService;
    private Screen goBackScreen;
    private Product productToUpdate=null;

    public UpdateProductScreen(
    		Scanner scanner,
            ProductService productService,Screen goBackScreen) {

        this.input = new InputHelper(scanner);
        this.productService = productService;
        this.goBackScreen = goBackScreen;
    }

    public void render() {

        System.out.println("\n========== UPDATE PRODUCT ==========");

        Product product;

        // Find existing product
        while (true) {
        	
        	try {
        		int id = input.readInt(
                        "Enter product ID: ",
                        value -> value > 0,
                        "Product ID must be greater than zero."
                );

                productToUpdate = productService.getProductById(id);

                if (productToUpdate != null) {
                    break;
                }
        	}
        	catch(Exception e) {
        		 System.err.println("Product not found. Please try again.");
        	}

            

            System.err.println("Product not found. Please try again.");
        }

        System.out.println("\nProduct found!");
        System.out.println(productToUpdate);
        
        
        System.out.println("\n========== UPDATE OPTIONS ==========");
        System.out.println("1. Update Product Name");
        System.out.println("2. Update Category");
        System.out.println("3. Update Brand");
        System.out.println("4. Update Price");
        System.out.println("5. Update Quantity");
        System.out.println("6. Back to User Screen");

            
    }



	@Override
	public Screen handleInput() {
		String choice = input.readString(
                "Enter your choice: "
        );

        switch (choice) {

            case "1": {
                String name = input.readString(
                        "Enter new product name: ",
                        value -> value != null && !(value.length()==0),
                        "Product name cannot be empty."
                );

                productService.updateProductName(
                		productToUpdate, name
                );

                return goBackScreen;
            }

            case "2": {
                String category = input.readString(
                        "Enter new category: ",
                        value -> value != null && !(value.length()==0),
                        "Category cannot be empty."
                );

                productService.updateProductCategory(
                        productToUpdate, category
                );

                System.out.println("Category updated successfully!");
                return goBackScreen;
            }

            case "3": {
                String brand = input.readString(
                        "Enter new brand: ",
                        value -> value != null && !(value.length()==0),
                        "Brand cannot be empty."
                );

                productService.updateProductBrand(
                		productToUpdate, brand
                );

                System.out.println("Brand updated successfully!");
                return goBackScreen;
            }

            case "4": {
                double price = input.readDouble(
                        "Enter new price: ",
                        value -> Double.isFinite(value) && value > 0,
                        "Price must be greater than zero."
                );

                productService.updateProductPrice(
                		productToUpdate, price
                );

                System.out.println("Price updated successfully!");
                return goBackScreen;
            }

            case "5": {
                int quantity = input.readInt(
                        "Enter new quantity: ",
                        value -> value >= 0,
                        "Quantity cannot be negative."
                );

                productService.updateProductQuantity(
                		productToUpdate, quantity
                );

                System.out.println("Quantity updated successfully!");
                return goBackScreen;
            }

            case "6": {
            	return goBackScreen;
            }
            default:
                System.err.println("Invalid choice. Try again.");
                return this;
        }
    
	}
}