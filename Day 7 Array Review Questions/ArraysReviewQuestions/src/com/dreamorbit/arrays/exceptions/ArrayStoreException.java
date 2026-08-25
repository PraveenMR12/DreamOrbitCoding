package com.dreamorbit.arrays.exceptions;

import java.util.Arrays;

public class ArrayStoreException {

    public static void main(String[] args) {
        Object[] objects = new String[5];
        objects[1] = 3;//Throws ArrayStoreException
    }
}
