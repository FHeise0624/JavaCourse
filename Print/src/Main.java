public class Main { //public sets accessibility of the class called Main - Class name == File name

    public static void main(String[] args) { //public: JVM can access method, static: no object creation required to run method, void = method does not return anything, Stirng args = for commandline inputs
        // execution starts in main method
        System.out.println("Hello, World!"); // System.oul java standard output stream
        System.out.println("1");
        System.out.println(2);
        //This demonstrates that Java executes from top to bottom.

        System.out.println("These are the course notes!");
        print("Q1: Why are  different Java editions necessary?");
        print("A1: To address different application environments.");
        print("");
        print("Q2: Why must the main method be static?");
        print("A2: To allow execution without creating an object.");
        print("");
        print("Q3: What is the primary role of the JVM in Java architecture?");
        print("A3: To execute bytecode and provide platform independence");
    }

    public static void print(String args) {
        System.out.println(args);
    }
}
