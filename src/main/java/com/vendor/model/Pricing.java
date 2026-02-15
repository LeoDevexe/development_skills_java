package com.vendor.model;

import java.util.List;

public class Pricing {
    // Cost per unit for each ingredient (in USD)
    private static final double COST_STRAWBERRY_PER_GRAM = 0.002; // $2 per kg
    private static final double COST_BANANA_PER_GRAM = 0.0015;   // $1.5 per kg
    private static final double COST_MANGO_PER_GRAM = 0.0025;    // $2.5 per kg
    private static final double COST_ICE_PER_ML = 0.0001;        // $0.10 per liter
    private static final double COST_CONDENSED_MILK_PER_ML = 0.0005; // $0.50 per liter
    private static final double COST_SUGAR_PER_GRAM = 0.001;     // $1 per kg

    // Base price multipliers for different sizes
    private static final double SMALL_PRICE_MULTIPLIER = 0.8;
    private static final double MEDIUM_PRICE_MULTIPLIER = 1.0;
    private static final double LARGE_PRICE_MULTIPLIER = 1.3;

    // Base price for a medium single-flavor drink (ensures profit)
    private static final double BASE_PRICE_MEDIUM = 3.50;
    private static final double MIXED_DRINK_SURCHARGE = 0.50; // Additional cost for mixed drinks


    public static double calculateCost(List<Flavor> flavors, double sizeMl) {
        double cost = 0.0;

        // Cost of fruits
        for (Flavor flavor : flavors) {
            double fruitGrams = Recipe.getRawFruitRequired(flavor, sizeMl);
            switch (flavor) {
                case STRAWBERRY:
                    cost += fruitGrams * COST_STRAWBERRY_PER_GRAM;
                    break;
                case BANANA:
                    cost += fruitGrams * COST_BANANA_PER_GRAM;
                    break;
                case MANGO:
                    cost += fruitGrams * COST_MANGO_PER_GRAM;
                    break;
            }
        }

        // Cost of other ingredients
        cost += Recipe.getIceRequired(sizeMl) * COST_ICE_PER_ML;
        cost += Recipe.getCondensedMilkRequired(sizeMl) * COST_CONDENSED_MILK_PER_ML;
        cost += Recipe.getSugarRequired(sizeMl) * COST_SUGAR_PER_GRAM;

        return cost;
    }


    public static double calculatePrice(List<Flavor> flavors, DrinkSize size) {
        double price = BASE_PRICE_MEDIUM;

        // Adjust for size
        switch (size) {
            case SMALL:
                price *= SMALL_PRICE_MULTIPLIER;
                break;
            case MEDIUM:
                price *= MEDIUM_PRICE_MULTIPLIER;
                break;
            case LARGE:
                price *= LARGE_PRICE_MULTIPLIER;
                break;
        }

        // Add surcharge for mixed drinks
        if (flavors.size() > 1) {
            price += MIXED_DRINK_SURCHARGE;
        }

        return Math.round(price * 100.0) / 100.0; // Round to 2 decimal places
    }

    public static double calculateProfit(List<Flavor> flavors, DrinkSize size) {
        double cost = calculateCost(flavors, size.getSizeMl());
        double price = calculatePrice(flavors, size);
        return price - cost;
    }
}
