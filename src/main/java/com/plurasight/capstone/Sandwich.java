package com.plurasight.capstone;

import java.util.ArrayList;

public class Sandwich {

        private String breadType;
        private int sandwichSize;
        private boolean isToasted;
        private ArrayList<Toppings>toppings;

        public Sandwich (String breadType,int sandwichSize, boolean isToasted,Toppings toppings ){
                this.breadType = breadType;
                this.sandwichSize =sandwichSize;
                this.isToasted = isToasted;
                this.toppings = new ArrayList<>();

        }

        public String getBreadType() {
                return breadType;
        }

        public int getSandwichSize() {
                return sandwichSize;
        }

        public ArrayList<Toppings> getToppings() {
                return toppings;
        }

        public boolean isToasted() {
                return isToasted;
        }

        public double getPrice() {
                double  total = 0;

                if (sandwichSize == 4) {
                        total += 5.50;
                }
                else if (sandwichSize == 8) {
                        total += 7.00;
                }
                else if (sandwichSize == 12){
                        total += 8.50;
                }

                for (Toppings t : toppings) {
                        total += t.getPrice(sandwichSize);
                }

                if (isToasted) {
                        total += 0.50;
                }

                return total;
        }
}
