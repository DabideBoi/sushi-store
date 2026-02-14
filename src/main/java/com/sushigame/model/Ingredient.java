package com.sushigame.model;

/**
 * Represents an ingredient in our sushi bar.
 * Each ingredient has a name, stock amount, and cost to restock.
 */
public class Ingredient {
    
    // The name of this ingredient (like "Rice" or "Salmon")
    private String name;
    
    // How many of this ingredient we currently have
    private int currentStock;
    
    // The maximum amount we can store
    private int maxStock;
    
    // How much it costs to refill this ingredient
    private int restockCost;

    /**
     * Create a new ingredient.
     * It starts fully stocked.
     */
    public Ingredient(String name, int maxStock, int restockCost) {
        this.name = name;
        this.maxStock = maxStock;
        this.currentStock = maxStock;  // Start with full stock
        this.restockCost = restockCost;
    }

    /**
     * Get the name of this ingredient.
     */
    public String getName() {
        return name;
    }

    /**
     * Get how many we have in stock right now.
     */
    public int getCurrentStock() {
        return currentStock;
    }

    /**
     * Get the maximum we can hold.
     */
    public int getMaxStock() {
        return maxStock;
    }

    /**
     * Get how much it costs to restock.
     */
    public int getRestockCost() {
        return restockCost;
    }

    /**
     * Use one of this ingredient.
     * Returns true if we had enough, false if we're out of stock.
     */
    public boolean useOne() {
        if (currentStock > 0) {
            currentStock = currentStock - 1;
            return true;  // Successfully used one
        }
        return false;  // Out of stock!
    }

    /**
     * Refill this ingredient back to maximum.
     */
    public void restock() {
        currentStock = maxStock;
    }

    /**
     * Check if we have any of this ingredient left.
     */
    public boolean isAvailable() {
        return currentStock > 0;
    }

    /**
     * Check if this ingredient needs restocking.
     */
    public boolean needsRestock() {
        return currentStock < maxStock;
    }
}
