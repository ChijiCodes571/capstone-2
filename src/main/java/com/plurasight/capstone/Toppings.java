package com.plurasight.capstone;

public class Toppings {

    private String toppingName;
    private double price4Inch;
    private double price8Inch;
    private double price12Inch;
    private double extraPrice4Inch;
    private double extraPrice8Inch;
    private double extraPrice12Inch;

    public Toppings(String toppingName, double price4Inch,
                    double price8Inch, double price12Inch,double extraPrice4Inch,double extraPrice8Inch, double extraPrice12Inch ) {

        this.toppingName = toppingName;
        this.price4Inch = price4Inch;
        this.price8Inch = price8Inch;
        this.price12Inch = price12Inch;
        this.extraPrice4Inch = extraPrice4Inch;
        this.extraPrice8Inch = extraPrice8Inch;
        this.extraPrice12Inch = extraPrice12Inch;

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

    public double getExtraPrice(int sandwichSize){
        if (sandwichSize == 4) {
            return extraPrice4Inch;
        } else if (sandwichSize == 8) {
            return extraPrice8Inch;
        } else if (sandwichSize == 12) {
            return extraPrice12Inch;
        }

        return 0;

    }
}