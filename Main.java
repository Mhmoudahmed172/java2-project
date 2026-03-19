

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Product[] products = new Product[4];

        try {
            products[0] = new Electronics("Samsung Galaxy S24", 999.99, 24);
            products[1] = new Clothing("Nike Sports Jacket", 150.00, "L");
            products[2] = new Groceries("Organic Olive Oil", 12.50, "2026-12-31");
            products[3] = new Clothing("Adidas Running Shoes", 89.99, "42");

        } catch (IllegalArgumentException e) {
            System.out.println("ERROR during product setup: " + e.getMessage());
            return;
        }

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n==========================================");
            System.out.println("   E-Commerce Product Management System  ");
            System.out.println("==========================================");
            System.out.println("Choose a category to display its products:");
            System.out.println("  1 - Electronics");
            System.out.println("  2 - Clothing");
            System.out.println("  3 - Groceries");
            System.out.println("  4 - All Products");
            System.out.println("  0 - Exit");
            System.out.println("==========================================");
            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("\nError: Please enter a valid number.");
                continue;
            }

            System.out.println();

            switch (choice) {

                case 1:// Display Electronics only
                    System.out.println("--- Electronics Section ---\n");
                    boolean foundElec = false;
                    for (Product p : products) {
                        if (p instanceof Electronics) {
                            p.displayInfo(true); 
                            Shippable s = (Shippable) p;
                            System.out.println("Shipping Cost: $" + s.calculateShippingCost());
                            System.out.println();
                            foundElec = true;
                        }
                    }
                    if (!foundElec)
                        System.out.println("No products found in this category.");
                    break;

                case 2:
                    // Display Clothing only
                    System.out.println("--- Clothing Section ---\n");
                    boolean foundCloth = false;
                    for (Product p : products) {
                        if (p instanceof Clothing) {
                            p.displayInfo(true);
                            Shippable s = (Shippable) p;
                            System.out.println("Shipping Cost: $" + s.calculateShippingCost());
                            System.out.println();
                            foundCloth = true;
                        }
                    }
                    if (!foundCloth)
                        System.out.println("No products found in this category.");
                    break;

                case 3:
                    // Display Groceries only
                    System.out.println("--- Groceries Section ---\n");
                    boolean foundGroc = false;
                    for (Product p : products) {
                        if (p instanceof Groceries) {
                            p.displayInfo(true);
                            System.out.println();
                            foundGroc = true;
                        }
                    }
                    if (!foundGroc)
                        System.out.println("No products found in this category.");
                    break;

                case 4:
                    System.out.println("--- All Products ---\n");
                    for (Product p : products) {
                        p.displayInfo(true);
                        if (p instanceof Shippable) {
                            Shippable s = (Shippable) p;
                            System.out.println("Shipping Cost: $" + s.calculateShippingCost());
                        }
                        System.out.println();
                    }
                    break;

                case 0:
                    System.out.println("Thank you for using the system. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number from 0 to 4.");
            }
        }

        scanner.close();
    }
}
