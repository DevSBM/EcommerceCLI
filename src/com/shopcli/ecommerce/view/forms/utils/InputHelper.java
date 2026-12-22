package com.shopcli.ecommerce.view.forms.utils;

import java.util.Scanner;
import java.util.function.Predicate;

public class InputHelper {

    private Scanner scanner;

    public InputHelper(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readString(String message) {

        System.out.print(message);

        return scanner.nextLine();
    }
    
    public String readString(
            String message,
            Predicate<String> validator,
            String errorMessage) {

        while (true) {

            String input = readString(message);

            if (validator.test(input)) {
                return input;
            }

            System.err.println(errorMessage);
        }
    }

    public int readInt(String message) {

        while (true) {

            try {
                System.out.print(message);

                return Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {

                System.err.println("Please enter a valid number.");
            }
        }
    }
    public int readInt(
            String message,
            Predicate<Integer> validator,
            String errorMessage) {

        while (true) {
                int input = readInt(message);

                if (validator.test(input)) {
                    return input;
                }

                System.err.println(errorMessage);
        }
    }

    public double readDouble(String message) {

        while (true) {

            try {
                System.out.print(message);

                return Double.parseDouble(scanner.nextLine());

            } catch (NumberFormatException e) {

                System.err.println("Please enter a valid amount.");
            }
        }
    }
    
    public double readDouble(
            String message,
            Predicate<Double> validator,
            String errorMessage) {

        while (true) {
                double input = readDouble(message);

                if (validator.test(input)) {
                    return input;
                }

                System.err.println(errorMessage);


        }
    }
}