package com.shopcli.ecommerce.view.screens.product;

import java.util.Scanner;

import com.shopcli.ecommerce.enums.SearchProductBy;
import com.shopcli.ecommerce.interfaces.Screen;
import com.shopcli.ecommerce.service.ProductService;
import com.shopcli.ecommerce.view.forms.utils.InputHelper;

public class SearchProductsScreen implements Screen {

    private Scanner scanner;
    private Screen goBackScreen;
    private InputHelper inputHelper;
    private ProductService productService = new ProductService();
    
    public SearchProductsScreen(Scanner scanner, Screen goBackScreen) {
        this.scanner = scanner;
        this.goBackScreen = goBackScreen;
        inputHelper = new InputHelper(scanner);
    }

    @Override
    public void render() {
        System.out.println("\n========== SEARCH PRODUCTS ==========");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.println("3. Search by Category");
        System.out.println("4. Search by Brand");
        System.out.println("5. Search by Price Range");
        System.out.println("6. Go Back");
        System.out.print("Enter your choice: ");
    }

    @Override
    public Screen handleInput() {

        int choice;

        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return this;
        }

        switch (choice) {

            case 1:
                System.out.println("Search by ID selected.");
                return this;

            case 2:
                System.out.println("Search by Name selected.");
                String searchVal = inputHelper.readString("Enter Search Value");
                productService.searchProducts(SearchProductBy.NAME, searchVal);
                return this;

            case 3:
                System.out.println("Search by Category selected.");
                return this;

            case 4:
                System.out.println("Search by Brand selected.");
                return this;

            case 5:
                System.out.println("Search by Price Range selected.");
                return this;

            case 6:
                return goBackScreen;

            default:
                System.out.println("Invalid choice. Try again.");
                return this;
        }
    }
}