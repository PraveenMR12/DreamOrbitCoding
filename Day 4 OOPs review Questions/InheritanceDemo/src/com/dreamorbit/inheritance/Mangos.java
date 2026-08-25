package com.dreamorbit.inheritance;

public class Mangos extends Fruits{
    double weight;

    public Mangos(String color, double price, double weight) {
        super(color, price);
        this.weight = weight;
    }

    @Override
    public double salePrice() {
        //if weight is greater than 800 and color is yellow than 20% discount
        if(weight>=800 && color.equalsIgnoreCase("yellow")){
            return price - price*0.2;

        //if weight is lesser than 800 than 10% discount
        }else{
            return price*0.9;
        }
    }
}
