package com.sushigame.controller;

import com.sushigame.Main;
import com.sushigame.model.Customer;
import com.sushigame.model.Game;
import com.sushigame.model.GameState;
import com.sushigame.model.Ingredient;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.util.Duration;

import java.util.List;

/**
 * Controller for the Preparation Screen.
 * This is where we make the sushi by selecting ingredients.
 */
public class PreparationController {
    
    // Top bar elements
    @FXML private Label patienceLabel;
    @FXML private ProgressBar patienceBar;
    @FXML private Button receiptButton;
    @FXML private Label currencyLabel;
    @FXML private Button serveButton;
    
    // Ingredient buttons
    @FXML private Button riceButton;
    @FXML private Button salmonButton;
    @FXML private Button tunaButton;
    @FXML private Button shrimpButton;
    @FXML private Button crabButton;
    @FXML private Button eelButton;
    @FXML private Button avocadoButton;
    @FXML private Button cucumberButton;
    @FXML private Button carrotButton;
    @FXML private Button noriButton;
    
    // Stock labels
    @FXML private Label riceStock;
    @FXML private Label salmonStock;
    @FXML private Label tunaStock;
    @FXML private Label shrimpStock;
    @FXML private Label crabStock;
    @FXML private Label eelStock;
    @FXML private Label avocadoStock;
    @FXML private Label cucumberStock;
    @FXML private Label carrotStock;
    @FXML private Label noriStock;
    
    // Preparation area
    @FXML private Label preparationMatLabel;
    @FXML private Button clearButton;
    @FXML private Button prepareButton;
    @FXML private Button restockButton;
    @FXML private Button backButton;
    
    // Game instance
    private Game game;
    
    // Patience timer
    private Timeline patienceTimer;

    /**
     * Called when the FXML is loaded.
     */
    @FXML
    public void initialize() {
        game = Main.getGame();
        
        // Update all displays
        updateAllDisplays();
        
        // Start patience timer
        startPatienceTimer();
    }

    /**
     * Update all the displays on the screen.
     */
    private void updateAllDisplays() {
        updateCurrencyDisplay();
        updatePatienceDisplay();
        updateStockDisplays();
        updatePreparationMat();
        updateServeButton();
    }

    /**
     * Update the currency display.
     */
    private void updateCurrencyDisplay() {
        currencyLabel.setText("$" + game.getPlayerMoney());
    }

    /**
     * Update the patience display.
     */
    private void updatePatienceDisplay() {
        Customer customer = game.getCurrentCustomer();
        
        if (customer != null) {
            int patiencePercent = customer.getPatiencePercent();
            patienceLabel.setText("Patience: " + patiencePercent + "%");
            patienceBar.setProgress(patiencePercent / 100.0);
            
            // Change color based on patience level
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
     * Update all the stock displays for ingredients.
     */
    private void updateStockDisplays() {
        // Update each ingredient's stock display
        updateSingleStock("Rice", riceStock, riceButton);
        updateSingleStock("Salmon", salmonStock, salmonButton);
        updateSingleStock("Tuna", tunaStock, tunaButton);
        updateSingleStock("Shrimp", shrimpStock, shrimpButton);
        updateSingleStock("Crab", crabStock, crabButton);
        updateSingleStock("Eel", eelStock, eelButton);
        updateSingleStock("Avocado", avocadoStock, avocadoButton);
        updateSingleStock("Cucumber", cucumberStock, cucumberButton);
        updateSingleStock("Carrot", carrotStock, carrotButton);
        updateSingleStock("Nori", noriStock, noriButton);
    }

    /**
     * Update a single ingredient's stock display.
     */
    private void updateSingleStock(String ingredientName, Label stockLabel, Button button) {
        Ingredient ingredient = game.getIngredient(ingredientName);
        
        if (ingredient != null) {
            int stock = ingredient.getCurrentStock();
            stockLabel.setText(String.valueOf(stock));
            
            // Disable button if out of stock
            button.setDisable(stock <= 0);
            
            // Change color if low stock
            if (stock == 0) {
                stockLabel.setStyle("-fx-text-fill: red;");
            } else if (stock <= 5) {
                stockLabel.setStyle("-fx-text-fill: orange;");
            } else {
                stockLabel.setStyle("-fx-text-fill: black;");
            }
        }
    }

    /**
     * Update the preparation mat display.
     */
    private void updatePreparationMat() {
        List<String> selected = game.getSelectedIngredients();
        
        if (selected.isEmpty()) {
            preparationMatLabel.setText("Click ingredients to add them here...");
        } else {
            // Join all selected ingredients with " + "
            String ingredientList = String.join(" + ", selected);
            preparationMatLabel.setText(ingredientList);
        }
    }

    /**
     * Update the serve button state.
     */
    private void updateServeButton() {
        // Enable serve button only if sushi is prepared
        serveButton.setDisable(!game.isSushiPrepared());
    }

    /**
     * Start the patience timer.
     */
    private void startPatienceTimer() {
        patienceTimer = new Timeline(
            new KeyFrame(Duration.seconds(1), event -> {
                Customer customer = game.getCurrentCustomer();
                
                if (customer != null && customer.isPatient()) {
                    customer.decreasePatience(2);
                    updatePatienceDisplay();
                    
                    if (!customer.isPatient()) {
                        handleCustomerLeft();
                    }
                }
            })
        );
        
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
     * Handle when customer leaves due to no patience.
     */
    private void handleCustomerLeft() {
        stopPatienceTimer();
        
        // Show message
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Customer Left!");
        alert.setHeaderText("The customer ran out of patience!");
        alert.setContentText("They left without ordering. A new customer is waiting.");
        alert.showAndWait();
        
        // Clear selection and go back to ordering
        game.clearSelectedIngredients();
        game.generateNewCustomer();
        game.setCurrentState(GameState.ORDERING);
        Main.loadScreen("ordering.fxml");
    }

    /**
     * Handle clicking an ingredient button.
     */
    @FXML
    private void handleIngredientClick(ActionEvent event) {
        // Don't allow adding more ingredients if sushi is already prepared
        if (game.isSushiPrepared()) {
            return;
        }
        
        // Figure out which button was clicked
        Button clickedButton = (Button) event.getSource();
        String ingredientName = getIngredientNameFromButton(clickedButton);
        
        if (ingredientName != null) {
            // Try to use the ingredient
            if (game.useIngredient(ingredientName)) {
                // Add to selection
                game.addSelectedIngredient(ingredientName);
                
                // Update displays
                updateStockDisplays();
                updatePreparationMat();
                
                System.out.println("Added " + ingredientName);
            } else {
                System.out.println("Out of " + ingredientName + "!");
            }
        }
    }

    /**
     * Get the ingredient name from a button.
     */
    private String getIngredientNameFromButton(Button button) {
        if (button == riceButton) return "Rice";
        if (button == salmonButton) return "Salmon";
        if (button == tunaButton) return "Tuna";
        if (button == shrimpButton) return "Shrimp";
        if (button == crabButton) return "Crab";
        if (button == eelButton) return "Eel";
        if (button == avocadoButton) return "Avocado";
        if (button == cucumberButton) return "Cucumber";
        if (button == carrotButton) return "Carrot";
        if (button == noriButton) return "Nori";
        return null;
    }

    /**
     * Handle the View Receipt button.
     */
    @FXML
    private void handleViewReceipt(ActionEvent event) {
        Customer customer = game.getCurrentCustomer();
        
        if (customer != null) {
            // Show the order details
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Order Receipt");
            alert.setHeaderText(customer.getOrder().getDisplayName());
            
            // Build the ingredients list
            List<String> ingredients = customer.getOrder().getRequiredIngredients();
            String ingredientList = String.join(", ", ingredients);
            
            alert.setContentText(
                "Customer: " + customer.getName() + "\n" +
                "Order: " + customer.getOrder().getDisplayName() + "\n" +
                "Required ingredients: " + ingredientList + "\n" +
                "Price: $" + customer.getOrder().getBasePrice()
            );
            
            alert.showAndWait();
        }
    }

    /**
     * Handle the Clear button.
     */
    @FXML
    private void handleClear(ActionEvent event) {
        // Note: In this simple version, cleared ingredients are lost
        game.clearSelectedIngredients();
        updatePreparationMat();
        updateServeButton();
        
        System.out.println("Cleared preparation mat");
    }

    /**
     * Handle the Prepare button.
     */
    @FXML
    private void handlePrepare(ActionEvent event) {
        // Check if we have any ingredients selected
        if (game.getSelectedIngredients().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Cannot Prepare");
            alert.setHeaderText("No ingredients selected!");
            alert.setContentText("Please add some ingredients first.");
            alert.showAndWait();
            return;
        }
        
        // Mark sushi as prepared
        game.prepareSushi();
        updateServeButton();
        
        // Disable ingredient buttons
        disableIngredientButtons();
        
        System.out.println("Sushi prepared! Ready to serve.");
    }

    /**
     * Disable all ingredient buttons.
     */
    private void disableIngredientButtons() {
        riceButton.setDisable(true);
        salmonButton.setDisable(true);
        tunaButton.setDisable(true);
        shrimpButton.setDisable(true);
        crabButton.setDisable(true);
        eelButton.setDisable(true);
        avocadoButton.setDisable(true);
        cucumberButton.setDisable(true);
        carrotButton.setDisable(true);
        noriButton.setDisable(true);
    }

    /**
     * Handle the Serve button.
     */
    @FXML
    private void handleServe(ActionEvent event) {
        stopPatienceTimer();
        
        // Check if order is correct
        boolean isCorrect = game.checkOrder();
        
        if (isCorrect) {
            // Calculate and add payment
            int payment = game.serveSushi();
            
            // Show success message
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Order Complete!");
            alert.setHeaderText("Great job!");
            alert.setContentText("The customer loved their sushi!\nYou earned $" + payment);
            alert.showAndWait();
        } else {
            // Wrong order
            game.clearSelectedIngredients();
            game.generateNewCustomer();
            
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Wrong Order!");
            alert.setHeaderText("That wasn't what they ordered!");
            alert.setContentText("The customer left unhappy. No payment received.");
            alert.showAndWait();
        }
        
        // Go back to ordering screen
        game.setCurrentState(GameState.ORDERING);
        Main.loadScreen("ordering.fxml");
    }

    /**
     * Handle the Restock button.
     */
    @FXML
    private void handleGoToRestock(ActionEvent event) {
        stopPatienceTimer();
        game.setCurrentState(GameState.RESTOCKING);
        Main.loadScreen("restocking.fxml");
    }

    /**
     * Handle the Back button.
     */
    @FXML
    private void handleBack(ActionEvent event) {
        stopPatienceTimer();
        
        // Clear any selected ingredients
        game.clearSelectedIngredients();
        
        // Go back to ordering
        game.setCurrentState(GameState.ORDERING);
        Main.loadScreen("ordering.fxml");
    }
}
