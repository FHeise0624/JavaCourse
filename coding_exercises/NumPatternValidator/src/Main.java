/*
Write a program that asks the user to enter a positive integer.
If the entered number is invalid (zero or negative), the program should continue asking until a valid number is provided.
Once valid, print a number pattern such as the following:
1
12
123
1234
 */

import java.util.Scanner;

public class Main {

    public static void generate_pattern(int number){
        for (int i = 1; i <= number; i++){
            for (int j = 1; j <= i; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("Please enter a positive number you would like to create a number pattern for. \n" +
                    "The number you put in is the number of rows the pattern has (or 0 to exit): ");
            int number = sc.nextInt();

            if (0 == number) {
                exit = true;
            } else if (1 > number) {
                System.out.println("Invalid number! Try again.");
            } else {
                generate_pattern(number);
            }
        }
    }
}