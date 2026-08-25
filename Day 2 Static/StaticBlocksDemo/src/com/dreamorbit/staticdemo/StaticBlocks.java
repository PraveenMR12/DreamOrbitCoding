package com.dreamorbit.staticdemo;

public class StaticBlocks {
    private int nonStaticVariable = 12;
    private static int staticVariable = 20;
    static{
        System.out.println("Static Block 1");
        System.out.println("We can access the static variable in static block :"+ staticVariable);
        System.out.println("We cannot access the non Static variable in static block");
//        nonStaticVariable = 20;    //Uncommenting will give error
    }

    public static void main(String[] args) {
        System.out.println("main Block");

    }

    static{
        System.out.println("Static Block 2");
    }
}
