package com.vendor.model;

public class Recipe {
    // Per 100ml of drink
    private static final double BLENDED_FRUIT_PER_100ML = 50.0; // ml
    private static final double ICE_PER_100ML = 30.0; // ml
    private static final double CONDENSED_MILK_PER_100ML = 20.0; // ml
    private static final double SUGAR_PER_100ML = 8.0; // g

    public static double getBlendedFruitRequired(double drinkSizeMl) {
        return (BLENDED_FRUIT_PER_100ML / 100.0) * drinkSizeMl;
    }

    public static double getIceRequired(double drinkSizeMl) {
        return (ICE_PER_100ML / 100.0) * drinkSizeMl;
    }

    public static double getCondensedMilkRequired(double drinkSizeMl) {
        return (CONDENSED_MILK_PER_100ML / 100.0) * drinkSizeMl;
    }

    public static double getSugarRequired(double drinkSizeMl) {
        return (SUGAR_PER_100ML / 100.0) * drinkSizeMl;
    }

    public static double getRawFruitRequired(Flavor flavor, double drinkSizeMl) {
        double blendedFruitRequired = getBlendedFruitRequired(drinkSizeMl);
        // Convert blended fruit ml to raw fruit grams
        return (flavor.getGramsPer100ml() / 100.0) * blendedFruitRequired;
    }
}
