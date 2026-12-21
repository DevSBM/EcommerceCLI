package com.shopcli.ecommerce.view.forms.utils;

import java.util.Scanner;

public class InputHelper {

    private Scanner scanner;

    public InputHelper(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readString(String message) {

        System.out.print(message);

        return scanner.nextLine();
    }

    public int readInt(String message) {

        while (true) {

            try {
                System.out.print(message);

                return Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
            }
        }
    }

    public double readDouble(String message) {

        while (true) {

            try {
                System.out.print(message);

                return Double.parseDouble(scanner.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid amount.");
            }
        }
    }
}