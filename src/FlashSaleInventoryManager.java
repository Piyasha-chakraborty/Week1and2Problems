import java.util.*;

public class FlashSaleInventoryManager {

    static HashMap<String, Integer> inventory = new HashMap<>();

    public static void addProduct(String name, int stock) {
        inventory.put(name, stock);
    }

    public static void purchase(String name, int qty) {
        if (!inventory.containsKey(name)) {
            System.out.println("Product not found");
            return;
        }

        int current = inventory.get(name);

        if (current >= qty) {
            inventory.put(name, current - qty);
            System.out.println("Purchased " + qty + " " + name);
        } else {
            System.out.println("Not enough stock for " + name);
        }
    }

    public static void showOutOfStock() {
        System.out.println("Out of stock products:");
        for (String key : inventory.keySet()) {
            if (inventory.get(key) == 0) {
                System.out.println(key);
            }
        }
    }

    public static void main(String[] args) {

        addProduct("Laptop", 5);
        addProduct("Phone", 2);
        addProduct("Headphones", 1);

        purchase("Phone", 1);
        purchase("Headphones", 1);
        purchase("Headphones", 1);

        showOutOfStock();
    }
}