/*
Create a menu-driven calculator program that repeatedly displays the following options:
Addition, Subtraction, Multiplication, Division, and Exit.
The program should take the user’s choice and two numbers as input,
perform the selected operation and continue running until the user selects Exit.
Handle invalid menu choices and division by zero appropriately.
 */

import java.util.Scanner;

public class Main {

    public static int choice_menu(Scanner sc) {
        System.out.println("[1] Addition \n [2] Subtraction \n [3] Multiplication \n" +
                "[4] Division \n [5] Exit \n Enter the number of your choice.");
        return sc.nextInt();
    }

    public static int[] get_a_b(Scanner sc) {
        System.out.println("Enter number a: ");
        int a = sc.nextInt();
        System.out.println("Enter number b: ");
        int b = sc.nextInt();
        int[] ab = {a, b};
        return ab;
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static int sub(int a, int b) {
        return a - b;
    }

    public static int mul(int a, int b) {
        return a * b;
    }

    public static int div(int a, int b) {
        return a / b;
    }

    public static void main(String[] args) {
        boolean exit = false;
        Scanner sc = new Scanner(System.in);

        while (!exit) {
            int choice = choice_menu(sc);
            if (5 == choice){
                exit = true;
                break;
            }
            int[] ab = get_a_b(sc);

            switch (choice) {
                case 1:
                    int sum = add(ab[0], ab[1]);
                    System.out.println(ab[0] + " + " + ab[1] + " = " + sum);
                    break;
                case 2:
                    int dif = sub(ab[0], ab[1]);
                    System.out.println(ab[0] + " - " + ab[1] + " = " + dif);
                    break;
                case 3:
                    int prod = mul(ab[0], ab[1]);
                    System.out.println(ab[0] + " * " + ab[1] + " = " + prod);
                    break;
                case 4:
                    if (0 == ab[1]){
                        System.out.println("Division by 0 is not allowed!");
                        break;
                    }
                    int quo = div(ab[0], ab[1]);
                    System.out.println(ab[0] + " / " + ab[1] + " = " + quo);
                    break;
                default:
                    System.out.println("Invalid input");
                    break;
            }
        }
    }
}