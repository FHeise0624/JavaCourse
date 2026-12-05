public class Main {

    public static void main(String[] args) {
        int balance = 800;
        int withdrawlAmount = 1000;

        try {
            if (balance < withdrawlAmount) {
                throw new InsufficientBalanceException("Balance is to low for a withdrawl!");
            }
            System.out.println("Withdrawl successful!");

        }   catch (InsufficientBalanceException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}