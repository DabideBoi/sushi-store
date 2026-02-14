package com.sushigame.controller;

import com.sushigame.Main;
import com.sushigame.model.Customer;
import com.sushigame.model.Game;
import com.sushigame.model.GameState;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.util.Duration;

/**
 * Controller for the Ordering Screen.
 * This is where customers arrive and place their orders.
 */
public class OrderingController {
    
    // FXML elements - these connect to the FXML file
    @FXML
    private Label currencyLabel;
    
    @FXML
    private Label orderLabel;
    
    @FXML
    private Label customerNameLabel;
    
    @FXML
    private Label patienceLabel;
    
    @FXML
    private ProgressBar patienceBar;
    
    @FXML
    private Button acceptOrderButton;
    
    @FXML
    private Button restockButton;
    
    @FXML
    private Label customersServedLabel;
    
    // The game instance
    private Game game;
    
    // Timer for decreasing patience
    private Timeline patienceTimer;

    /**
     * Called automatically when the FXML is loaded.
     * Sets up the screen with current game data.
     */
    @FXML
    public void initialize() {
        // Get the game instance
        game = Main.getGame();
        
        // Update the display
        updateDisplay();
        
        // Start the patience timer
        startPatienceTimer();
    }

    /**
     * Update all the labels and displays on the screen.
     */
    private void updateDisplay() {
        // Update currency display
        currencyLabel.setText("$" + game.getPlayerMoney());
        
        // Update customers served
        customersServedLabel.setText(String.valueOf(game.getCustomersServed()));
        
        // Get the current customer
        Customer customer = game.getCurrentCustomer();
        
        if (customer != null) {
            // Show customer name
            customerNameLabel.setText(customer.getName());
            
            // Show what they ordered
            orderLabel.setText(customer.getOrderDescription());
            
            // Update patience display
            updatePatienceDisplay();
        } else {
            // No customer - show waiting message
            customerNameLabel.setText("Waiting...");
            orderLabel.setText("No customer at the moment");
            patienceLabel.setText("Patience: --");
            patienceBar.setProgress(0);
        }
    }

    /**
     * Update just the patience display.
     */
    private void updatePatienceDisplay() {
        Customer customer = game.getCurrentCustomer();
        
        if (customer != null) {
            int patiencePercent = customer.getPatiencePercent();
            patienceLabel.setText("Patience: " + patiencePercent + "%");
            patienceBar.setProgress(patiencePercent / 100.0);
            
            // Change color if patience is low
            if (patiencePercent < 30) {
                patienceLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
            } else if (patiencePercent < 60) {
                patienceLabel.setStyle("-fx-text-fill: orange; -fx-font-weight: bold;");
            } else {
                patienceLabel.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
            }
        }
    }

    /**
     * Start the timer that decreases customer patience.
     */
    private void startPatienceTimer() {
        // Create a timer that runs every second
        patienceTimer = new Timeline(
            new KeyFrame(Duration.seconds(1), event -> {
                Customer customer = game.getCurrentCustomer();
                
                if (customer != null && customer.isPatient()) {
                    // Decrease patience by 2 each second
                    customer.decreasePatience(2);
                    updatePatienceDisplay();
                    
                    // Check if customer ran out of patience
                    if (!customer.isPatient()) {
                        handleCustomerLeft();
                    }
                }
            })
        );
        
        // Run forever (until we stop it)
        patienceTimer.setCycleCount(Timeline.INDEFINITE);
        patienceTimer.play();
    }

    /**
     * Stop the patience timer.
     */
    private void stopPatienceTimer() {
        if (patienceTimer != null) {
            patienceTimer.stop();
        }
    }

    /**
     * Handle when a customer leaves because they ran out of patience.
     */
    private void handleCustomerLeft() {
        System.out.println("Customer left - out of patience!");
        
        // Generate a new customer
        game.generateNewCustomer();
        
        // Update the display
        updateDisplay();
    }

    /**
     * Handle the Accept Order button click.
     * Takes us to the preparation screen.
     */
    @FXML
    private void handleAcceptOrder(ActionEvent event) {
        // Check if there's a customer
        if (game.getCurrentCustomer() == null) {
            System.out.println("No customer to accept order from!");
            return;
        }
        
        // Stop the patience timer (we'll restart it in preparation screen)
        stopPatienceTimer();
        
        // Change game state
        game.setCurrentState(GameState.PREPARING);
        
        // Load the preparation screen
        Main.loadScreen("preparation.fxml");
    }

    /**
     * Handle the Restock button click.
     * Takes us to the restocking screen.
     */
    @FXML
    private void handleGoToRestock(ActionEvent event) {
        // Stop the patience timer
        stopPatienceTimer();
        
        // Change game state
        game.setCurrentState(GameState.RESTOCKING);
        
        // Load the restocking screen
        Main.loadScreen("restocking.fxml");
    }
}
