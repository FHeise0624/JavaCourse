public class Main {

    public static void main(String[] args){
        //Arithmetic Operators
        /*
        +   |    Addition
        -   |    Subtraction
        *   |    Multiplication
        /   |    Division
        %   |    Modulus
         */
        int a = 10;
        int b = 3;

        System.out.println(a + b); // 13
        System.out.println(a - b); // 7
        System.out.println(a * b); // 30
        System.out.println(a / b); // 3
        System.out.println(a % b); // 1
        // Java removes decimal part in integer division
        System.out.println(10 / 3); //3
        System.out.println(10.0 / 3); // 3.333...

        // Relational Operators
        /*
        ==  |   Equal to
        !=  |   Not equal to
        >   |   Greater than
        <   |   Less than
        >=  |   Greater than or equal to
        <=  |   Less than or equal to
         */
        int age = 18;
        System.out.println(age >= 18); // true

        // Logical Operators
        /*
        &&  |   Logical AND
        ||  |   Logical OR
        !   |   Logical NOT
         */
        int age2 = 20;
        boolean hasID = true;

        if (age>= 18 && hasID) {
            System.out.println("Entry allowed");
        }

        // Assignment Operators
        /*
        +=  |   a = a + value
        -=  |   a = a - value
        *=  |   a = a * value
        /=  |   a = a / value
         */

        int balance = 1000;
        balance += 500;
        balance -= 200;

        // Unary Operators
        /*
        +   |   Unary plus
        -   |   Unary minus
        ++  |   Increment
        --  |   Decrements
         */
        int x = 5;

        System.out.println(++x); // 6, increases value before use
        System.out.println(x++); // 6, increases value after use
        System.out.println(x); //7

        // Bitwise Operators
        /*
        &   |   Bitwise AND
        |   |   Bitwise OR
        ^   |   XOR
        ~   |   Complement
        <<  |   Left shift
        >>  |   Right shift
         */

        int c = 5; // 0101
        int d = 3; // 0011

        System.out.println(c & d); //1

        // Ternary Operator
        // condition ? valueIfTrue : valueIf False;
        int age3 = 20;
        String result = (age3 >= 18) ? "Adult" : "Minor";
        System.out.println(result);

        // Example
        double balance1 = 1000;
        double withdrawAmount =  500;
        boolean isAccountActive = true;

        if (withdrawAmount > 0 && withdrawAmount <= balance1 && isAccountActive) {
            balance -= withdrawAmount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Transaction failed");
        }
    }
}
