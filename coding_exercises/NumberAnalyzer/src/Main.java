/*
Create a program that takes an integer as input and determines whether the number is positive, negative, or zero.
The program should also display whether the number is even or odd.
 */

import java.util.Scanner;

public class Main {

    public static boolean isEven(int  number) {
        return number % 2 == 0;
    }

    public static boolean check_exit(Scanner sc, boolean exit) {
        System.out.println();
        System.out.println("Would you like to check another number? \n" +
                "[1] Yes \n" +
                "[2] No \n" +
                "Please enter the number of you choice");
        int answer = sc.nextInt();

        if (1 == answer) {
            exit = false;
        } else {
            exit = true;
        }
        return exit;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("What would you like to do? \n" +
                    "[1] Check a number \n" +
                    "[2] Exit. \n" +
                    "Enter the number of your choice: ");
            int choice = sc.nextInt();

            if (1 == choice) {
                System.out.println("Enter the number you want to check: ");
                int number = sc.nextInt();
                String even_odd = "unknown";

                if (isEven(number)) {
                    even_odd = "even";
                } else if (!isEven(number)) {
                    even_odd = "odd";
                }

                if (0 == number) {
                    System.out.println(number + " is equal to 0 and an " + even_odd + " number.");
                    exit = check_exit(sc, exit);
                } else if (0 > number) {
                    System.out.println(number + " is smaller than 0 and an " + even_odd + " number.");
                    exit = check_exit(sc, exit);
                } else {
                    System.out.println(number + " is greater than 0 and an " + even_odd + " number.");
                    exit = check_exit(sc, exit);
                }

            } else if (2 == choice) {
                exit = true;
            } else {
                System.out.println("Your input is invalid. Please start over.");
            }
        }
    }
}