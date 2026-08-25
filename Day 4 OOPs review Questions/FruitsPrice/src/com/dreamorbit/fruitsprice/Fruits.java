package com.dreamorbit.fruitsprice;

public class Fruits {
    double price;
    String color;

    public Fruits(double price) {
        this.price = price;
    }

    public Fruits(double price, String color) {
        this.price = price;
        this.color = color;
    }

    public double salesPrice(){
        return price - price*0.2;
    }
}
