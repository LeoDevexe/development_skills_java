package com.vendor.model;


public enum DrinkSize {
    SMALL("Small", 200),    // 200ml
    MEDIUM("Medium", 300),  // 300ml (default size)
    LARGE("Large", 400);    // 400ml

    private final String name;
    private final int sizeMl;

    DrinkSize(String name, int sizeMl) {
        this.name = name;
        this.sizeMl = sizeMl;
    }

    public String getName() {
        return name;
    }

    public int getSizeMl() {
        return sizeMl;
    }

    public static DrinkSize getDefault() {
        return MEDIUM;
    }
}
