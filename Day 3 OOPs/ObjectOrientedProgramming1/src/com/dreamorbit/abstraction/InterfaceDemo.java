package com.dreamorbit.abstraction;

public class InterfaceDemo {
    public static void main(String[] args) {
        Apple apple = new Apple();
        apple.taste();
    }
}
interface Fruits{
    void taste();

}
class Apple implements Fruits{
    public void taste(){
        System.out.println("Sweet");
    }
}
