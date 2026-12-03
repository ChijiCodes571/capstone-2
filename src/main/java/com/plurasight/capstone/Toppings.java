package com.plurasight.capstone;

public class Toppings {

    private String name;
    private double price4Inch;
    private double price8Inch;
    private double price12Inch;

    public Toppings(String name, double p4, double p8, double p12) {
        this.name = name;
        this.price4Inch = p4;
        this.price8Inch = p8;
        this.price12Inch = p12;
    }

    public String getName() {
        return name;
    }

    public double getPrice(int size){
        if(size == 4) return price4Inch;
        if (size == 8) return price8Inch;
        return price12Inch;
    }


}
