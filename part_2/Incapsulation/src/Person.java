public class Person {
    // Set properties private so they can not freely me accessed.
    private String name;
    private int age;

    // When using private properties we need public  getter and setter methods.
    public void setName(String name) {
        this.name = name; //this. is the ref to the objects parameter not the function parameter.
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        }
    }

    public int getAge() {
        return age;
    }
}


