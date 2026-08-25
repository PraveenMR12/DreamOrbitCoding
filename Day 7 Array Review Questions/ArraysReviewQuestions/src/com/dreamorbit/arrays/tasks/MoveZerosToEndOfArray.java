package com.dreamorbit.arrays.tasks;

import com.sun.source.tree.ArrayAccessTree;

import java.util.Arrays;

public class MoveZerosToEndOfArray {
    public static void main(String[] args) {
        int[] arr = {1, 0, 2, 0, 3, 0, 4, 0};

       int[] resultedArr = moveZerosToEnd(arr);
        System.out.println("array before moving zeros: " + Arrays.toString(arr));
        System.out.println("array after moving zeros: " + Arrays.toString(resultedArr));
    }

    private static int[] moveZerosToEnd(int[] arr) {
        int[] resultedArr = new int[arr.length];
        int count = 0;
        for (int i : arr){
            if(i != 0){
                resultedArr[count] = i;
                count++;
            }
        }
        return resultedArr;
    }
}

