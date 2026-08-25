package com.dreamorbit.arrays.tasks;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayReverse {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int[] arr = new int[10];

        //Inserting into array
        System.out.println("Enter the array elements of size: "+arr.length);
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();

        }
        System.out.println("Original Array : "+ Arrays.toString(arr));
        System.out.println("Reversed Array : "+ Arrays.toString(arrayReverse(arr)));
    }

    private static int[] arrayReverse(int[] arr) {
        int reversedArray[] = new int[arr.length];
        for (int i = arr.length-1; i >= 0; i--) {
            reversedArray[reversedArray.length - i -1] = arr[i];
        }
        return reversedArray;
    }
}
