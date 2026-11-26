/*
Write a Java program that accepts a temperature value in Celsius from the user and converts it into Fahrenheit.
Display both the Celsius and Fahrenheit values formatted to two decimal places.
 */

import java.util.Scanner;

public class Main{

    public static double convert_fahrenheit_to_celsius(double fahrenheit) {
        return (fahrenheit - 32.0) * (5.0 / 9.0);
    }

    public static double convert_celsius_to_fahrenheit(double celsius) {
        return celsius * (9.0 / 5.0) + 32.0;
    }

    public static boolean check_exit(Scanner sc, boolean exit) {
        System.out.println("Do you want to convert another Number? \n [1] Yes \n [2] No");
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
        var exit = false;

        while (!exit) {
            System.out.println("What would you like to do? \n [1] Convert Fahrenheit to Celsius. \n " +
                    "[2] Convert Celsius to Fahrenheit. \n [3] Exit. \n" +
                    "Enter the number of your choice: ");
            int choice = sc.nextInt();

            if (3 == choice) {
                exit = true;
            } else if (2 == choice) {
                System.out.println("Please enter the temperature in degrees Celsius you would like to convert: ");
                double celsius = sc.nextDouble();
                double fahrenheit = convert_celsius_to_fahrenheit(celsius);
                System.out.printf("%.2f°C = %.2f°F.%n", celsius, fahrenheit);
                exit = check_exit(sc, exit);
            } else if (1 == choice) {
                System.out.println("Please enter the temperature in degrees Fahrenheit you would like  to convert: ");
                double fahrenheit = sc.nextDouble();
                double celsius = convert_fahrenheit_to_celsius(fahrenheit);
                System.out.printf("%.2f°F = %.2f°C.%n", fahrenheit, celsius);
                exit = check_exit(sc, exit);
            } else {
                System.out.println("The number you entered was not a valid input!");
                break;
            }
        }
    }
}

