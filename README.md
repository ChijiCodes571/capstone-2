# Sandwich Shop 🥪

## Project Description

Sandwich Shop is a Java console application that allows customers to create customized sandwich orders, add drinks and chips, view their order summary, and confirm or cancel their orders.

This project was created as my Java capstone project to practice object-oriented programming and apply the Java concepts I have learned.

## Project Development

Before writing the code, I started by creating a handwritten class design to plan how the application would be structured. My initial design included classes such as Order, Sandwich, Snacks, and Drinks.

As I began implementing the project, my design evolved. I introduced additional classes, including Toppings, Meat, Cheese, OtherTopping, and Sauces, to organize the different components of a sandwich.

I also used ArrayList to manage multiple sandwiches, drinks, chips, and toppings within an order.

The final implementation was different from my original design, but planning first helped me understand how the classes would work together.

![img_1.png](img_1.png)
![img_2.png](img_2.png)

## Features

- Create customized sandwiches.
- Choose bread type and sandwich size.
- Add different meats and cheeses.
- Add extra portions of meat and cheese.
- Choose additional toppings and sauces.
- Select whether the sandwich is toasted.
- Add drinks and chips to an order.
- View an order summary with individual prices and the total.
- Confirm or cancel an order.
- Save confirmed orders as text receipts in a receipts folder.

## Application Screens

### Home Screen
The starting menu where customers can create a new order or exit the application.

### Sandwich Customization
Customers can choose their bread, sandwich size, meats, cheeses, toppings, sauces, and extra portions.

### Drinks and Chips
Customers can add drinks and chips to their orders.

### Checkout
Displays the order summary, item prices, and total. Customers can confirm or cancel their orders.

### Receipt Generation
Confirmed orders are saved as text files inside the receipts folder.

## My Favorite Code 🩷

My favorite part of the code is the home screen. I enjoyed working on it because it was one of the easiest parts to start with. It gave me a simple starting point for building the rest of the application and helped me understand how to organize the menu options.

![img.png](img.png)

## Interesting Code

### Toppings Class
I used a parent `Toppings` class to store topping names and their prices. This allowed the different topping types, such as meat and cheese, to share common properties.

### Sandwich Class
I used `ArrayList` to store regular and extra toppings. This allows customers to add multiple toppings to one sandwich.

### Order Class
The `Order` class uses ArrayLists to keep track of sandwiches, drinks, and chips. It also contains the method responsible for calculating the order total.

### Receipt Generation
I used `FileWriter` to save confirmed orders into text files. I also used `LocalDateTime` and `DateTimeFormatter` to generate filenames based on the date and time.

## Technologies Used

- Java
- JDK 17
- IntelliJ IDEA
- Git and GitHub

## How to Run

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Make sure JDK 17 is configured.
4. Open `SandwichShop.java`.
5. Run the `main()` method.

## Author

Java Capstone Project