package com.plurasight.capstone;

public class Drink {
    private String drinkSize;

    public Drink(String drinkSize){
        this.drinkSize = drinkSize;
    }

    public String getDrinkSize() {
        return drinkSize;
    }

    public void setDrinkSize(String drinkSize) {
        this.drinkSize = drinkSize;
    }

    public double getPrice(){
        if(drinkSize.equals("Small")){
            return 2.00;
        }
        else if (drinkSize.equals ("Meduim")) {
            return 2.50;
        }
        else{
            return 3.00; // this for large
        }
    }
}
