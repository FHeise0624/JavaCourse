/*
Use an abstract Class when multiple Classes share common code.
Use an Interface when defining a behavior contract.
 */
public class Main {

    public static void main(String[] args) {
        Animal myCat = new Cat();
        myCat.sound();
        myCat.sleep();

        Vehicle myCar = new Car();
        myCar.start();
        myCar.stop();
    }
}
