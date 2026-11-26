/*
An abstract class can not be instantiated directly and needs to be extended by other classes.
It can contain abstract and normal methods.
Like a partially complete blueprint.
 */

public abstract class Animal {
    String name;

    abstract void sound(); // This abstract method does not have a body and needs to be implemented by its child classes.

    void sleep() {
        System.out.println("Animal is sleeping.");
    }
}
