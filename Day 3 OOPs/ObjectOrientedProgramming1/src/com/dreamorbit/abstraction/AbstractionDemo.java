package com.dreamorbit.abstraction;


public class AbstractionDemo {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();
        car.run();
    }
}
abstract class Vehicle{
    public abstract void run();
    public void start(){
        System.out.println("Vehicle started");
    }

}
class Car extends Vehicle{

    @Override
    public void run() {
        System.out.println("Car is Running");
    }
}