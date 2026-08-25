package com.dreamorbit.arrays.tasks;

import java.util.Scanner;

public class FindTheLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];

        System.out.println("Enter the array elements of size: "+arr.length);
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int largestValue = findLargest(arr);
        System.out.println("Largest value in Array = "+largestValue);
    }

    private static int findLargest(int[] arr) {
        int largest = 0;
        for(int i : arr){
            if(largest<i){
                largest=i;
            }

        }
        return largest;
    }

}
