public class Main {
    public static void main(String[] args) {
        Car myCar = new Car(); // creating an object of class Car using the Car() constructor, new create  the object in the memory

        myCar.color = "Blue";
        myCar.doors = 5;
        myCar.top_speed = 200;

        // Instead of printing the information of the object directly  in main we can use a th finction created in the class to display its information
        myCar.displayInfo();

        // In Object Oriented Programming Classes are used to incapsulates objects with their corresponding functionality.
        // technically it is possible to create a class within the Main file, but only one class per file is allowed to be public.
    }
}

class Cars {
    // not a public class
}