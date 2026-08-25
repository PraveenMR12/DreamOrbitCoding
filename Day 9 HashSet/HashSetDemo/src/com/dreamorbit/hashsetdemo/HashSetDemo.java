package com.dreamorbit.hashsetdemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class HashSetDemo {
    public static void main(String[] args) {

        HashSet<Integer> set = new HashSet<>(Arrays.asList(4,5,62,14,8,12,15,20,30,32));
        set.add(2);
        System.out.println(set);
        Object duplicateSet = set.clone();

        System.out.println("Comparing using equals: "+set.equals(duplicateSet));

        //if we add the duplicate to the hashset they are ignored
        set.addAll(new ArrayList<>(Arrays.asList(2,20,18,12,19,30)));
        System.out.println("Duplicates are ignored from the list [2, 20, 18, 12, 19, 30] only non-existing will be added: \n"+set);

        System.out.println("Using for each");
        set.forEach(System.out::println);
    }
}
