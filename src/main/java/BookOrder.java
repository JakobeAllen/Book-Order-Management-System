/**
 * BookOrder.java manages book orders with an AVL tree, reads data from the
 * CSV file, lets users add or search for orders, and shows the order list
 * to the user.
 *
 * @author Brayden Robertson, Kameron Arceneaux, Carson Lewis, and Jakobe Allen
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class BookOrder {

    static AVLTree tree; // The AVL tree storing the book orders
    private static final Scanner scanner = new Scanner(System.in);
    private static final int maxOrders = 5000000;

    public static void main(String[] args) {
        // Loads orders from the CSV file into the AVL tree
        tree = readCSV();

        System.out.println("BOOK STORE INVENTORY APP\n");

        // Main menu for the user actions
        while (true) {
            System.out.println("======================\n" +
                    "Choose an action:\n" +
                    "\t1) Add a new book order \n" +
                    "\t2) Remove a book order \n" +
                    "\t3) View all books orders, in order based on order ID \n" +
                    "\t4) Find a book by order ID \n" +
                    "\t5) Find the oldest order \n" +
                    "\t6) Find the newest order\n" +
                    "\tQ) Quit");
            String input = scanner.nextLine();
            if ("q".equalsIgnoreCase(input)) { // Exit on “q”
                break;
            }
            int actionNumber;
            try {
                actionNumber = Integer.parseInt(input);
                switch (actionNumber) {
                    case 1:
                        addNewBook(); // Adds a new book order
                        break;
                    case 2:
                        fulfillOrder();
                        break;
                    case 3:
                        printInOrder(); // Shows all books by ID
                        break;
                    case 4:
                        orderSearch(); // Searches by order ID
                        break;
                    case 5:
                        findOldestOrder(); // Finds and shows oldest order
                        break;
                    case 6:
                        findLastOrder(); // Finds the most recent (last) order
                        break;
                    default:
                        System.out.println("Invalid input.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
            } catch (Exception e) {
                System.out.println("Invalid input/internal breaking.");
            }
        }
        scanner.close();
    }

    // Adds a new book order with an ID
    public static void addNewBook() {
        //Checks to see if limit of added orders has been reached
        if (tree.countOfNodes(tree.getRoot()) > maxOrders) {
            System.out.println("Order limit reached. Must remove an order");
            return;
        }

        System.out.println("Enter book title: ");
        String bookTitle = scanner.nextLine();

        // Creates a new ID for the order
        int newestID;
        if (tree.getRoot() == null) {
            newestID = 1;
        } else {
            Node latestOrder = tree.findMostRightChild(tree.getRoot());
            newestID = latestOrder.getId() + 1;
        }
        System.out.println("Order Id: " + newestID);
        tree.insert(newestID, bookTitle);

        System.out.println("Book added: " + bookTitle);
    }

    // Manually remove a book order (fulfill order).    
    public static void fulfillOrder() {
        System.out.println("Enter Order Id to fulfill: ");
        try {
            int orderId = Integer.parseInt(scanner.nextLine());
            Node orderToRemove = tree.findById(orderId, tree.getRoot());

            if (orderToRemove != null) {
                tree.remove(orderId);
                System.out.println("Order fulfilled and removed: " + orderToRemove.getName());
            } else {
                System.out.println("Order ID not found: " + orderId);
            }
        } catch (NumberFormatException e) {
            System.out.println("Valid order ID not entered, exiting the operation.");
        } catch (Exception e) {
            System.out.println("Exiting the operation.");
        }
    }

    // Prints all orders in ascending order
    public static void printInOrder() {
        if (tree.getRoot() == null) {
            System.out.println("No available orders to view");
            return;
        }
        tree.inOrder(tree.getRoot());
    }

    // Searches for a book by order ID
    public static void orderSearch() {
        if (tree.getRoot() == null) {
            System.out.println("No available orders to search");
            return;
        }
        System.out.println("Enter Order Id: ");
        try {
            int orderId = Integer.parseInt(scanner.nextLine());
            Node searchedOrder = tree.findById(orderId, tree.getRoot());

            if (searchedOrder != null) {
                System.out.println("Order found: " + searchedOrder.getName());
            } else {
                System.out.println("Order ID not found: " + orderId);
            }
        } catch (NumberFormatException e) {
            System.out.println("Enter a valid Order ID");
        } catch (Exception e) {
            System.out.println("Internal error.");
        }
    }

    // Finds the oldest book order (next order to fulfill)
    public static void findOldestOrder() {
        if (tree.getRoot() == null) {
            System.out.println("No available orders to search");
            return;
        }
        Node oldestOrder = tree.findMostLeftChild(tree.getRoot());
        if (oldestOrder != null) {
            System.out.println("Oldest order: " + oldestOrder.getName() + " (Order ID: " + oldestOrder.getId() + ")");
        } else {
            System.out.println("No orders found.");
        }
    }

    // Finds the latest book order (last book order to be fulfilled)
    public static void findLastOrder() {
        if (tree.getRoot() == null) {
            System.out.println("No available orders to search");
            return;
        }
        Node mostRecentOrder = tree.findMostRightChild(tree.getRoot());
        if (mostRecentOrder != null) {
            System.out.println("Last order: " + mostRecentOrder.getName() + " (Order ID: " + mostRecentOrder.getId() + ")");
        } else {
            System.out.println("No orders found.");
        }
    }

    // Reads orders from the CSV file and adds to the AVL tree
    public static AVLTree readCSV() {
        AVLTree tree = new AVLTree();

        try {
            File file = new File("orders.csv");
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String dataInput = fileScanner.nextLine();
                String[] data = dataInput.split(",");

                // Read all the data besides the header
                if (!data[0].equals("OrderID")) {
                    int orderID = Integer.parseInt(data[0]);
                    String title = data[1];
                    tree.insert(orderID, title);
                }
            }
            System.out.println("CSV data loaded.");
            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        } catch (Exception e) {
            e.printStackTrace();
        }

        return tree;
    }
}
