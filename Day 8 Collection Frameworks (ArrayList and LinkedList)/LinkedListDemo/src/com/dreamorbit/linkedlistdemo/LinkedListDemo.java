package com.dreamorbit.linkedlistdemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(2);
        list.add(5);
        list.add(3);
        list.add(7);
        list.addFirst(8);
        list.add(2,8);
        list.add(3,6);
        list.add(1,4);
        list.add(6,6);

        LinkedList<Integer> demoList = new LinkedList<>(Arrays.asList(12, 20, 32, 2, 5, 8));
        list.addAll(demoList);

        System.out.println("Original list: \n"+list);

        //removing from list
        list.remove(3);
        list.removeAll(new LinkedList<>(Arrays.asList(2, 5, 8)));
        System.out.println("After removing from Original list: \n"+list);

        list.addFirst(4);
        //setting the value
        list.set(2,8);
        System.out.println("After setting in the LinkedList:\n"+list);

        System.out.println("printing head of the element: "+list.element());

        //Using offer
        list.offerFirst(2);
        list.offer(2);

        //Using Peek : Stack method (Push and Pop)
        System.out.println("getting first element: "+list.peek());

        list.offerFirst(2);
        System.out.println("after adding using offer: "+list);

        //using poll
        System.out.println(list.poll());
        System.out.println("Using poll: "+ list);

//        Stack method (Push and Pop)
        list.pop();
        System.out.println("After POP:\n"+list);
        list.push(10);
        System.out.println("After PUSH:\n"+list);

        System.out.println("Retain the value which are present in main list and retain list \n" +list.retainAll(new ArrayList<>(Arrays.asList(12,5,20,9,32,11,0,1))));

        System.out.println(list);

        list.clear();
        System.out.println("After clearing list\n"+list);

    }
}
