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

        //Asking about extra meat
        addExtraMeat(mySandwich, myMeat);

        // Add sandwich to order
        order.addSandwich(mySandwich);

        System.out.println("Sandwich added!");
    }


    public static void addMeats(Sandwich sandwich) {

        String response = "yes";

        while (response.equalsIgnoreCase("yes")) {

            System.out.println("""
                Choose your meat:
                1. Steak
                2. Ham
                3. Salami
                4. Roast Beef
                5. Chicken
                6. Bacon
                """);

            String choice = scanner.nextLine();

            String name = "";

            if (choice.equals("1")) {
                name = "Steak";
            }
            else if (choice.equals("2")) {
                name = "Ham";
            }
            else if (choice.equals("3")) {
                name = "Salami";
            }
            else if (choice.equals("4")) {
                name = "Roast Beef";
            }
            else if (choice.equals("5")) {
                name = "Chicken";
            }
            else if (choice.equals("6")) {
                name = "Bacon";
            }
            else {
                System.out.println("Invalid selection.");
                continue;
            }

            Meat meat = new Meat(
                    name,
                    1.00, 2.00, 3.00,
                    0.50, 1.00, 1.50
            );

            // Add regular meat
            sandwich.addTopping(meat);

            // Ask about extra portions
            addExtraMeat(sandwich, meat);

            System.out.println("Would you like to add another meat? (Yes or No)");
            response = scanner.nextLine();
        }
    }




    public static void addExtraMeat(Sandwich sandwich, Meat meat) {

        System.out.println("Would you like extra meat? (Yes or No)");
        String response = scanner.nextLine();

        if (response.equalsIgnoreCase("yes")) {

            System.out.println("How many extra portions? (1 or 2)");
            int quantity = Integer.parseInt(scanner.nextLine());

            if (quantity >= 1 && quantity <= 2) {
                for (int i = 0; i < quantity; i++) {
                    sandwich.addExtraTopping(meat);
                }

                System.out.println("Extra meat added!");
            }
            else {
                System.out.println("Invalid quantity. Please select 1 or 2.");
            }
        }


    }

    public static void addDrink(Order order) {
        System.out.println("""
            Choose drink size:
            1. Small - $2.00
            2. Medium - $2.50
            3. Large - $3.00
            """);

        String sizeChoice = scanner.nextLine();
        String drinkSize = "";

        if (sizeChoice.equals("1")) {
            drinkSize = "Small";
        } else if (sizeChoice.equals("2")) {
            drinkSize = "Medium";
        } else if (sizeChoice.equals("3")) {
            drinkSize = "Large";
        } else {
            System.out.println("Invalid selection.");
            return;
        }

        System.out.println("""
            Choose drink flavour:
            1. Coke
            2. Sprite
            3. Fanta
            """);

        String flavourChoice = scanner.nextLine();
        String drinkFlavour = "";

        if (flavourChoice.equals("1")) {
            drinkFlavour = "Coke";
        } else if (flavourChoice.equals("2")) {
            drinkFlavour = "Sprite";
        } else if (flavourChoice.equals("3")) {
            drinkFlavour = "Fanta";
        } else {
            System.out.println("Invalid selection.");
            return;
        }

        Drink drink = new Drink(drinkSize, drinkFlavour);
        order.addDrink(drink);

        System.out.println("Drink added!");
    }


}
