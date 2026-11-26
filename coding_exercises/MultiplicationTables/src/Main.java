/*
Write a program that accepts a positive integer from the user and prints its multiplication table
up to 10. If the user enters a negative number or zero,
the program should repeatedly prompt for a valid positive number before generating the table.
 */

import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        while (!exit){
            System.out.println("Please enter a number larger 1 you would like to create a multiplication table for (or 0 to exit): ");
            int number = sc.nextInt();

            if (0 == number){
                exit = true;
            } else if (1 > number){
                System.out.println("Invalid number! Try again.");
            } else {
                for (int i = 1; i <= 10; i++) {
                    int prod = i * number;
                    System.out.println(i + " * " + number + " = " + prod);
                }
            }
        }
    }
}