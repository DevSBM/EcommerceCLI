package com.shopcli.ecommerce.view.screens;

import java.util.Scanner;

import com.shopcli.ecommerce.interfaces.Screen;

public class MainMenuScreen implements Screen {

    private Scanner scanner;

    public MainMenuScreen(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public void render() {

        System.out.println("\n========== E-COMMERCE ==========");

        System.out.println("1. Admin");
        System.out.println("2. Customer");
        System.out.println("3. Exit");

        System.out.print("Enter your choice: ");
    }

    @Override
    public Screen handleInput() {

        String choice = scanner.nextLine();

        switch (choice) {

            case "1":
                return new AdminScreen(scanner, this);

            case "2":
                return new UserScreen(scanner, this);

            case "3":
                return null;

            default:
                System.out.println("Invalid choice!");
                return this;
        }
    }
}