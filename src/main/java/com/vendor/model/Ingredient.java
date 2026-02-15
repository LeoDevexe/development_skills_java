package com.vendor.model;

public class Ingredient {
    private final String name;
    private double quantity;
    private final String unit; // "g" for grams, "ml" for milliliters

    public Ingredient(String name, double quantity, String unit) {
        this.name = name;
        this.quantity = quantity;
        this.unit = unit;
    }

    public String getName() {
        return name;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public String getUnit() {
        return unit;
    }

    public boolean reduceQuantity(double amount) {
        if (quantity >= amount) {
            quantity -= amount;
            return true;
        }
        return false;
    }


    public boolean hasEnough(double requiredAmount) {
        return quantity >= requiredAmount;
    }

    @Override
    public String toString() {
        return String.format("%s: %.2f %s", name, quantity, unit);
    }
}
