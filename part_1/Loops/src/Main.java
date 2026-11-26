public class Main {

    public static void main (String[] args){
        // Loops repeat code block

        // for-Loop, when known exactly how many times a loop should run
        /*
        for (inizialization; condition; update) {
            code block to repeat
        }
         */
        for (int i = 1; i <= 5; i++) {
            System.out.println("Number: " + i);
        } // Prints numbers 1 to 5 without multiple print statements


        // while-loop runs until condition is not met anymore, important make sure it evaluates to false eventually otherwise it runs into an infinite loop (program crashes)
        // checks condition then runs loop if condition == true
        /*
        while (condition) {
            code block
        }
         */

        int count = 1;

        while (count <=5) {
            System.out.println("Count: " + count);
            count++; // increases count by 1 to ensure condition-check returns false eventually
        }

        // do-while-Loop, code runs first, then condition is checked - runs at least once even if condition is false

        /*
        do {
            code block
        } while (condition);
         */

        int num = 1;
        do {
            System.out.println("Value: " + num);
            num ++;
        } while (num <= 5);
    }
}