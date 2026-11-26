// extends keyword enables inheritance in java and means that this "child-class" inherits all properties of its parent.
public class Cat extends Animal {
// the Cat class inherits the name property and the eat method without rewriting it.

    @Override //lets the child class override the patents classes method
    void eat() {
        System.out.println("Cat eats tuna.");
    }

    void miow() {
        System.out.println("Cat miows,");
    }
}
