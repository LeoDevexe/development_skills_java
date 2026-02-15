package com.vendor.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class Inventory {
    private final Map<String, Ingredient> ingredients;
    private static final int WARNING_THRESHOLD_DRINKS = 4;

    public Inventory() {
        this.ingredients = new HashMap<>();
        initializeInventory();
    }


    private void initializeInventory() {
        // Raw fruits (in grams)
        ingredients.put("strawberries", new Ingredient("Strawberries", 5000.0, "g"));
        ingredients.put("bananas", new Ingredient("Bananas", 6000.0, "g"));
        ingredients.put("mangoes", new Ingredient("Mangoes", 7000.0, "g"));
        
        // Other ingredients
        ingredients.put("ice", new Ingredient("Ice", 10000.0, "ml"));
        ingredients.put("condensedMilk", new Ingredient("Condensed Milk", 5000.0, "ml"));
        ingredients.put("sugar", new Ingredient("Sugar", 2000.0, "g"));
    }


    public Ingredient getIngredient(String name) {
        return ingredients.get(name);
    }

    public Map<String, Ingredient> getAllIngredients() {
        return new HashMap<>(ingredients);
    }

    public boolean hasEnoughIngredients(List<Flavor> flavors, double sizeMl) {
        // Check each flavor's raw fruit requirement
        for (Flavor flavor : flavors) {
            String fruitName = getFruitName(flavor);
            Ingredient fruit = ingredients.get(fruitName);
            double requiredFruit = Recipe.getRawFruitRequired(flavor, sizeMl);
            
            if (fruit == null || !fruit.hasEnough(requiredFruit)) {
                return false;
            }
        }

        // Check other ingredients (ice, condensed milk, sugar)
        double requiredIce = Recipe.getIceRequired(sizeMl);
        double requiredMilk = Recipe.getCondensedMilkRequired(sizeMl);
        double requiredSugar = Recipe.getSugarRequired(sizeMl);

        return ingredients.get("ice").hasEnough(requiredIce) &&
               ingredients.get("condensedMilk").hasEnough(requiredMilk) &&
               ingredients.get("sugar").hasEnough(requiredSugar);
    }


    public boolean reduceInventoryForDrink(List<Flavor> flavors, double sizeMl) {
        if (!hasEnoughIngredients(flavors, sizeMl)) {
            return false;
        }

        // Reduce raw fruits
        for (Flavor flavor : flavors) {
            String fruitName = getFruitName(flavor);
            Ingredient fruit = ingredients.get(fruitName);
            double requiredFruit = Recipe.getRawFruitRequired(flavor, sizeMl);
            fruit.reduceQuantity(requiredFruit);
        }

        // Reduce other ingredients
        ingredients.get("ice").reduceQuantity(Recipe.getIceRequired(sizeMl));
        ingredients.get("condensedMilk").reduceQuantity(Recipe.getCondensedMilkRequired(sizeMl));
        ingredients.get("sugar").reduceQuantity(Recipe.getSugarRequired(sizeMl));

        return true;
    }

    private String getFruitName(Flavor flavor) {
        switch (flavor) {
            case STRAWBERRY:
                return "strawberries";
            case BANANA:
                return "bananas";
            case MANGO:
                return "mangoes";
            default:
                throw new IllegalArgumentException("Unknown flavor: " + flavor);
        }
    }

    public List<String> getLowStockWarnings(double sizeMl) {
        List<String> warnings = new java.util.ArrayList<>();
        double thresholdFor4Drinks = sizeMl * 4;

        // Check each fruit
        for (Flavor flavor : Flavor.values()) {
            String fruitName = getFruitName(flavor);
            Ingredient fruit = ingredients.get(fruitName);
            double requiredFor4Drinks = Recipe.getRawFruitRequired(flavor, thresholdFor4Drinks);
            
            if (fruit.getQuantity() < requiredFor4Drinks) {
                warnings.add(fruit.getName());
            }
        }

        // Check other ingredients
        double requiredIce = Recipe.getIceRequired(thresholdFor4Drinks);
        double requiredMilk = Recipe.getCondensedMilkRequired(thresholdFor4Drinks);
        double requiredSugar = Recipe.getSugarRequired(thresholdFor4Drinks);

        if (ingredients.get("ice").getQuantity() < requiredIce) {
            warnings.add("Ice");
        }
        if (ingredients.get("condensedMilk").getQuantity() < requiredMilk) {
            warnings.add("Condensed Milk");
        }
        if (ingredients.get("sugar").getQuantity() < requiredSugar) {
            warnings.add("Sugar");
        }

        return warnings;
    }

    public void displayInventory() {
        System.out.println("\n=== Current Inventory ===");
        for (Ingredient ingredient : ingredients.values()) {
            System.out.println(ingredient);
        }
        System.out.println();
    }
}
