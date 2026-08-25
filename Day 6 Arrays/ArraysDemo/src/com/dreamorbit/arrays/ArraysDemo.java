package com.dreamorbit.arrays;

import java.util.Scanner;

public class ArraysDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        //Creating and Declaration of the Arrays
        int[] arr = new int[5];
        Object[] objects= new String[3];


        //Insertion of Array
        System.out.println("Enter the Elements in the array of size: "+arr.length);
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();

        }

        //Array Traversing
        System.out.print("[ ");
        for(int i: arr){
            System.out.print(i+", ");
        }
        System.out.print(" ]");
    }
}
