package com.dreamorbit.arrays.tasks;

import java.util.Scanner;

public class FindTheSmallest {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int[] arr = new int[10];

        System.out.println("Enter the array elements of size: "+arr.length);
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("smallest value in the array is :"+smallestValue(arr));
        sc.close();
    }

    private static int smallestValue(int[] arr) {
        int smallest = Integer.MAX_VALUE;
        for(int i: arr){
            if(smallest>i){
                smallest = i;
            }
        }
        return smallest;
    }
}
