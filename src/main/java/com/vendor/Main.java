package com.vendor;

import com.vendor.model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Vendor vendor;
    private static Scanner scanner;

    public static void main(String[] args) {
        vendor = new Vendor();
        scanner = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("  Fruit Drink Vendor Application");
        System.out.println("========================================");
        System.out.println();

        // Ask if user wants to enable optional features
        System.out.print("Enable optional features? (warnings, mixed drinks, sizes, pricing) [y/N]: ");
        String response = scanner.nextLine().trim().toLowerCase();
        if (response.equals("y") || response.equals("yes")) {
            vendor.enableOptionalFeatures();
            System.out.println("✓ Optional features enabled");
        }
        System.out.println();

        boolean running = true;
        while (running) {
            displayMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    vendor.listInventory();
                    break;
                case "2":
                    sellSingleFlavorDrink();
                    break;
                case "3":
                    if (vendor.isMixedDrinksEnabled()) {
                        sellMixedDrink();
                    } else {
                        System.out.println("Mixed drinks feature is not enabled.");
                    }
                    break;
                case "4":
                    if (vendor.isPricingEnabled()) {
                        vendor.printDailySalesReport();
                    } else {
                        System.out.println("Pricing feature is not enabled.");
                    }
                    break;
                case "5":
                    running = false;
                    System.out.println("Thank you for using the Fruit Drink Vendor Application!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("=== Main Menu ===");
        System.out.println("1. List current inventory");
        System.out.println("2. Sell a single-flavor drink");
        if (vendor.isMixedDrinksEnabled()) {
            System.out.println("3. Sell a mixed-flavor drink");
        }
        if (vendor.isPricingEnabled()) {
            System.out.println("4. View daily sales report");
        }
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void sellSingleFlavorDrink() {
        System.out.println("\n=== Sell Single-Flavor Drink ===");
        
        // Select flavor
        System.out.println("Available flavors:");
        Flavor[] flavors = Flavor.values();
        for (int i = 0; i < flavors.length; i++) {
            System.out.println((i + 1) + ". " + flavors[i].getName());
        }
        System.out.print("Select flavor (1-3): ");
        
        int flavorChoice;
        try {
            flavorChoice = Integer.parseInt(scanner.nextLine().trim());
            if (flavorChoice < 1 || flavorChoice > flavors.length) {
                System.out.println("Invalid flavor selection.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return;
        }

        Flavor selectedFlavor = flavors[flavorChoice - 1];

        // Select size
        DrinkSize size;
        if (vendor.isMultipleSizesEnabled()) {
            System.out.println("\nAvailable sizes:");
            DrinkSize[] sizes = DrinkSize.values();
            for (int i = 0; i < sizes.length; i++) {
                System.out.println((i + 1) + ". " + sizes[i].getName() + " (" + sizes[i].getSizeMl() + "ml)");
            }
            System.out.print("Select size (1-3): ");
            
            int sizeChoice;
            try {
                sizeChoice = Integer.parseInt(scanner.nextLine().trim());
                if (sizeChoice < 1 || sizeChoice > sizes.length) {
                    System.out.println("Invalid size selection.");
                    return;
                }
                size = sizes[sizeChoice - 1];
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Using default size (Medium - 300ml).");
                size = DrinkSize.getDefault();
            }
        } else {
            size = DrinkSize.getDefault();
            System.out.println("Using default size: " + size.getName() + " (" + size.getSizeMl() + "ml)");
        }

        // Sell the drink
        vendor.sellDrink(selectedFlavor, size);
    }

    private static void sellMixedDrink() {
        System.out.println("\n=== Sell Mixed-Flavor Drink ===");
        
        List<Flavor> selectedFlavors = new ArrayList<>();
        Flavor[] availableFlavors = Flavor.values();

        System.out.println("Select flavors for your mixed drink (enter numbers, press Enter after each, 'done' when finished):");
        for (int i = 0; i < availableFlavors.length; i++) {
            System.out.println((i + 1) + ". " + availableFlavors[i].getName());
        }

        while (selectedFlavors.size() < availableFlavors.length) {
            System.out.print("Add flavor (1-3) or 'done': ");
            String input = scanner.nextLine().trim().toLowerCase();
            
            if (input.equals("done")) {
                if (selectedFlavors.isEmpty()) {
                    System.out.println("Please select at least one flavor.");
                    continue;
                }
                break;
            }

            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= availableFlavors.length) {
                    Flavor flavor = availableFlavors[choice - 1];
                    if (!selectedFlavors.contains(flavor)) {
                        selectedFlavors.add(flavor);
                        System.out.println("Added: " + flavor.getName());
                    } else {
                        System.out.println("Flavor already added.");
                    }
                } else {
                    System.out.println("Invalid selection.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number or 'done'.");
            }
        }

        // Select size
        DrinkSize size;
        if (vendor.isMultipleSizesEnabled()) {
            System.out.println("\nAvailable sizes:");
            DrinkSize[] sizes = DrinkSize.values();
            for (int i = 0; i < sizes.length; i++) {
                System.out.println((i + 1) + ". " + sizes[i].getName() + " (" + sizes[i].getSizeMl() + "ml)");
            }
            System.out.print("Select size (1-3): ");
            
            int sizeChoice;
            try {
                sizeChoice = Integer.parseInt(scanner.nextLine().trim());
                if (sizeChoice < 1 || sizeChoice > sizes.length) {
                    System.out.println("Invalid size selection.");
                    return;
                }
                size = sizes[sizeChoice - 1];
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Using default size (Medium - 300ml).");
                size = DrinkSize.getDefault();
            }
        } else {
            size = DrinkSize.getDefault();
            System.out.println("Using default size: " + size.getName() + " (" + size.getSizeMl() + "ml)");
        }

        // Sell the drink
        vendor.sellDrink(selectedFlavors, size);
    }
}
