public class Main {

    public static void main(String[] args){
        // primitive datatypes
        int age = 25;
        double salary = 5000.75;
        char grade = 'A';
        boolean isJavaFun = true;

        // ref datatype
        String name = "Felix";

        // store multiple datapoints of same type
        int score1 = 80;
        int score2 = 85;
        int score3 = 90;
        System.out.println("Single Variables:");
        System.out.println(score1);
        System.out.println(score2);
        System.out.println(score3);
        System.out.println("");

        // as storing multiple values of same type is impractical we use arrays
        // Array solution similar to the above
        int[] scores = {80, 85, 90};
        System.out.println("Array Values:");
        for (int i=0; i< scores.length; i++){
            System.out.println(scores[i]);
        }
        System.out.println("");

        // Array can be uses for more primitive datatypes
        String[] names = {"Alice","Bob", "Charlie"};
        System.out.println("String Array example:");
        for (int i=0; i < names.length; i++){ // Array indexes start at 0 a d go to length of the Array -1
            System.out.println(names[i]);
        }
    }
}