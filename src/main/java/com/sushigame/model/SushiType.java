package com.sushigame.model;

import java.util.Arrays;
import java.util.List;

/**
 * All the different types of sushi we can make.
 * Each sushi has a name, price, and list of ingredients needed.
 */
public enum SushiType {
    // Simple nigiri types (just rice + one fish)
    SALMON_NIGIRI("Salmon Nigiri", 5, Arrays.asList("Rice", "Salmon")),
    TUNA_NIGIRI("Tuna Nigiri", 6, Arrays.asList("Rice", "Tuna")),
    SHRIMP_NIGIRI("Shrimp Nigiri", 5, Arrays.asList("Rice", "Shrimp")),
    
    // Roll types (more ingredients)
    SALMON_ROLL("Salmon Roll", 7, Arrays.asList("Rice", "Salmon", "Nori")),
    TUNA_ROLL("Tuna Roll", 7, Arrays.asList("Rice", "Tuna", "Nori")),
    CALIFORNIA_ROLL("California Roll", 8, Arrays.asList("Rice", "Crab", "Avocado", "Cucumber", "Nori")),
    VEGETABLE_ROLL("Vegetable Roll", 6, Arrays.asList("Rice", "Avocado", "Cucumber", "Carrot", "Nori")),
    DRAGON_ROLL("Dragon Roll", 10, Arrays.asList("Rice", "Eel", "Avocado", "Cucumber", "Nori")),
    RAINBOW_ROLL("Rainbow Roll", 12, Arrays.asList("Rice", "Salmon", "Tuna", "Shrimp", "Avocado", "Nori"));

    // The name shown to the player
    private String displayName;
    
    // How much money we get for making this sushi
    private int basePrice;
    
    // What ingredients we need to make this sushi
    private List<String> requiredIngredients;

    // Constructor for each sushi type
    SushiType(String displayName, int basePrice, List<String> requiredIngredients) {
        this.displayName = displayName;
        this.basePrice = basePrice;
        this.requiredIngredients = requiredIngredients;
    }

    // Get the display name
    public String getDisplayName() {
        return displayName;
    }

    // Get the base price
    public int getBasePrice() {
        return basePrice;
    }

    // Get the list of required ingredients
    public List<String> getRequiredIngredients() {
        return requiredIngredients;
    }
}
