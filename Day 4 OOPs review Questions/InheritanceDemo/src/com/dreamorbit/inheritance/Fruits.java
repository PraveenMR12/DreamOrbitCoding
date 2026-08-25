package com.dreamorbit.inheritance;

public class Fruits {
    String color;
    double price;

    public Fruits(double price) {
        this.price = price;
    }

    public Fruits(String color, double price) {
        this.color = color;
        this.price = price;
    }

    public double salePrice(){
        //if weight is greater than 800 than 20% from actual price
        return price-(price*20)/100;
    }
}