package com.vendor;

import com.vendor.model.*;
import java.util.ArrayList;
import java.util.List;

public class Vendor {
    private final Inventory inventory;
    private final List<Sale> sales;
    private boolean enableWarnings;
    private boolean enableMixedDrinks;
    private boolean enableMultipleSizes;
    private boolean enablePricing;

    public Vendor() {
        this.inventory = new Inventory();
        this.sales = new ArrayList<>();
        this.enableWarnings = false;
        this.enableMixedDrinks = false;
        this.enableMultipleSizes = false;
        this.enablePricing = false;
    }

    /**
     * Enables optional features
     */
    public void enableOptionalFeatures() {
        this.enableWarnings = true;
        this.enableMixedDrinks = true;
        this.enableMultipleSizes = true;
        this.enablePricing = true;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public List<Sale> getSales() {
        return new ArrayList<>(sales);
    }

    public void listInventory() {
        inventory.displayInventory();
        
        if (enableWarnings) {
            List<String> warnings = inventory.getLowStockWarnings(
                enableMultipleSizes ? DrinkSize.MEDIUM.getSizeMl() : 300.0
            );
            if (!warnings.isEmpty()) {
                System.out.println("⚠️  WARNING: Low stock on the following ingredients:");
                for (String ingredient : warnings) {
                    System.out.println("   - " + ingredient);
                }
                System.out.println();
            }
        }
    }

    public boolean sellDrink(List<Flavor> flavors, DrinkSize size) {
        double sizeMl = size.getSizeMl();
        
        // Check if we have enough ingredients
        if (!inventory.hasEnoughIngredients(flavors, sizeMl)) {
            System.out.println("❌ Sale denied: Insufficient ingredients to make this drink.");
            return false;
        }

        // Calculate price if pricing is enabled
        double price = enablePricing ? Pricing.calculatePrice(flavors, size) : 0.0;
        double profit = enablePricing ? Pricing.calculateProfit(flavors, size) : 0.0;

        // Create drink
        Drink drink = new Drink(flavors, size, price);

        // Reduce inventory
        if (inventory.reduceInventoryForDrink(flavors, sizeMl)) {
            // Record sale
            Sale sale = new Sale(drink, profit);
            sales.add(sale);
            
            System.out.println("✅ Sale successful!");
            System.out.println("   " + drink);
            if (enablePricing) {
                System.out.println(String.format("   Profit: $%.2f", profit));
            }
            System.out.println();
            return true;
        }

        return false;
    }

    public boolean sellDrink(Flavor flavor, DrinkSize size) {
        List<Flavor> flavors = new ArrayList<>();
        flavors.add(flavor);
        return sellDrink(flavors, size);
    }

    public void printDailySalesReport() {
        List<Sale> todaySales = new ArrayList<>();
        double totalRevenue = 0.0;
        double totalProfit = 0.0;

        for (Sale sale : sales) {
            if (sale.isToday()) {
                todaySales.add(sale);
                totalRevenue += sale.getRevenue();
                totalProfit += sale.getProfit();
            }
        }

        System.out.println("\n=== Daily Sales Report ===");
        System.out.println("Date: " + java.time.LocalDate.now());
        System.out.println("Total Sales: " + todaySales.size());
        System.out.println("Total Revenue: $" + String.format("%.2f", totalRevenue));
        if (enablePricing) {
            System.out.println("Total Profit: $" + String.format("%.2f", totalProfit));
        }
        System.out.println("\nSales Details:");
        if (todaySales.isEmpty()) {
            System.out.println("No sales today.");
        } else {
            for (Sale sale : todaySales) {
                System.out.println("  " + sale);
            }
        }
        System.out.println();
    }

    public boolean isWarningsEnabled() {
        return enableWarnings;
    }

    public boolean isMixedDrinksEnabled() {
        return enableMixedDrinks;
    }

    public boolean isMultipleSizesEnabled() {
        return enableMultipleSizes;
    }

    public boolean isPricingEnabled() {
        return enablePricing;
    }
}
