package com.plurasight.capstone;

import java.util.Scanner;

public class SandwichShop {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Home Screen
        String response = " ";
        do{
            System.out.println("""
                    1. New Order
                    0. Exit
                    """);

            response = scanner.nextLine();

            if(response.equals("1")){
                Order currentOrder = new Order(); // to create the order
                displayOrderMenu(currentOrder); // to pass it to the menu
            }
            else if(response.equals("0")){
                System.out.println("Exit application");
            }
            else{
                System.out.println("Invalid response");
            }
        }while (!response.equals("0"));


    }

    // Method for Order Screen

    public static void displayOrderMenu(Order order){
        String response =" ";

        do{
            System.out.println("""
                    Choose any of the options
                    1. Add sandwich 
                    2. Add Drink
                    3. Add Chips
                    4. Checkout
                    0. Cancel order
                    """);

            response = scanner.nextLine();

            if(response.equals("1")){
                displayAddSandwich(order);
            }
            else if(response.equals("2")){
                // display add drink screen
            }
            else if(response.equals("3")){
                 // display add chip screen
            }
            else if(response.equals("4")){
                // display checkout screen
            }
            else if(response.equals("0")){
                System.out.println("Your order has been successfully cancelled");
            }
            else{
                System.out.println("Invalid response");
            }
        }while(!response.equals("0"));
    }

    // Add sandwich screen

    public static void displayAddSandwich(Order order) {

        // Get Bread
        System.out.println("Select Bread: 1. White 2. Wheat 3. Rye 4. Wrap");
        String breadChoice = scanner.nextLine();
        String breadType = " ";

        if(breadChoice.equals("1")){
            breadType = "White";
        }
        else if(breadChoice.equals ("2")){
            breadType = "Wheat";
        }
        else if(breadChoice.equals ("3")){
            breadType = "Rye";
        }
        else if(breadChoice.equals ("4")){
            breadType = "Wrap";
        }

        // Get size

        System.out.println("Select size: 4, 8, or 12 inches");
        int size = Integer.parseInt(scanner.nextLine());

        // Get Toasted
        System.out.println("Toasted? (Yes or No)");
        boolean toasted = scanner.nextLine().equalsIgnoreCase("yes");

        // Create Object
        Sandwich mySandwich = new Sandwich(breadType, size, toasted);

        //Handle Toppings

        //Add to order
        order.addSandwich(mySandwich);
        System.out.println("Sandwich added!");





    }


}
