package com.sushigame.model;

/**
 * Represents a customer who wants to order sushi.
 * Each customer has a name, what they want to order, and patience.
 */
public class Customer {
    
    // The customer's name
    private String name;
    
    // What type of sushi they want
    private SushiType order;
    
    // How patient they are (starts at 100, goes down over time)
    private int patience;
    
    // The maximum patience (usually 100)
    private int maxPatience;

    /**
     * Create a new customer with a name and order.
     * They start with full patience.
     */
    public Customer(String name, SushiType order) {
        this.name = name;
        this.order = order;
        this.maxPatience = 100;
        this.patience = maxPatience;
    }

    /**
     * Get the customer's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Get what sushi they ordered.
     */
    public SushiType getOrder() {
        return order;
    }

    /**
     * Get their current patience level.
     */
    public int getPatience() {
        return patience;
    }

    /**
     * Get their maximum patience.
     */
    public int getMaxPatience() {
        return maxPatience;
    }

    /**
     * Decrease their patience by a certain amount.
     * Used when time passes.
     */
    public void decreasePatience(int amount) {
        patience = patience - amount;
        if (patience < 0) {
            patience = 0;
        }
    }

    /**
     * Check if the customer is still patient (patience > 0).
     */
    public boolean isPatient() {
        return patience > 0;
    }

    /**
     * Get patience as a percentage (0-100).
     */
    public int getPatiencePercent() {
        return (patience * 100) / maxPatience;
    }

    /**
     * Get a nice description of what they ordered.
     */
    public String getOrderDescription() {
        return "I would like a " + order.getDisplayName() + ", please!";
    }
}
