package com.dreamorbit.polymorphism;


public class PolymorphismDemo {
    public static void main(String[] args) {
        Vehicles vehicles;

        vehicles = new Car();
        callMethods(vehicles);

        vehicles = new Bike();
        callMethods(vehicles);

        vehicles = null;
    }
    private static void callMethods(Vehicles vehicles){
        vehicles.start();
        vehicles.run();
        vehicles.fuel();
        if(vehicles instanceof Car){
            Car car = (Car) vehicles;
            car.openingDoor();
        }else if (vehicles instanceof Bike){
            Bike bike = (Bike) vehicles;
            bike.weeling();
        }

    }

}
class Vehicles{
    public void start(){
        System.out.println("started");

    }
    public void run(){
        System.out.println("running");

    }
    public void fuel(){
        System.out.println("fuel is filling");
    }

}
class Car extends Vehicles{

    @Override
    public void fuel() {
        System.out.println("Diesel is filling");
    }

    public void openingDoor(){
        System.out.println("Car door opening");
    }

}
class Bike extends Vehicles{

    @Override
    public void fuel() {
        System.out.println("Petrol is filling");
    }

    public void weeling(){
        System.out.println("Weeling in a bike");
    }
}