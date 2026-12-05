/*
ArrayList, HashSet, HashMap are part of Collection Framework and are used to store data dynamically.
 */

import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;

public class Main {

    public static void main(String[] args) {

        /*
        ArrayLists allow for multiple entry of the same value and store in order of insert.
         */
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Apple");

        System.out.println(fruits);
        System.out.println(fruits.get(0)); // ArrayList allows  access via index

        fruits.remove("Banana"); // Items can be removed via value.
        System.out.println("After removing Banana: " + fruits);

        /*
        HashSets do not allow duplicates, the insert-order is not guaranteed and items cannot be accessed via index.
         */
        HashSet<String> fruitSet = new HashSet<>();
        fruitSet.add("Apple");
        fruitSet.add("Banana");
        fruitSet.add("Mango");
        fruitSet.add("Apple"); // HashSet does not allow duplicates therefore this insert will not be stored.
        System.out.println(fruitSet);

        /*
        HashMap stores values along keys.
        Duplicate keys are not allowed in a HashMap, order is not guaranteed.
         */
        HashMap<Integer, String> fruitMap = new HashMap<>();
        fruitMap.put(1, "Apple");
        fruitMap.put(2, "Banana");
        fruitMap.put(3, "Mango");
        System.out.println(fruitMap);
        System.out.println(fruitMap.get(2)); // To access a value within a HashMap we use .get(key)
        fruitMap.remove(1); // To remove a value from a HashMap we use .remove(key)
        System.out.println("After removing ID 1: " + fruitMap);


    }
}