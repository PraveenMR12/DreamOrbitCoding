package com.dreamorbit.objectsandclass;

//blueprint for Employee object
public class Employee {
    //states
    int id = 12;
    String name = "Praveen";

    //Behaviors
    public void doWork(){
        System.out.println("Doing Work");
    }

    public void haveLunch(){
        System.out.println("Eating Food");
    }
}
