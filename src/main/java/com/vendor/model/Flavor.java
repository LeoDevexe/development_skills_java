package com.vendor.model;

public enum Flavor {
    STRAWBERRY("Strawberry", 100),  // 100g per 100ml
    BANANA("Banana", 120),          // 120g per 100ml
    MANGO("Mango", 140);            // 140g per 100ml

    private final String name;
    private final int gramsPer100ml; // grams of fruit needed per 100ml of blended fruit

    Flavor(String name, int gramsPer100ml) {
        this.name = name;
        this.gramsPer100ml = gramsPer100ml;
    }

    public String getName() {
        return name;
    }

    public int getGramsPer100ml() {
        return gramsPer100ml;
    }
}
