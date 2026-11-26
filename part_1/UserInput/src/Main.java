import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = sc.nextLine(); //  as user is supposed their name (string)
        System.out.println("Hello, " + name + "!");

        System.out.println("Enter your age: ");
        int age = sc.nextInt(); // as user is supposed to enter their age (integer)
        System.out.println("You are " + age + " years old.");

        System.out.println("Enter your salary: ");
        double salary = sc.nextDouble(); // for decimal numbers  /float is also possible
        System.out.println("Your salary is " + salary + ".");

        System.out.println("Do you have Siblings? Answer true or false!");
        boolean siblings = sc.nextBoolean();
        System.out.println("It is " + siblings + " that you have siblings!");
    }
}