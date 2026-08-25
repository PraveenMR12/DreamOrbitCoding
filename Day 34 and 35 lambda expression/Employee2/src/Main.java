import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.*;

public class Main {
    public static void main(String[] args) {

        //Function
        Function<String, String> uCase = String::toUpperCase;
        Function<String, String> addingLastName= str-> str.concat(" Malavalli");
        Function<String, String> con = uCase.compose(addingLastName);
        System.out.println(con.apply("Praveen"));

        BiFunction<String, String, String> str = String::concat;
        System.out.println(str.apply("Prav", "een"));



        System.out.println("-------------------");

        System.out.println("Using Lambda expression:\t"+ operationUsingFunction((a, b)->a.toUpperCase()+" " + b.toUpperCase(), "Praveen", "Malavalli"));
        System.out.println("Using method reference:\t"+ operationUsingFunction(Integer::sum, 10, 20));


        String[] l = new String[10];
        System.out.println(Arrays.toString(l));

        Arrays.fill(l,"a");
        System.out.println(Arrays.toString(l));

        Arrays.setAll(l,e->e+") "+l[e]);
        System.out.println(Arrays.toString(l));

        System.out.println("-------------------");

        Function<String,String> f1 = uCase
                .andThen(s -> s.concat(" Malavalli"))
                .andThen(s -> s.split(" "))
                .andThen(s -> s[1].toUpperCase() + ", " + s[0]);
        System.out.println(f1.apply("Praveen"));

        Function<String,String> f2 = uCase
                .andThen(s -> s.concat(" Buchalka"))
                .andThen(s -> s.split(" "))
                .andThen(s -> String.join(", ", s))
                .andThen(String::length)
                .andThen(i->Integer.toString(i));
        System.out.println(f2.apply("name"));

        //Consumer
        ArrayList<Integer> l1 = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9));
        l1.forEach(System.out::print);
        var coords = Arrays.asList(
                new double[]{47.2160, -95.2348},
                new double[]{29.1566, -89.2495},
                new double[]{35.1556, -90.0659});
        coords.forEach(e -> processPoint(e[0], e[1],
                (lat, lng) ->
                        System.out.printf("[lat:%.3f lon:%.2f]%n", lat, lng)));
        coords.forEach(e -> System.out.printf("[e[0]:%.3f e[1]:%.2f]%n", e[0], e[1]));

        String[] names = {"Ann", "Bob", "Carol", "David", "Ed", "Fred"};
        Consumer<String> s0 = s -> System.out.print(s.charAt(0));
        Consumer<String> s1 = System.out::println;
        Arrays.asList(names).forEach(s0
                .andThen(s-> System.out.print(" - "))
                .andThen(s1));



        //Predicate
        l1.removeIf(i -> i%2==0);
        l1.forEach(System.out::print);
        ArrayList<String> list = new ArrayList<>(Arrays.asList( "alpha", "bravo", "charlie", "delta"));
        list.replaceAll(e -> e.charAt(0) + " - " + e.toUpperCase());
        list.forEach(e-> System.out.print(e+" "));

        Predicate<String> p1 = s -> s.equals("TIM");
        Predicate<String> p2 = s -> s.equalsIgnoreCase("Tim");
        Predicate<String> p3 = s -> s.startsWith("T");
        Predicate<String> p4 = s -> s.endsWith("e");

        String name = "Praveen";
        Predicate<String> combined1 = p1.or(p2);
        System.out.println("\ncombined1 = " + combined1.test(name));

        Predicate<String> combined2 = p3.and(p4);
        System.out.println("combined2 = " + combined2.test(name));

        Predicate<String> combined3 = p3.and(p4).negate();
        System.out.println("combined3 = " + combined3.test(name));

        //supplier
        String[] randomList = randomlySelectedValues(15, names,
                () -> new Random().nextInt(names.length));
        System.out.println(Arrays.toString(randomList));

    }


    public static <T> T operationUsingFunction(BinaryOperator<T> function, T a, T b){
        return function.apply(a,b);
    }

    public static <T> void processPoint(T t1, T t2, BiConsumer<T,T> consumer) {
        consumer.accept(t1, t2);
    }
    public static String[] randomlySelectedValues(int count, String[] values, Supplier<Integer> s) {

        String[] selectedValues = new String[count];
        for (int i = 0; i < count; i++) {
            selectedValues[i] = values[s.get()];
        }
        return selectedValues;
    }
}