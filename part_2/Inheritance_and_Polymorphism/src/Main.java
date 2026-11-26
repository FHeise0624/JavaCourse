public class Main {

    public static void main(String[] args){
        Cat myCat = new Cat();
        myCat.name = "O'Malley"; // using parent class property
        myCat.eat(); // using overriden method is calles runtime polymorphisim
        myCat.miow();

        Animal myAnimal = new Cat(); // Creating an Object of parent class unsing child class constructor is called upcasting
        myAnimal.eat(); // here the overridden method from the child class is used (true polymorphism)
    }
}