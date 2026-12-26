package com.shopcli.ecommerce.main;

import java.util.Scanner;

import com.shopcli.ecommerce.interfaces.Screen;
import com.shopcli.ecommerce.view.screens.MainMenuScreen;


//	Entry point of the e-commerce application.
public class EcommerceApplication {

	// Starts the application and handles screen navigation.
	public static void main(String[] args) {
		
		// Loads some initial data into the application.
		DataSeeder.seed();
		
		Scanner scanner = new Scanner(System.in);
		
		// Initial screen seen by user (Main Menu)
		Screen currentScreen =
                new MainMenuScreen(scanner);

        // Keeps navigating between screens until the user exits.
        while (currentScreen != null) {

        	// Displays the current screen selected by user
            currentScreen.render();

            // Processes user input and moves to the next screen.
            currentScreen = currentScreen.handleInput();
        }
        
        // Closes the scanner before exiting.
        scanner.close();
        
        System.out.println("Exitted the application.");
	}
	
	

}
