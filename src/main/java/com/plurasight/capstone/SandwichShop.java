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

    //ORDER SCREEN

    public static void displayAddSandwich(Order order) {

        // Get Bread
        System.out.println("Select Bread: 1. White 2. Wheat 3. Rye 4. Wrap");
        String breadChoice = scanner.nextLine();
        String breadType = "";

        if (breadChoice.equals("1")) {
            breadType = "White";
        }
        else if (breadChoice.equals("2")) {
            breadType = "Wheat";
        }
        else if (breadChoice.equals("3")) {
            breadType = "Rye";
        }
        else if (breadChoice.equals("4")) {
            breadType = "Wrap";
        }

        // Handle Meat Selection
        System.out.println("""
            Choose your premium topping:
            1. Steak
            2. Ham
            3. Salami
            4. Roast Beef
            5. Chicken
            6. Bacon
            """);

        String toppingChoice = scanner.nextLine();
        String toppingType = "";

        double p4 = 1.00;
        double p8 = 2.00;
        double p12 = 3.00;

        double extraP4 = 0.50;
        double extraP8 = 1.0;
        double extraP12 = 1.50;

        if (toppingChoice.equals("1")) {
            toppingType = "Steak";
        }
        else if (toppingChoice.equals("2")) {
            toppingType = "Ham";
        }
        else if (toppingChoice.equals("3")) {
            toppingType = "Salami";
        }
        else if (toppingChoice.equals("4")) {
            toppingType = "Roast Beef";
        }
        else if (toppingChoice.equals("5")) {
            toppingType = "Chicken";
        }
        else if (toppingChoice.equals("6")) {
            toppingType = "Bacon";
        }

        // Get size
        System.out.println("Select size: 4, 8, or 12 inches");
        int size = Integer.parseInt(scanner.nextLine());

        // Get Toasted
        System.out.println("Toasted? (Yes or No)");
        boolean toasted = scanner.nextLine().equalsIgnoreCase("yes");

        // Create Sandwich
        Sandwich mySandwich = new Sandwich(breadType, size, toasted);

        // Create Meat object
        Meat myMeat = new Meat(toppingType, p4, p8, p12, extraP4, extraP8, extraP12);

        // Add meat to sandwich
        mySandwich.addTopping(myMeat);

        // Add sandwich to order
        order.addSandwich(mySandwich);

        System.out.println("Sandwich added!");
    }


}
