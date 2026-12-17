package module3;

import java.util.*;

public class ContactManager {

    public static void main(String[] args) {

        HashMap<String, Contact> contacts = new HashMap<>();

        // Step 4: add contacts
        addContact(contacts, "Grace Hopper", "+1 617 555 0102");
        addContact(contacts, "Ada Lovelace", "+1 617 555 0101");
        addContact(contacts, "Linus Torvalds", "+1 617 555 0105");
        addContact(contacts, "Alan Turing", "+1 617 555 0103");
        addContact(contacts, "James Gosling", "+1 617 555 0104");

        // Step 5: look up a known and an unknown contact
        printLookup(contacts, "Ada Lovelace");
        printLookup(contacts, "ada Lovelace");

        // Step 6: print sorted list
        printSortedContacts(contacts);
    }

    private static void addContact(Map<String, Contact> contacts, String name, String phone) {
        contacts.put(name, new Contact(name, phone));
    }

    private static void printLookup(Map<String, Contact> contacts, String name) {
        System.out.println("Looking up: " + name);
        Contact contact = contacts.get(name);

        if (contact == null) {
            System.out.println("Contact not found.");
        } else {
            System.out.println(contact);
        }
        System.out.println();
    }

    private static void printSortedContacts(Map<String, Contact> contacts) {
        ArrayList<Contact> sorted = new ArrayList<>(contacts.values());
        sorted.sort((a, b) -> a.getName().compareTo(b.getName()));

        System.out.println("=== All Contacts ===");
        for (Contact contact : sorted) {
            System.out.println(contact);
        }
    }
}