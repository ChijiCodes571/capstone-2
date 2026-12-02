package com.plurasight.capstone;

public class Sandwich {

        private String breadType;
        private int sandwichSize;
        private String categoryTop;
        private String toppingType;
        private boolean isToasted;

        public Sandwich (String breadType,int sandwichSize, String categoryTop, String toppingType, boolean isToasted ){
                this.breadType = breadType;
                this.sandwichSize =sandwichSize;
                this. categoryTop = categoryTop;
                this.toppingType = toppingType;
                this.isToasted = isToasted;

        }

        public String getBreadType() {
                return breadType;
        }

        public void setBreadType(String breadType) {
                this.breadType = breadType;
        }

        public int getSandwichSize() {
                return sandwichSize;
        }

        public void setSandwichSize(int sandwichSize) {
                this.sandwichSize = sandwichSize;
        }

        public String getCategoryTop() {
                return categoryTop;
        }

        public void setCategoryTop(String categoryTop) {
                this.categoryTop = categoryTop;
        }

        public String getToppingType() {
                return toppingType;
        }

        public void setToppingType(String toppingType) {
                this.toppingType = toppingType;
        }

        public boolean isToasted() {
                return isToasted;
        }

        public void setToasted(boolean toasted) {
                isToasted = toasted;
        }
}
