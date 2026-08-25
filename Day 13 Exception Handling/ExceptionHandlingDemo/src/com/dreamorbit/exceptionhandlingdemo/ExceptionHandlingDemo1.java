package com.dreamorbit.exceptionhandlingdemo;

import java.sql.SQLOutput;
import java.util.Scanner;

public class ExceptionHandlingDemo1 {
    public static void main(String[] args) {
        System.out.println("Calculator App");
        System.out.println("Enter the 2 numbers");
        Scanner sc = new Scanner(System.in);
        try {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int div = a / b;
            System.out.println("Dividing " + a + " + " + b + " = " + div);
        } catch (ArithmeticException ae) {
            ae.printStackTrace();
            System.out.println("Denominator cannot be 0");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Give right input");
        }
    }
}
