package com.dreamorbit.inheritance;

public class Grapes extends Fruits{
    double weight;

    public Grapes(double price, double weight) {
        super(price);
        this.weight = weight;
    }

    @Override
    public double salePrice() {
        //if weight is greater than 800 than 20% from actual price
        double afterDiscount = super.salePrice();
        if (weight>=800){
            return price*0.8;

        }else{
        //if weight is lesser than 800 than 10% discount
            return (price*0.9);
        }
    }
}
