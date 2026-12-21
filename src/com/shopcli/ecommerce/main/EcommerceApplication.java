package com.shopcli.ecommerce.main;

import java.util.Scanner;

import com.shopcli.ecommerce.interfaces.Screen;
import com.shopcli.ecommerce.view.screens.MainMenuScreen;

public class EcommerceApplication {

	public static void main(String[] args) {
		
		DataSeeder.seed();
		
		Scanner scanner = new Scanner(System.in);
		
		Screen currentScreen =
                new MainMenuScreen(scanner);

        while (currentScreen != null) {

            currentScreen.render();

            currentScreen = currentScreen.handleInput();
        }
        
        scanner.close();
        
        System.out.println("Exitted the application.");
	}
	
	

}
