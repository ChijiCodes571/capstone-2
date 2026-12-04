package com.plurasight.capstone;

public class Toppings {

    private String toppingName;
    private double price4Inch;
    private double price8Inch;
    private double price12Inch;

    public Toppings(String toppingName, double price4Inch,
                    double price8Inch, double price12Inch) {

        this.toppingName = toppingName;
        this.price4Inch = price4Inch;
        this.price8Inch = price8Inch;
        this.price12Inch = price12Inch;
    }

    public String getToppingName() {
        return toppingName;
    }

    public double getPrice(int sandwichSize) {
        if (sandwichSize == 4) {
            return price4Inch;
        } else if (sandwichSize == 8) {
            return price8Inch;
        } else if (sandwichSize == 12) {
            return price12Inch;
        }

        return 0;
    }
}