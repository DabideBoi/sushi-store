package com.sushigame.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * The main game class that manages everything.
 * This is like the "brain" of our sushi bar game.
 */
public class Game {
    
    // How much money the player has
    private int playerMoney;
    
    // The customer currently at the counter
    private Customer currentCustomer;
    
    // All our ingredients stored by name
    private Map<String, Ingredient> ingredients;
    
    // What state the game is in
    private GameState currentState;
    
    // The ingredients the player has selected for the current sushi
    private List<String> selectedIngredients;
    
    // Is the sushi prepared and ready to serve?
    private boolean sushiPrepared;
    
    // How many customers we've served
    private int customersServed;
    
    // Random number generator for picking random customers/orders
    private Random random;
    
    // List of customer names to pick from
    private String[] customerNames = {
        "Tanaka", "Yamamoto", "Suzuki", "Watanabe", "Sato",
        "Takahashi", "Kobayashi", "Nakamura", "Ito", "Kato"
    };

    // Starting money
    private static final int STARTING_MONEY = 50;

    /**
     * Create a new game.
     * Sets up all the ingredients and starts fresh.
     */
    public Game() {
        this.playerMoney = STARTING_MONEY;
        this.currentState = GameState.ORDERING;
        this.selectedIngredients = new ArrayList<>();
        this.sushiPrepared = false;
        this.customersServed = 0;
        this.random = new Random();
        
        // Set up all our ingredients
        setupIngredients();
        
        // Generate the first customer
        generateNewCustomer();
    }

    /**
     * Set up all the ingredients with their stock and costs.
     */
    private void setupIngredients() {
        ingredients = new HashMap<>();
        
        // Add each ingredient with: name, max stock, restock cost
        ingredients.put("Rice", new Ingredient("Rice", 20, 2));
        ingredients.put("Salmon", new Ingredient("Salmon", 15, 5));
        ingredients.put("Tuna", new Ingredient("Tuna", 15, 6));
        ingredients.put("Shrimp", new Ingredient("Shrimp", 15, 4));
        ingredients.put("Crab", new Ingredient("Crab", 10, 5));
        ingredients.put("Eel", new Ingredient("Eel", 10, 7));
        ingredients.put("Avocado", new Ingredient("Avocado", 15, 3));
        ingredients.put("Cucumber", new Ingredient("Cucumber", 20, 2));
        ingredients.put("Carrot", new Ingredient("Carrot", 20, 2));
        ingredients.put("Nori", new Ingredient("Nori", 20, 2));
    }

    /**
     * Generate a new random customer with a random order.
     */
    public void generateNewCustomer() {
        // Pick a random name
        String name = customerNames[random.nextInt(customerNames.length)];
        
        // Pick a random sushi type
        SushiType[] sushiTypes = SushiType.values();
        SushiType order = sushiTypes[random.nextInt(sushiTypes.length)];
        
        // Create the customer
        currentCustomer = new Customer(name, order);
    }

    /**
     * Get the current customer.
     */
    public Customer getCurrentCustomer() {
        return currentCustomer;
    }

    /**
     * Get the player's current money.
     */
    public int getPlayerMoney() {
        return playerMoney;
    }

    /**
     * Add money to the player's wallet.
     */
    public void addMoney(int amount) {
        playerMoney = playerMoney + amount;
    }

    /**
     * Spend money from the player's wallet.
     * Returns true if successful, false if not enough money.
     */
    public boolean spendMoney(int amount) {
        if (playerMoney >= amount) {
            playerMoney = playerMoney - amount;
            return true;
        }
        return false;
    }

    /**
     * Check if player can afford something.
     */
    public boolean canAfford(int amount) {
        return playerMoney >= amount;
    }

    /**
     * Get the current game state.
     */
    public GameState getCurrentState() {
        return currentState;
    }

    /**
     * Set the game state.
     */
    public void setCurrentState(GameState state) {
        this.currentState = state;
    }

    /**
     * Get an ingredient by name.
     */
    public Ingredient getIngredient(String name) {
        return ingredients.get(name);
    }

    /**
     * Get all ingredients as a list.
     */
    public List<Ingredient> getAllIngredients() {
        return new ArrayList<>(ingredients.values());
    }

    /**
     * Add an ingredient to the current selection.
     */
    public void addSelectedIngredient(String ingredientName) {
        selectedIngredients.add(ingredientName);
    }

    /**
     * Get the list of selected ingredients.
     */
    public List<String> getSelectedIngredients() {
        return selectedIngredients;
    }

    /**
     * Clear all selected ingredients.
     */
    public void clearSelectedIngredients() {
        selectedIngredients.clear();
        sushiPrepared = false;
    }

    /**
     * Mark the sushi as prepared.
     */
    public void prepareSushi() {
        sushiPrepared = true;
    }

    /**
     * Check if sushi is prepared.
     */
    public boolean isSushiPrepared() {
        return sushiPrepared;
    }

    /**
     * Check if the selected ingredients match the order.
     * Returns true if the order is correct.
     */
    public boolean checkOrder() {
        if (currentCustomer == null) {
            return false;
        }
        
        // Get what the customer ordered
        List<String> required = currentCustomer.getOrder().getRequiredIngredients();
        
        // Make copies so we can sort them
        List<String> requiredSorted = new ArrayList<>(required);
        List<String> selectedSorted = new ArrayList<>(selectedIngredients);
        
        // Sort both lists so order doesn't matter
        Collections.sort(requiredSorted);
        Collections.sort(selectedSorted);
        
        // Check if they match
        return requiredSorted.equals(selectedSorted);
    }

    /**
     * Calculate how much money we earn for this order.
     * Includes bonus for remaining patience.
     */
    public int calculatePayment() {
        if (currentCustomer == null) {
            return 0;
        }
        
        // Base price of the sushi
        int basePrice = currentCustomer.getOrder().getBasePrice();
        
        // Bonus based on patience (up to 50% extra)
        int patiencePercent = currentCustomer.getPatiencePercent();
        int bonus = (basePrice * patiencePercent) / 200;  // 50% of base * patience%
        
        return basePrice + bonus;
    }

    /**
     * Serve the sushi and handle the result.
     * Returns the payment amount (0 if wrong order).
     */
    public int serveSushi() {
        int payment = 0;
        
        if (checkOrder()) {
            // Correct order! Calculate payment
            payment = calculatePayment();
            addMoney(payment);
            customersServed = customersServed + 1;
        }
        
        // Clear selection and get ready for next customer
        clearSelectedIngredients();
        generateNewCustomer();
        
        return payment;
    }

    /**
     * Get how many customers we've served.
     */
    public int getCustomersServed() {
        return customersServed;
    }

    /**
     * Restock an ingredient if we can afford it.
     * Returns true if successful.
     */
    public boolean restockIngredient(String ingredientName) {
        Ingredient ingredient = ingredients.get(ingredientName);
        
        if (ingredient == null) {
            return false;
        }
        
        int cost = ingredient.getRestockCost();
        
        if (spendMoney(cost)) {
            ingredient.restock();
            return true;
        }
        
        return false;
    }

    /**
     * Use an ingredient (decrease its stock by 1).
     * Returns true if successful.
     */
    public boolean useIngredient(String ingredientName) {
        Ingredient ingredient = ingredients.get(ingredientName);
        
        if (ingredient != null && ingredient.isAvailable()) {
            return ingredient.useOne();
        }
        
        return false;
    }
}
