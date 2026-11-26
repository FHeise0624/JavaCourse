public class Main {
    public static void main(String[] args){

    }

    // Method that returns Sum of integers a and b
    // public is  the access modifier - who can access method
    // int is the return type
    // add is the method name
    // {code} ist the  method body - code that gets executed when method is called
    public int add(int a, int b){
        return a + b;
    }

    // Method with no return & no parameters
    // Does not take input, has no return, it just performs an action
    void display() {
        System.out.println("Hello");
    }

    // Method with Parameters but no Return
    // Takes input, performs action on input but returns nothing
    void printSum(int a, int b) {
        System.out.println(a + b);
    }

    // Method with Return Type
    // Takes input, performs action on it, returns value
    // is more flexible that printSum as  return value can be stored and used further
    int subtract(int a, int b) {
        return a - b;
    }
}
