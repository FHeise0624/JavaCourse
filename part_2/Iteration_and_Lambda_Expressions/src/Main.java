import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();

        names.add("Joe");
        names.add("Ricky");
        names.add("Tim");

        /*
         for loop
         go through every item in the list.
         */
        for (int i = 0; i < names.size(); i++) {
            System.out.println(names.get(i));
        }

        // enhanced for-loop (same function as above but without maintaining the index
        for (String name: names) {
            System.out.println(name);
        }

        //(parameter) -> expression
        names.forEach(name -> System.out.println(name)); // same function as for loops above as a lambda expression

        // To perform multiple instructions within a Lambda expression we use -> {...}
        names.forEach(name -> {
            System.out.println("Name: " + name);
            System.out.println("Length: " + name.length());
        });

    }
}