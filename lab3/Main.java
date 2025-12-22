import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        SimpleStorage<Integer> intStorage = new SimpleStorage<>();
        intStorage.add(1);
        intStorage.add(2);
        intStorage.add(3);
        intStorage.printStorage();

        SimpleStorage<String> stringStorage = new SimpleStorage<>();
        stringStorage.add("Apple");
        stringStorage.add("Banana");
        stringStorage.printStorage();

        List<Product> products = new ArrayList<>();
        products.add(new Product("A001", "Milk", 25.5));
        products.add(new Product("A002", "Bread", 18.0));
        products.add(new Product("A003", "Cheese", 80.0));
        products.add(new Product("A001", "Milk 2L", 40.0));
        products.add(new Product("A002", "Bread Premium", 22.0));

        System.out.println("\nOriginal list:");
        for (Product p : products) {
            System.out.println(p);
        }

        Collections.sort(products);
        System.out.println("\nSorted by name:");
        for (Product p : products) {
            System.out.println(p);
        }

        Set<Product> productSet = new HashSet<>(products);
        System.out.println("\nHashSet contents (unique by article):");
        for (Product p : productSet) {
            System.out.println(p);
        }
    }
}
