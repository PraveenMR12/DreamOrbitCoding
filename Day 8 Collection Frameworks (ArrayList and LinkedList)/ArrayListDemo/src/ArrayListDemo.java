import java.util.*;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1,5,3,8,6,7,3,4,0,2,9,20,12,11,32));

        //adding to the end of the arraylist
        list.add(2);

        list.replaceAll(a->a*2);
        System.out.println(list);
        //setting the value in particular index
        list.set(7,3);
        list.set(10,3);
        list.set(9, 15);
        list.add(5,10);
        System.out.println(list);
        System.out.println(list.size());


        //removing from list
        list.remove(9);
        list.remove((Integer) 3);
        list.removeIf(a->(a<2));
        System.out.println("After removing :\n"+list);

        //getting the value on particular index
        System.out.println(list.get(8));

        ArrayList<Integer> demoList = new ArrayList<>(Arrays.asList(21, 22, 43, 23, 30));

        System.out.println("New List \n" +demoList);


        //Adding the list to the ArrayList
        list.addAll(5,demoList);

        System.out.println("After adding the new List \n"+list);

        //Creating shallow copy of list
        Object list2 = list.clone();
        System.out.println("Creating shallow copy using clone()\n"+list2);

        //Checking the object or sub-list is in the list
        System.out.println("Using contains(): "+list.contains(32));
        System.out.println("Using containsAll(): "+list.containsAll(demoList));

        //Finding the index of the object
        System.out.println("Using the indexOf(): "+list.indexOf(3));
        System.out.println("Using the lastIndexOf(): "+list.lastIndexOf(3));

        //after using replaceAll
        list.replaceAll(a->(a==3)?100:a);
        System.out.println("After using replaceAll()\n"+list);

        //using forEach
        list.forEach(s-> { int i = list.indexOf(s);
                            System.out.println(i+1+"= "+s);
                            }
                        );
        //using method reference in for each
        list.forEach(System.out::println);

        //using listIterator iterating through the arrayList
        ListIterator<Integer> listIterator = list.listIterator();
        System.out.println("using ListIterator: ");
        while (listIterator.hasNext()){
            System.out.println(listIterator.next());
        }

        //Using Sublist method
        System.out.println("Printing Sublist: "+list.subList(3,7));


        //sorting the list
        list.sort(Comparator.naturalOrder());
        System.out.println("After sorting \n"+list);

        //sorting the list in reverse order
        list.sort(Comparator.reverseOrder());
        System.out.println("After sorting in reverse order\n"+list);



        //Remove all from the list
        list.clear();
        System.out.println("After clearing the list \n"+list);

    }
}
