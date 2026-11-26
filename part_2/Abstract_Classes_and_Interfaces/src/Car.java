/*
As Car implements the Vehicle interface,  the class has to implement all the interfaces methods.
 */

public class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("Car starts.");
    }

    @Override
    public void stop() {
        System.out.println("Car stops.");
    }
}
