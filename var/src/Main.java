public class Main {

    public static void main(String[] args) {
        var name = "Felix"; // var allows type inference, meaning it automatically decides the variables type based on the input
        System.out.println(name);

        var age = 29;
        var salary = 50000.75;
        var isActive = true;

        // typing is still strict. If you try to assign a vale from a differnt type you get an error
        age = "thirty"

        // When using var the variable must be initialized at time of declaration as the type cannot be inferred  otherwise
        var housenumber;

    }

    // var cannot be used outside of a method or be used as a parameter
    var testnumer = 10;

}