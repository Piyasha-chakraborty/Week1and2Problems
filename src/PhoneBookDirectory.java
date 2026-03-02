import java.util.*;

public class PhoneBookDirectory {

    static HashMap<String, String> contacts = new HashMap<>();

    public static void addContact(String name, String number) {
        contacts.put(name, number);
    }

    public static void searchContact(String name) {
        if (contacts.containsKey(name))
            System.out.println(name + " → " + contacts.get(name));
        else
            System.out.println("Contact not found");
    }

    public static void updateContact(String name, String newNumber) {
        if (contacts.containsKey(name)) {
            contacts.put(name, newNumber);
            System.out.println("Updated successfully");
        } else {
            System.out.println("Contact not found");
        }
    }

    public static void deleteContact(String name) {
        contacts.remove(name);
    }

    public static void displayAll() {
        System.out.println("Phone Directory:");
        for (Map.Entry<String, String> entry : contacts.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }

    public static void main(String[] args) {

        addContact("Alice", "9876543210");
        addContact("Bob", "9123456780");

        searchContact("Alice");

        updateContact("Bob", "9999999999");

        deleteContact("Alice");

        displayAll();
    }
}