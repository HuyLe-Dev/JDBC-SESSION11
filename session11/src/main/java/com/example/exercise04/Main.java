package com.example.exercise04;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var manager = new ProductManager();
        var scanner = new Scanner(System.in);
        var isRunning = true;

        while (isRunning) {
            System.out.println("\n--- Product Management System ---");
            System.out.println("1. Add Product");
            System.out.println("2. Edit Product");
            System.out.println("3. Delete Product");
            System.out.println("4. Display Products");
            System.out.println("5. Filter Products (Price > 100)");
            System.out.println("6. Total Value of Products");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter Product ID: ");
                        var id = scanner.nextLine().trim();
                        System.out.print("Enter Product Name: ");
                        var name = scanner.nextLine().trim();
                        System.out.print("Enter Product Price: ");
                        double price = Double.parseDouble(scanner.nextLine().trim());

                        manager.addProduct(new Product(id, name, price));
                        System.out.println("Product added successfully.");
                    }
                    case 2 -> {
                        System.out.print("Enter Product ID to edit: ");
                        var id = scanner.nextLine().trim();
                        System.out.print("Enter new Product Name: ");
                        var newName = scanner.nextLine().trim();
                        System.out.print("Enter new Product Price: ");
                        double newPrice = Double.parseDouble(scanner.nextLine().trim());

                        if (manager.updateProduct(id, newName, newPrice)) {
                            System.out.println("Product updated successfully.");
                        } else {
                            System.out.println("Error: Product ID not found.");
                        }
                    }
                    case 3 -> {
                        System.out.print("Enter Product ID to delete: ");
                        var id = scanner.nextLine().trim();

                        if (manager.deleteProduct(id)) {
                            System.out.println("Product deleted successfully.");
                        } else {
                            System.out.println("Error: Product ID not found.");
                        }
                    }
                    case 4 -> {
                        var products = manager.getAllProducts();
                        if (products.isEmpty()) {
                            System.out.println("No products available.");
                        } else {
                            products.forEach(System.out::println);
                        }
                    }
                    case 5 -> {
                        var filtered = manager.filterByPriceGreaterThan(100.0);
                        System.out.println("Products with price greater than 100:");
                        if (filtered.isEmpty()) {
                            System.out.println("No products found.");
                        } else {
                            filtered.forEach(System.out::println);
                        }
                    }
                    case 6 -> {
                        double total = manager.calculateTotalValue();
                        System.out.printf("Total value of products: %.1f%n", total);
                    }
                    case 0 -> isRunning = false;
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input format. Please enter a valid number.");
            }
        }

        scanner.close();
    }
}
