package com.dreamorbit.employeedemo;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeDemo {
    public static void main(String[] args) {
        HashMap<Integer, Employee> employees = new HashMap<>();

        Employee emp1 = new Employee(1,"c","an@gmail.com",1111);
        employees.put(emp1.getId(), emp1);

        Employee emp2 = new Employee(2,"h","f@gmail.com",2222);
        employees.put(emp2.getId(), emp2);

        Employee emp3 = new Employee(3,"a","d@gmail.com",3333);
        employees.put(emp3.getId(), emp3);

        Employee emp4 = new Employee(4,"p","k@gmail.com",4444);
        employees.put(emp4.getId(), emp4);

        Employee emp5 = new Employee(5,"g","s@gmail.com",5555);
        employees.put(emp5.getId(), emp5);

        Employee emp6 = new Employee(6,"l","n@gmail.com",6666);
        employees.put(emp6.getId(), emp6);

        Employee emp7 = new Employee(7,"o","t@gmail.com",7777);
        employees.put(emp7.getId(), emp7);

        Employee emp8 = new Employee(8,"i","h@gmail.com",8888);
        employees.put(emp8.getId(), emp8);

        List<Map.Entry<Integer, Employee>> hashMapArrayList = new ArrayList<>(employees.entrySet());

        sortingUsingComparable(hashMapArrayList);
        sortingUsingComparator(hashMapArrayList);
        sortingUsingLambda(hashMapArrayList);
        sortingUsingStream(hashMapArrayList);
    }

    private static void sortingUsingComparable(List<Map.Entry<Integer, Employee>> hashMapArrayList) {
        hashMapArrayList.sort(Map.Entry.comparingByValue());
        hashMapArrayList.forEach(System.out::println);
        System.out.println();
    }

    private static void sortingUsingComparator(List<Map.Entry<Integer, Employee>> hashMapArrayList) {
        hashMapArrayList.sort(new EmployeeComparator());
        hashMapArrayList.forEach(System.out::println);
        System.out.println();
    }

    private static void sortingUsingLambda(List<Map.Entry<Integer, Employee>> hashMapArrayList) {
        Comparator<Map.Entry<Integer, Employee>> entryComparator = (entry1, entry2) -> entry2.getValue().getEmail().compareTo(entry1.getValue().getEmail());
        hashMapArrayList.sort(entryComparator);
        hashMapArrayList.forEach(System.out::println);
        System.out.println();
    }

    private static void sortingUsingStream(List<Map.Entry<Integer, Employee>> hashMapArrayList) {
        List<?> sortedList = hashMapArrayList.stream().sorted((a,b)-> Long.compare(a.getValue().getNumber(), b.getValue().getNumber())).collect(Collectors.toList());
        sortedList.forEach(System.out::println);
        System.out.println();
    }
}
