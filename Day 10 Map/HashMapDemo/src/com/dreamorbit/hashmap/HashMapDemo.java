package com.dreamorbit.hashmap;

import java.util.*;

public class HashMapDemo {
    public static void main(String[] args) {
        Map<Integer, String> hashMap = new HashMap<>();
        hashMap.put(1, "one");
        hashMap.putIfAbsent(8,"eight");
        Map<Integer, String> anotherMap = new HashMap<>(Map.of(2,"two", 3, "three", 4, "four", 5, "five", 6, "six"));
        hashMap.putAll(anotherMap);
        hashMap.putIfAbsent(18,"eight");
        hashMap.put(9, "nine");
        System.out.println(hashMap);

        System.out.println("Using get methods:");
        System.out.println(hashMap.get(3));
        System.out.println(hashMap.getOrDefault(7,"Five"));
        System.out.println(hashMap);

        System.out.println("HashMap contains methods: ");
        System.out.println(hashMap.containsKey(8));
        System.out.println(hashMap.containsValue("three"));

        System.out.println("HashMap remove methods: ");
        hashMap.remove(6);
        System.out.println(hashMap.remove(9, "seven"));


        System.out.println("HashMap replace methods: ");
        hashMap.replace(3,"Three");
        hashMap.replace(4, "Four", "five");
        System.out.println(hashMap);

        hashMap.replaceAll((K,V)->V.toUpperCase());
        System.out.println(hashMap);

        hashMap.compute(5, (k,v)-> v.toLowerCase()+ " updated");
        System.out.println("HashMap compute methods: ");
        System.out.println(hashMap);

        hashMap.computeIfAbsent(6,v->"six");
        hashMap.computeIfPresent(5, (k,v)->"five");
        System.out.println(hashMap);

        System.out.println("For Each method");
        hashMap.forEach((k,v)-> System.out.println("key= "+k+" value= "+v));

        System.out.println("Printing all the key using keySet");
        for(int i : hashMap.keySet()){
            System.out.println(i);
        }
        System.out.println("Printing all the values using values()");
        for(String i : hashMap.values()){
            System.out.println(i);
        }
        System.out.println("Printing all the entry using EntrySet()");
        for( Map.Entry<Integer, String> entry : hashMap.entrySet()){
            System.out.println(entry);
        }

        System.out.println("Clearing the HashMap");
        hashMap.clear();
        System.out.println(hashMap);


    }
}
