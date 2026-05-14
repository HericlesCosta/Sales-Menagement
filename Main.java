import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    
    private static List<Product> database = new ArrayList<>();
    static {Locale.setDefault(Locale.US);}
    private static Scanner sc = new Scanner(System.in);
    private static int idGenerator = 1;


    public static void main(String[] args) {
        
        int option = -1;
        
        while (option != 0) {
            showMenu();
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1 -> createProduct();
                case 2 -> readProducts();
                case 3 -> updateProduct();
                case 4 -> removeProduct();
                case 5 -> processSale();
                case 0 ->  System.out.println("System Closed!");
                default -> System.out.println("Invalid Option!");
            }
        }
        

    }

    private static void showMenu(){

        System.out.println("\nSALES MENAGEMENT");
        System.out.println("1. Register Product");
        System.out.println("2. List Products");
        System.out.println("3. Update Product");
        System.out.println("4. Remove Product");
        System.out.println("5. Register Sale");
        System.out.println("0. Quit");
        System.out.print("Select: ");

    }

    private static void createProduct(){
        System.out.print("Product Name: ");
        String name = sc.nextLine();
        System.out.print("Unit Product Price: ");
        double price = sc.nextDouble();
        System.out.print("Initial Quantity: ");
        int stock = sc.nextInt();

        database.add(new Product(idGenerator++, name, price, stock));
        System.out.println("Successfully Registered Product");
    }

    private static void readProducts(){
        if (database.isEmpty()){
            System.out.println("Empty Stock!");
            return;
        }

        System.out.println("---------------------------------------------------------------------------------");
        database.forEach(System.out::println);
        System.out.println("---------------------------------------------------------------------------------");
    }

    private static void updateProduct(){
        System.out.print("Enter the ID to edit: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Product p : database){
            if (p.getId() == id){
                System.out.print("New name: ");
                p.setName(sc.nextLine());
                System.out.print("New price: ");
                p.setPrice(sc.nextDouble());
                System.out.println("Updated product!");
                return;
            }
        }
        System.out.println("Product not found!");
    }

    private static void removeProduct(){
        System.out.print("ID to remove: ");
        int id = sc.nextInt();
        boolean remove = database.removeIf(p -> p.getId() == id);
        System.out.println(remove ? "Removed!" : "Invalid ID!");
    }

    private static void processSale(){
        System.out.print("ID of the product sold: ");
        int id = sc.nextInt();
        System.out.print("Quantity sold: ");
        int qty = sc.nextInt();

        for (Product p : database){
            if (p.getId() == id){
                if (p.getStock() >= qty){
                    p.setStock(p.getStock() - qty);
                    double total = p.getPrice() * qty;

                    System.out.printf("Completed Sale! Total $ %.2f%n", total);
                } else {
                    System.out.println("Error: Insufficient Stock.");
                }
                return;
            }
        }
        System.out.println("Product not found!·");
    }

}
