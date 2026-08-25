package com.dreamorbit.abstraction;

public class InterfaceDemo {
    public static void main(String[] args) {
        Apple apple = new Apple();
        apple.taste();
    }
}
interface Fruits{
    String color = "green";
    void taste();
    default void defaultMethod(){
        String color = "white";
    }

    private void privateMethod(){
        String color = "Yellow";
    }

    public static void staticMethod(){
        String color = "black";
    }

}
class Apple implements Fruits{
    public void taste(){
        System.out.println("Sweet");
    }
}
