package com.dreamorbit.exceptionhandlingdemo.custom_exception;

import java.util.Scanner;

public class  CustomExceptionDemo {
    public static void main(String[] args) {
        System.out.println("Voter ID App");
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        try{
            if (age < 18) {
                throw new YoungerAgeException("You are Younger come back when you became 18");
            }
        }catch (YoungerAgeException ye){
            System.out.println(ye.getMessage());
        }
    }
}
class YoungerAgeException extends Exception{
    public YoungerAgeException(String message) {
        super(message);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
