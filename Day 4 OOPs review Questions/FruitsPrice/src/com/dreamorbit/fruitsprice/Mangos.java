package com.dreamorbit.fruitsprice;

public class Mangos extends Fruits {
    double weight;

    public Mangos(double price, String color, double weight) {
        super(price, color);
        this.weight = weight;
    }

    @Override
    public double salesPrice() {
        if(color.equalsIgnoreCase("yellow") && weight >=
                800) {
            return super.salesPrice();
        }else{
            return super.salesPrice()+price*0.1;
        }
    }
}
