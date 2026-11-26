/*
If a class extends an abstract class it needs to implement all its abstract methods.
 */
public class Cat extends Animal {

    @Override
    void sound() {
        System.out.println("Meow");
    }
}
