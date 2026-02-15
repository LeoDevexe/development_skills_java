package com.vendor.model;

import java.util.ArrayList;
import java.util.List;

public class Drink {
    private final List<Flavor> flavors;
    private final DrinkSize size;
    private final double price;

    public Drink(List<Flavor> flavors, DrinkSize size, double price) {
        this.flavors = new ArrayList<>(flavors);
        this.size = size;
        this.price = price;
    }

    public Drink(Flavor flavor, DrinkSize size, double price) {
        this.flavors = new ArrayList<>();
        this.flavors.add(flavor);
        this.size = size;
        this.price = price;
    }

    public List<Flavor> getFlavors() {
        return new ArrayList<>(flavors);
    }

    public DrinkSize getSize() {
        return size;
    }

    public double getPrice() {
        return price;
    }

    public boolean isMixed() {
        return flavors.size() > 1;
    }

    @Override
    public String toString() {
        if (flavors.size() == 1) {
            return String.format("%s %s (%dml) - $%.2f", 
                flavors.get(0).getName(), size.getName(), size.getSizeMl(), price);
        } else {
            StringBuilder flavorNames = new StringBuilder();
            for (int i = 0; i < flavors.size(); i++) {
                if (i > 0) flavorNames.append(" & ");
                flavorNames.append(flavors.get(i).getName());
            }
            return String.format("%s Mixed %s (%dml) - $%.2f", 
                flavorNames.toString(), size.getName(), size.getSizeMl(), price);
        }
    }
}
