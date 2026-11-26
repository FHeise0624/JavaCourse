public class Main {

    public static void greet(String name) {
        System.out.println("Welcome to my tutorial notes!");
        System.out.println("Nice to meet you " + name + "!");
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static void main(String[] args) {
        greet("John Doe");
        int result = add(5, 20);
        System.out.println("Sum of 5 and 20 is: " + result);
        boolean even = isEven(result);
        System.out.println("Is the Sum even? " + even);
    }

}