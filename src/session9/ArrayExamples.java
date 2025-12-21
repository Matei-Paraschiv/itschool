package session9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class ArrayExamples {
    public static void main(String[] args) {

        //arrayExample1();
        //arrayExample2();
        //arrayListExample1();
        //linkedListExample();
        comparatii();

    }

    public static void arrayExample1() {
        //    [] pentru a indica ca e string, nu pt altceva
        String[] friends = {"Marcel", "Marcela", "Maria", "Marius"};

        System.out.println("primul prieten: " + friends[2]);
        System.out.println("cati prieteni am?: " + friends.length);

        friends[2] = "Andrei";
        System.out.println("cine e noul prieten?: " + friends[2]);
        System.out.println("toti prietenii: " + Arrays.toString(friends));

    }

    public static void arrayExample2() {
        int[] numbers = {12, 3, 5, 1231, 2503};
        System.out.println(Arrays.toString(numbers));
        System.out.println(numbers.length);

        Arrays.sort(numbers);
        System.out.println(Arrays.toString(numbers));
        System.out.println(Arrays.binarySearch(numbers, 12));

        int[] numbers2 = Arrays.copyOfRange(numbers, 2, 5);
        System.out.println(Arrays.toString(numbers2));

    }

    public static void arrayListExample1() {

        List<String> friends = new ArrayList<>(Arrays.asList("Marcel", "Ionel", "Neymar"));

        //alta metoda de creare List
        //ArrayList<String> friends2 = new ArrayList<>();

        System.out.println("the prince: " + friends.get(2));
        System.out.println("cati prieteni avem?: " + friends.size());
        friends.add(1, "Messi the goat");
        friends.addFirst("Marius");
        System.out.println(friends);
        friends.set(2, "Messi");
        System.out.println(friends);
        friends.clear();
    }

    public static void linkedListExample() {

        List<String> linked = new LinkedList<>();
        linked.add("Marcel");
        linked.add("Maradona");
        linked.add("Hagi");

        System.out.println(linked.get(2));
        linked.add(1, "Analena");
        System.out.println(linked);
        linked.remove(0);
        System.out.println(linked);
    }

    public static void comparatii() {
        int size = 50000;
        List<String> arrayList = new ArrayList<>();
        List<String> linkedList = new LinkedList<>();

        for (int i = 0; i <= size; i++) {
            String value = String.valueOf(i);
            arrayList.add(value);
            linkedList.add(value);
        }

        long start = System.currentTimeMillis();
        for (int i = 0; i <= size; i++) {
            arrayList.get(size / 2);
        }
        long stop = System.currentTimeMillis() - start;

        long startLinked = System.currentTimeMillis();
        for (int i = 0; i <= size; i++) {
            linkedList.get(size / 2);
        }
        long stopLinked = System.currentTimeMillis() - startLinked;

        System.out.println(stop);
        System.out.println(stopLinked);

        start = System.currentTimeMillis();
        for(int i =0;i<=size;i++)
        {
            linkedList.add(0,"x");
        }
        stop = System.currentTimeMillis() - start;

        startLinked = System.currentTimeMillis();
        for(int i =0;i<=size;i++)
        {
            linkedList.add(0, "y");
        }
        stopLinked = System.currentTimeMillis()-startLinked;

        System.out.println(stop);
        System.out.println(stopLinked);

    }
}
