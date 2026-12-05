// The concept is used to protect data integrity.
public class Main {

    public static void main(String[] args) {
        Person p1 = new Person();
         // p1.name = "Joe"; // shows error as class property is provate an cannot freely be accessed from the outside
        p1.setName("Joe");
        p1.setAge(42);

        System.out.println("Name: " + p1.getName());
        System.out.println("Age: " + p1.getAge());
    }
}