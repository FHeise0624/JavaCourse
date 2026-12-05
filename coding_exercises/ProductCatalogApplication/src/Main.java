import java.awt.*;
import java.util.HashMap;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static int id = 1;
    static HashMap<Integer, Product> catalog = new HashMap<>();

    public static void main(String[] args) {
        System.out.print("Enter your name: ");
        String username = sc.nextLine();

        int choice;

        do {
            showMenu(username);
            choice = sc.nextInt();
            handleChoice(choice, username);
        } while (4 != choice);
        sc.close();
    }

    public static void showMenu(String username) {
        System.out.println("\n ===== Product Catalog =====");
        System.out.println("Welcome, " + username + "!");
        System.out.println("1. View Product Catalog");
        System.out.println("2. Add Product to Catalog");
        System.out.println("3. Remove Product from Catalog");
        System.out.println("4. Exit");
        System.out.print("Enter you choice: ");
    }

    public static void handleChoice(int choice, String username) {

        switch (choice) {
            case 1:
                try {
                    if (catalog.isEmpty()) {
                        throw new EmptyCatalogException("No Products in Catalog!");
                    }
                    showCatalog();
                }   catch (EmptyCatalogException e) {
                    System.out.println("Exception caught: " + e.getMessage());
                }
                break;

            case 2:
                catalog.put(id, addProduct());
                id ++;
                break;

            case 3:
                try {
                    removeProduct();
                } catch (ProductNotFoundException e) {
                    System.out.println("Exception caught: " + e.getMessage());
                }

                break;

            case 4:
                System.out.println("Thank you for using the Product Catalog App, " + username + "!");
                break;

            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    public static Product addProduct(){
        Product p = new Product();
        p.id = id;

        sc.nextLine();

        System.out.println("Enter the name of the product: ");
        p.name = sc.nextLine();

        System.out.print("Enter the price of the product: ");
        p.price = sc.nextDouble();
        return p;
    }

    public static void showCatalog() {
        System.out.println("===== Catalog =====");
        for (Product p : catalog.values()) {
            p.displayInfo();
            System.out.println();
        }
    }

    public static void removeProduct() {
        System.out.println("Enter the ID of the Product you want to remove: ");
        int removedId = sc.nextInt();

        Product removed = catalog.remove(removedId);

        if (null == removed) {
            throw new ProductNotFoundException("No pruduct with ID " + removedId + "found!");
        }
        System.out.println(removed.name + " was removed.");

    }
}
