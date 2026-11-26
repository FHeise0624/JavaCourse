public class Main {

    public static void main (String[] args) {
        int age = 25;
        int score = 45;

        // Conditions using if...else
        if(age >= 18) {
            System.out.println("You are eligible to vote.");
        } else {
            System.out.println("You are NOT eligible to vote.");
        }

        // Multiple Conditions if... else if ... else
        // For multiple conditions first true condition is executed
        if (score >= 90) {
            System.out.println("Grade A");
        } else if (75 <= score & score <= 89){
            System.out.println("Grade B");
        } else {
            System.out.println("Grade C");
        }

        // switch statements
        int day = 3;

        switch (day) {
            case 1:
                System.out.println("Monday");
                break; // break is important as switch otherwise continues with the other statements, it exits the statement
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            default: // Default is  executed if no other case matches
                System.out.println("Invalid day");
        }

        // modern switch statement equal
        switch (day) {
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            case 4 -> System.out.println("Thursday");
            default -> System.out.println("Invalid day");
        }
    }
}