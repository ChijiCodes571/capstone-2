package com.plurasight.capstone;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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
                addDrink(order);
            }
            else if(response.equals("3")){
                 addChip(order);
            }
            else if(response.equals("4")){
                if (order.getSandwiches().isEmpty()
                        && order.getDrinks().isEmpty()
                        && order.getChips().isEmpty()) {

                    System.out.println("Your order is empty. Please add an item.");

                } else {
                    displayCheckout(order);
                    response = "0";
                }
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
        System.out.println("""
            Select Bread:
            1. White
            2. Wheat
            3. Rye
            4. Wrap
            """);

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
        else {
            System.out.println("Invalid bread selection.");
            return;
        }

        // Get size
        System.out.println("Select size: 4, 8, or 12 inches");
        int size = Integer.parseInt(scanner.nextLine());

        if (size != 4 && size != 8 && size != 12) {
            System.out.println("Invalid sandwich size.");
            return;
        }

        // Get Toasted
        System.out.println("Toasted? (Yes or No)");
        boolean toasted = scanner.nextLine().equalsIgnoreCase("yes");

        // Create Sandwich
        Sandwich mySandwich = new Sandwich(breadType, size, toasted);

        // Add meat selections
        addMeats(mySandwich);

        // Add cheese selection
        addCheese(mySandwich);

        //Add otherTopping to selection
        addOtherToppings(mySandwich);

        //Add sauce to  selection
        addSauces(mySandwich);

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


    public static void addCheese(Sandwich sandwich) {

        String response = "yes";

        while (response.equalsIgnoreCase("yes")) {

            System.out.println("""
                Choose your cheese:
                1. American
                2. Provolone
                3. Cheddar
                4. Swiss
                """);

            String choice = scanner.nextLine();

            String name = "";

            if (choice.equals("1")) {
                name = "American";
            }
            else if (choice.equals("2")) {
                name = "Provolone";
            }
            else if (choice.equals("3")) {
                name = "Cheddar";
            }
            else if (choice.equals("4")) {
                name = "Swiss";
            }
            else {
                System.out.println("Invalid selection.");
                continue;
            }

            Cheese cheese = new Cheese(
                    name,
                    0.75, 1.50, 2.25,
                    0.30, 0.60, 0.90
            );

            sandwich.addTopping(cheese);

            System.out.println("Would you like extra cheese? (Yes or No)");
            String extraResponse = scanner.nextLine();

            if (extraResponse.equalsIgnoreCase("yes")) {
                System.out.println("How many extra portions? (1 or 2)");
                int quantity = Integer.parseInt(scanner.nextLine());

                if (quantity >= 1 && quantity <= 2) {
                    for (int i = 0; i < quantity; i++) {
                        sandwich.addExtraTopping(cheese);
                    }

                    System.out.println("Extra cheese added!");
                }
                else {
                    System.out.println("Invalid quantity.");
                }
            }

            System.out.println("Would you like to add another cheese? (Yes or No)");
            response = scanner.nextLine();
        }
    }


    public static void addOtherToppings(Sandwich sandwich) {

        String response = "yes";

        while (response.equalsIgnoreCase("yes")) {

            System.out.println("""
                Choose your topping:
                1. Lettuce
                2. Peppers
                3. Onions
                4. Tomatoes
                5. Jalapenos
                6. Cucumbers
                7. Pickles
                8. Guacamole
                9. Mushrooms
                """);

            String choice = scanner.nextLine();
            String name = "";

            if (choice.equals("1")) {
                name = "Lettuce";
            } else if (choice.equals("2")) {
                name = "Peppers";
            } else if (choice.equals("3")) {
                name = "Onions";
            } else if (choice.equals("4")) {
                name = "Tomatoes";
            } else if (choice.equals("5")) {
                name = "Jalapenos";
            } else if (choice.equals("6")) {
                name = "Cucumbers";
            } else if (choice.equals("7")) {
                name = "Pickles";
            } else if (choice.equals("8")) {
                name = "Guacamole";
            } else if (choice.equals("9")) {
                name = "Mushrooms";
            } else {
                System.out.println("Invalid selection.");
                continue;
            }

            OtherTopping topping = new OtherTopping(
                    name, 0, 0, 0, 0, 0, 0
            );

            sandwich.addTopping(topping);

            System.out.println("Would you like extra " + name + "? (Yes or No)");
            String extraResponse = scanner.nextLine();

            if (extraResponse.equalsIgnoreCase("yes")) {
                OtherTopping extraTopping = new OtherTopping(
                        name, 0, 0, 0, 0, 0, 0
                );

                sandwich.addExtraTopping(extraTopping);
                System.out.println("Extra topping added!");
            }

            System.out.println("Would you like another topping? (Yes or No)");
            response = scanner.nextLine();
        }
    }


    public static void addSauces(Sandwich sandwich) {

        String response = "yes";

        while (response.equalsIgnoreCase("yes")) {

            System.out.println("""
                Choose your sauce:
                1. Mayo
                2. Mustard
                3. Ketchup
                4. Italian
                5. Thousand Island
                6. Vinaigrette
                """);

            String choice = scanner.nextLine();
            String name = "";

            if (choice.equals("1")) {
                name = "Mayo";
            } else if (choice.equals("2")) {
                name = "Mustard";
            } else if (choice.equals("3")) {
                name = "Ketchup";
            } else if (choice.equals("4")) {
                name = "Italian";
            } else if (choice.equals("5")) {
                name = "Thousand Island";
            } else if (choice.equals("6")) {
                name = "Vinaigrette";
            } else {
                System.out.println("Invalid selection.");
                continue;
            }

            Sauces sauce = new Sauces(
                    name, 0, 0, 0, 0, 0, 0
            );

            sandwich.addTopping(sauce);

            System.out.println("Would you like another sauce? (Yes or No)");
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

    //add drink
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


    // add chip
    public static void addChip(Order order) {
        System.out.println("""
            Choose your chips:
            1. Original
            2. BBQ
            3. Sour Cream
            4. Salt and Vinegar
            """);

        String choice = scanner.nextLine();
        String chipSize = "";

        if (choice.equals("1")) {
            chipSize = "Original";
        } else if (choice.equals("2")) {
            chipSize = "BBQ";
        } else if (choice.equals("3")) {
            chipSize = "Sour Cream";
        } else if (choice.equals("4")) {
            chipSize = "Salt and Vinegar";
        } else {
            System.out.println("Invalid selection.");
            return;
        }

        Chip chip = new Chip(chipSize);
        order.addChip(chip);

        System.out.println("Chips added!");
    }

    // Checkout screen
    public static void displayCheckout(Order order) {

        System.out.println("\n========== ORDER SUMMARY ==========");

        // Display sandwiches
        for (Sandwich sandwich : order.getSandwiches()) {

            System.out.println("\nSandwich:");
            System.out.println("Bread: " + sandwich.getBreadType());
            System.out.println("Size: " + sandwich.getSandwichSize() + " inches");
            System.out.println("Toasted: " + sandwich.isToasted());

            System.out.println("Toppings:");
            for (Toppings topping : sandwich.getToppings()) {
                System.out.println("- " + topping.getToppingName());
            }

            System.out.println("Extra toppings:");
            for (Toppings topping : sandwich.getExtraToppings()) {
                System.out.println("- " + topping.getToppingName());
            }

            System.out.printf("Sandwich price: $%.2f%n", sandwich.getPrice());
        }

        // Display drinks
        for (Drink drink : order.getDrinks()) {
            System.out.println("\nDrink: " + drink.getDrinkSize()
                    + " " + drink.getDrinkFlavour());
            System.out.printf("Price: $%.2f%n", drink.getPrice());
        }

        // Display chips
        for (Chip chip : order.getChips()) {
            System.out.println("\nChips: " + chip.getChipSize());
            System.out.printf("Price: $%.2f%n", chip.getPrice());
        }

        // Display total
        System.out.println("\n===================================");
        System.out.printf("TOTAL: $%.2f%n", order.calculateTotal());

        System.out.println(); //in order to have spacing
        System.out.println("Would you like to confirm your order? (Yes/No)");

        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("yes")) {
            saveReceipt(order);
            System.out.println("Your order has been confirmed!");
        }
        else {
            System.out.println("Your order has been cancelled.");
        }
    }

    // save receipt

    public static void saveReceipt(Order order) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        String fileName = LocalDateTime.now().format(formatter) + ".txt";

        File receiptFile = new File("receipts", fileName);

        try (FileWriter writer = new FileWriter(receiptFile)) {

            writer.write("========== RECEIPT ==========\n\n");

            for (Sandwich sandwich : order.getSandwiches()) {
                writer.write(sandwich.getSandwichSize() + "-inch "
                        + sandwich.getBreadType() + " sandwich\n");

                writer.write("Toasted: " + sandwich.isToasted() + "\n");

                writer.write("Toppings:\n");
                for (Toppings topping : sandwich.getToppings()) {
                    writer.write("- " + topping.getToppingName() + "\n");
                }

                writer.write("Extra toppings:\n");
                for (Toppings topping : sandwich.getExtraToppings()) {
                    writer.write("- " + topping.getToppingName() + "\n");
                }

                writer.write("Sandwich price: $" + sandwich.getPrice() + "\n\n");
            }

            for (Drink drink : order.getDrinks()) {
                writer.write(drink.getDrinkSize() + " "
                        + drink.getDrinkFlavour() + "\n");
                writer.write("Price: $" + drink.getPrice() + "\n\n");
            }

            for (Chip chip : order.getChips()) {
                writer.write(chip.getChipSize() + " chips\n");
                writer.write("Price: $" + chip.getPrice() + "\n\n");
            }

            writer.write("Total: $" + order.calculateTotal());

            System.out.println("Receipt saved successfully!");

        } catch (IOException e) {
            System.out.println("Unable to save receipt: " + e.getMessage());
        }
    }



}
