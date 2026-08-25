package com.dreamorbit.arrays.exceptions;

public class NegativeArraySizeException {
    public static void main(String[] args) {
        //array declaration
        int[] arr;

        //Array Creation
        arr = new int[1];

        //Array Insertion
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i+5;
        }

        String str = "abcde";
        System.out.println(str.charAt(1));
    }
}
