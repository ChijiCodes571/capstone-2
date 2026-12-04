package com.plurasight.capstone;

public class Chip {
    private String chipSize;

    public Chip(String chipSize){
        this.chipSize = chipSize;
    }

    public String getChipSize() {
        return chipSize;
    }


    public double getPrice(){
         return 1.50;
    }
}
