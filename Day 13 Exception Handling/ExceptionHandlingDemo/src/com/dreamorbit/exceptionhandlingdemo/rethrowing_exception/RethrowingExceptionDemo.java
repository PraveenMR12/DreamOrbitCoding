package com.dreamorbit.exceptionhandlingdemo.rethrowing_exception;

import java.util.Scanner;

public class RethrowingExceptionDemo {
    public static void main(String[] args) {
        System.out.println("Voter ID App");
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        try {
            checkForAge(age);
        } catch (YoungerAgeException e) {
            System.out.println("Handled rethrowed exception");
        }
    }

    static void checkForAge(int age) throws YoungerAgeException{
        try{
            if (age < 18) {
                throw new YoungerAgeException("You are Younger come back when you became 18");
            }
        }catch (YoungerAgeException ye){
            System.out.println("Handling in separate method");
            throw ye;
        }
    }
}
class YoungerAgeException extends Exception{
    public YoungerAgeException(String message) {
        super(message);
    }
}


