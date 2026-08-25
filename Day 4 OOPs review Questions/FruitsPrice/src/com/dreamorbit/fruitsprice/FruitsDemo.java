package com.dreamorbit.fruitsprice;

import java.util.Scanner;

public class FruitsDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Fruit Shop");
        System.out.println("Enter the Fruit: 1)Grape  2)Mango");
        int fruit = sc.nextInt();
        if(fruit ==1){
            System.out.println("Enter the price of Grapes");
            double price = sc.nextDouble();
            System.out.println("Enter the weight of Grapes");
            double weight = sc.nextDouble();
            grapeFruit(price, weight);
        }else{
            System.out.println("Enter the price of Mango");
            double price = sc.nextDouble();
            System.out.println("Enter the weight of Mango");
            double weight = sc.nextDouble();
            System.out.println("Enter the color of Mango");
            String color  = sc.next();
            mangoFruit(price, weight, color);
        }
    }

    private static void grapeFruit(double price, double weight) {
        Fruits fruits = new Grapes(price, weight);
        System.out.println(fruits.salesPrice());
    }

    private static void mangoFruit(double price, double weight, String color) {
        Fruits fruits = new Mangos(price,color, weight);
        System.out.println(fruits.salesPrice());
    }
}
