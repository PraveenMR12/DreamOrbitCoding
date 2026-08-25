package com.dreamorbit.arrays.array2D;

import java.util.Arrays;
import java.util.Scanner;

public class Array2DDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Array Creation and Declaration
        int[][] arr = new int[3][2];

        //Array Insertion
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter the elements in the array of row "+i+" of size: "+arr[i].length);
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        //array Traversing
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.println("Element in the arr["+i+"]["+j+"] th position is: "+arr[i][j]);
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Array[" + i + "]: " + Arrays.toString(arr[i]));
        }
    }
}
