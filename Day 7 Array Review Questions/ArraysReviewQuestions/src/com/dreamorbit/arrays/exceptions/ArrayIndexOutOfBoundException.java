package com.dreamorbit.arrays.exceptions;


public class ArrayIndexOutOfBoundException {
    public static void main(String[] args) {
        int[] arr =new int[5];

        for (int i = 0; i <= arr.length; i++) {
            arr[i] = i+1; //Throws arrayIndexOutOfBoundsException
        }
    }
}
