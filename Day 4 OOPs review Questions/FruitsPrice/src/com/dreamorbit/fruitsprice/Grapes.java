package com.dreamorbit.fruitsprice;

public class Grapes extends Fruits{
    double weight;

    public Grapes(double price, double weight) {
        super(price);
        this.weight = weight;
    }

    @Override
    public double salesPrice() {
        if(weight >= 800) {
            return super.salesPrice() - price*0.1;
        }else{
            return super.salesPrice();
        }
    }
}
