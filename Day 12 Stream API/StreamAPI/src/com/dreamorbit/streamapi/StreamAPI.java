package com.dreamorbit.streamapi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamAPI {
    public static void main(String[] args) {

        ArrayList<Object> list = new ArrayList<>(Arrays.asList('a','b','c','d',1,2,3,4,5,6,2,3,1,7,8));

        System.out.println("Using Stream counting the size of the list");
        System.out.println(list.stream().distinct().count());

        System.out.println("Using filter and map in stream");
        List<Character> charList = list.stream()
                .filter(element -> element instanceof Character)
                .map(character-> ((Character) character))
                .collect(Collectors.toList());
        System.out.println(charList);

        System.out.println("Using anyMatch and allMatch in stream gives boolean output");
        boolean anyMatch = list.stream().anyMatch(e->e.equals('a'));
        System.out.println(anyMatch);
        System.out.println(list.stream()
                .allMatch(e->e.equals(1)));
        System.out.println(list.stream()
                .noneMatch(e->e.equals(1)));


        List<String> words = Arrays.asList("apple", "banana", "orange");

        System.out.println("Using collect to convert Stream into Collection");
        List<Boolean> wordLengths = words.stream()
                .map(e->e.startsWith("o"))
                .collect(Collectors.toList());
        System.out.println(wordLengths);

        System.out.println("Using dropWhile in Stream it drops the elements in the stream until the condition true");
        List<Object> remainingList = list.stream()
                .dropWhile(e -> e instanceof Character)
                .collect(Collectors.toList());
        System.out.println(remainingList);

        System.out.println("Using findAny() and findFirst() in Stream");
        System.out.println(words.stream()
                .filter(e-> e.startsWith("o"))
                .findAny());
        System.out.println(list.stream()
                .findFirst());


        System.out.println("Using limit() in the stream it limits the elements");
        System.out.println(list.stream()
                .limit(5)
                .collect(Collectors.toList()));

        System.out.println("Creating the stream using iterate() and limit()");
        List<Integer> integerList = Stream.iterate(1,e->e+1)
                .limit(50)
                .collect(Collectors.toList());
        System.out.println(integerList);

        System.out.println("Printing parallelStream using forEach() method");
        integerList.parallelStream()
                .forEach(e->System.out.print(e+" "));
        System.out.println("Printing parallelStream using forEachOrdered() method");
        integerList.parallelStream()
                .forEachOrdered(e->System.out.print(e+" "));

        System.out.println("Using max() and min() in stream()");
        System.out.println(integerList.stream()
                .max(Integer::compareTo));

        System.out.println(integerList.stream()
                .min(Integer::compareTo));

        System.out.println("Using sorted() in Stream");
        System.out.println(Arrays.toString(integerList.stream()
                .sorted((a, b) -> Integer.compare(b,a)).toArray()));


        System.out.println("Printing the sum of all elements using reduce() in stream");
        System.out.println(integerList.stream()
                .reduce(Integer::sum)
                .orElse(0));

        System.out.println("Using flatMap() in Stream");
        ArrayList<List<Integer>> nestedList = new ArrayList<>(Arrays.asList(Arrays.asList(1,2,3,4),Arrays.asList(5,6,7,8),Arrays.asList(9,10,11,12)));
        System.out.println("Before using flatMap() :\n"+nestedList);
        System.out.println(Arrays.toString(nestedList.stream()
                .flatMap(List::stream)
                .toArray()));
    }
}
