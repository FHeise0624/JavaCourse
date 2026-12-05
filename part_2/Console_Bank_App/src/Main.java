import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter you name: ");
        String username = sc.nextLine();

        double balance = 1000.00;
        int choice;

        do {
            System.out.println("\n===== BANK SERVICES =====");
            System.out.println("Welcome, " + username + "!");
            System.out.println("1.Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter you choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.printf("Your current balance is: €%.2f%n", balance);
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double deposit = sc.nextDouble();

                    if (0 < deposit) {
                        balance += deposit;
                        System.out.println("Amount deposited successfully!");
                    } else {
                        System.out.println("Invalid deposit amount! Must be positive.");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double withdraw = sc.nextDouble();

                    if (0 >= withdraw) {
                        System.out.println("Invalid withdrawal amount! Must be positive.");
                    } else if (withdraw <= balance) {
                        balance -= withdraw;
                        System.out.println("Withdrawal successful!");
                    } else {
                        System.out.println("Insufficient balance!");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the Bank App, " + username + "!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);
        sc.close();
    }
}