package session15;

import java.util.*;

public class CollectionsDemo {

    public static void main(String[] args) {
        listDemo();
        setDemo();
        hashSetDemo();
        mapDemo();
    }


    //List
    private static void listDemo(){
        System.out.println("List demo \n");

        List<Integer> numbers = initializeList();
        System.out.println("Numbers list: " + numbers);
        List<Integer> newNumbers= updateList(numbers, 5, 560);
        System.out.println("NewNumbers list: " + newNumbers);
        System.out.println("Is number 550 in list?: " + isElementPresent(newNumbers, 560));
    }

    private static List<Integer> initializeList(){
        List<Integer> list = new ArrayList<>();
        for(int i = 0; i < 10; i ++)
            list.add(i);
        return list;
    }

    private static List<Integer> updateList(List<Integer> numbers, int index, int value){
//        numbers.set(index, value);
//        return numbers;

        if(index<0 || index >= numbers.size()) {
            System.out.println("invalid index: " + index);
            return numbers;
        }

        //imutabilitate
        List<Integer> newList = new ArrayList<>(numbers);
        newList.set(index, value);
        return newList;
    }

    private static boolean isElementPresent(List<Integer> list, int value){
//        for (int i = 0; i <list.size(); i++)
//            if (list.get(i) == value) return true;
//        return false;

        return list.contains(value);

    }


    //Set demo
    private static void setDemo(){
        System.out.println("\n Set demo \n");

        zileleSaptamanaii();
    }

    private static void hashSetDemo(){
        Set<String> hashSet = new HashSet<>();
        hashSet.add("A");
        hashSet.add("B");
        hashSet.add("C");
        System.out.println("HashSet: " + hashSet);
        hashSet.add("A");
        hashSet.add("D");
        hashSet.remove("B");
        System.out.println("HashSet: " + hashSet);
    }

    private static void zileleSaptamanaii(){
        EnumSet<ZiuaSaptamanii> zile = EnumSet.range(
                ZiuaSaptamanii.LUNI,
                ZiuaSaptamanii.MIERCURI
        );

        System.out.println("EnumSet: " + zile);

        zile.add((ZiuaSaptamanii.JOI));
        zile.add(ZiuaSaptamanii.VINERI);
        System.out.println("EnumSet: " + zile);
    }

    enum ZiuaSaptamanii{
        LUNI, MARTI, MIERCURI, JOI, VINERI
    }


    //Map demo
    private static void mapDemo(){
        System.out.println("\n Map demo \n");

        Map<String, Integer> students = initializeMap();
        System.out.println("Students map: " + students);

        updateMap(students, "Lionel", 100);
        updateMap(students, "Marcus", 45);
        System.out.println("Students map adter update: " + students);

        System.out.println(students.get("Lionel"));
        System.out.println("Varsta lui Lionel este: " + getAge(students, "Lionel"));
        students.remove("Deivid");
        System.out.println("Studentii noi: " + students);

        for(Integer age : students.values()){
            System.out.println("varsta: " + age );
        }

    }

    private static Map<String, Integer> initializeMap(){
        Map<String, Integer> students = new HashMap<>();
        students.put("Lionel", 38);
        students.put("Marcus", 40);
        students.put("Deivid", 50);
        return students;
    }

    private static void updateMap(Map<String, Integer> map, String name, int age){
        map.put(name, age);
    }

    private static int getAge(Map<String, Integer> map, String key){
        return map.get(key);
    }

}
