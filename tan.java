package costan;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;


public class tan {
      static ArrayList<String> items = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    static String fileName = "officeitems.txt";

    // Load items from file
    public static void loadItems() {
        try {
            File file = new File(fileName);

            if (file.exists()) {
                Scanner reader = new Scanner(file);

                while (reader.hasNextLine()) {
                    items.add(reader.nextLine());
                }

                reader.close();
            }

        } catch (IOException e) {
            System.out.println("Error loading file!");
        }
    }

    // Save items to file
    public static void saveItems() {
        try {
            FileWriter writer = new FileWriter(fileName);

            for (String item : items) {
                writer.write(item + "\n");
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving file!");
        }
    }

    // Add office item
    public static void addItem() {
        System.out.print("Enter Item ID: ");
        String id = input.nextLine();

        System.out.print("Enter Item Name: ");
        String name = input.nextLine();

        System.out.print("Enter Quantity: ");
        String quantity = input.nextLine();

        System.out.print("Enter Price: ");
        String price = input.nextLine();

        String item = id + "," + name + "," + quantity + "," + price;

        items.add(item);

        saveItems();

        System.out.println("Office item added successfully!");
    }

    // View all items
    public static void viewItems() {
        System.out.println("\n===== OFFICE ITEMS LIST =====");

        if (items.isEmpty()) {
            System.out.println("No office items available.");
        } else {
            for (String item : items) {
                String[] data = item.split(",");

                System.out.println("---------------------------");
                System.out.println("Item ID: " + data[0]);
                System.out.println("Item Name: " + data[1]);
                System.out.println("Quantity: " + data[2]);
                System.out.println("Price: " + data[3]);
            }
        }
    }

    // Search office item
    public static void searchItem() {
        System.out.print("Enter Item ID or Name to search: ");
        String search = input.nextLine();

        boolean found = false;

        for (String item : items) {
            if (item.toLowerCase().contains(search.toLowerCase())) {
                System.out.println("Item Found: " + item);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Office item not found!");
        }
    }

    // Delete office item
    public static void deleteItem() {
        System.out.print("Enter Item ID to delete: ");
        String id = input.nextLine();

        boolean found = false;

        for (int i = 0; i < items.size(); i++) {
            String[] data = items.get(i).split(",");

            if (data[0].equals(id)) {
                items.remove(i);
                saveItems();

                System.out.println("Office item deleted successfully!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Item ID not found!");
        }
    }

    // Main method
    public static void main(String[] args) {

        loadItems();

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println(" OFFICE ITEMS MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Office Item");
            System.out.println("2. View Office Items");
            System.out.println("3. Search Office Item");
            System.out.println("4. Delete Office Item");
            System.out.println("5. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                choice = 0;
            }

            switch (choice) {

                case 1:
                    addItem();
                    break;

                case 2:
                    viewItems();
                    break;

                case 3:
                    searchItem();
                    break;

                case 4:
                    deleteItem();
                    break;

                case 5:
                    saveItems();
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 5);

        input.close();
    }
}

