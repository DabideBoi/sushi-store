package com.sushigame.controller;

import com.sushigame.Main;
import com.sushigame.model.Game;
import com.sushigame.model.GameState;
import com.sushigame.model.Ingredient;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

/**
 * Controller for the Restocking Screen.
 * This is where we buy more ingredients.
 */
public class RestockingController {
    
    // Currency display
    @FXML private Label currencyLabel;
    
    // Stock labels for each ingredient
    @FXML private Label riceStockLabel;
    @FXML private Label salmonStockLabel;
    @FXML private Label tunaStockLabel;
    @FXML private Label shrimpStockLabel;
    @FXML private Label crabStockLabel;
    @FXML private Label eelStockLabel;
    @FXML private Label avocadoStockLabel;
    @FXML private Label cucumberStockLabel;
    @FXML private Label carrotStockLabel;
    @FXML private Label noriStockLabel;
    
    // Restock buttons for each ingredient
    @FXML private Button riceRestockButton;
    @FXML private Button salmonRestockButton;
    @FXML private Button tunaRestockButton;
    @FXML private Button shrimpRestockButton;
    @FXML private Button crabRestockButton;
    @FXML private Button eelRestockButton;
    @FXML private Button avocadoRestockButton;
    @FXML private Button cucumberRestockButton;
    @FXML private Button carrotRestockButton;
    @FXML private Button noriRestockButton;
    
    // Back button
    @FXML private Button backButton;
    
    // Game instance
    private Game game;
    
    // Remember where we came from
    private GameState previousState;

    /**
     * Called when the FXML is loaded.
     */
    @FXML
    public void initialize() {
        game = Main.getGame();
        
        // Remember the previous state (so we know where to go back to)
        previousState = game.getCurrentState();
        
        // Update all displays
        updateAllDisplays();
    }

    /**
     * Update all displays on the screen.
     */
    private void updateAllDisplays() {
        updateCurrencyDisplay();
        updateAllStockDisplays();
    }

    /**
     * Update the currency display.
     */
    private void updateCurrencyDisplay() {
        currencyLabel.setText("$" + game.getPlayerMoney());
    }

    /**
     * Update all stock displays.
     */
    private void updateAllStockDisplays() {
        updateSingleStockDisplay("Rice", riceStockLabel, riceRestockButton);
        updateSingleStockDisplay("Salmon", salmonStockLabel, salmonRestockButton);
        updateSingleStockDisplay("Tuna", tunaStockLabel, tunaRestockButton);
        updateSingleStockDisplay("Shrimp", shrimpStockLabel, shrimpRestockButton);
        updateSingleStockDisplay("Crab", crabStockLabel, crabRestockButton);
        updateSingleStockDisplay("Eel", eelStockLabel, eelRestockButton);
        updateSingleStockDisplay("Avocado", avocadoStockLabel, avocadoRestockButton);
        updateSingleStockDisplay("Cucumber", cucumberStockLabel, cucumberRestockButton);
        updateSingleStockDisplay("Carrot", carrotStockLabel, carrotRestockButton);
        updateSingleStockDisplay("Nori", noriStockLabel, noriRestockButton);
    }

    /**
     * Update a single ingredient's stock display.
     */
    private void updateSingleStockDisplay(String ingredientName, Label stockLabel, Button restockButton) {
        Ingredient ingredient = game.getIngredient(ingredientName);
        
        if (ingredient != null) {
            int current = ingredient.getCurrentStock();
            int max = ingredient.getMaxStock();
            
            // Update the stock label
            stockLabel.setText("Stock: " + current + "/" + max);
            
            // Disable button if already at max stock
            restockButton.setDisable(current >= max);
            
            // Change color based on stock level
            if (current == 0) {
                stockLabel.setStyle("-fx-text-fill: red;");
            } else if (current < max / 2) {
                stockLabel.setStyle("-fx-text-fill: orange;");
            } else {
                stockLabel.setStyle("-fx-text-fill: green;");
            }
        }
    }

    /**
     * Handle clicking a restock button.
     */
    @FXML
    private void handleRestock(ActionEvent event) {
        // Figure out which button was clicked
        Button clickedButton = (Button) event.getSource();
        String ingredientName = getIngredientNameFromButton(clickedButton);
        
        if (ingredientName != null) {
            Ingredient ingredient = game.getIngredient(ingredientName);
            
            if (ingredient != null) {
                int cost = ingredient.getRestockCost();
                
                // Check if we can afford it
                if (game.canAfford(cost)) {
                    // Try to restock
                    if (game.restockIngredient(ingredientName)) {
                        System.out.println("Restocked " + ingredientName + " for $" + cost);
                        
                        // Update displays
                        updateAllDisplays();
                    }
                } else {
                    // Not enough money
                    Alert alert = new Alert(Alert.AlertType.WARNING);
                    alert.setTitle("Not Enough Money");
                    alert.setHeaderText("Cannot afford to restock!");
                    alert.setContentText(
                        "You need $" + cost + " to restock " + ingredientName + ".\n" +
                        "You only have $" + game.getPlayerMoney() + "."
                    );
                    alert.showAndWait();
                }
            }
        }
    }

    /**
     * Get the ingredient name from a button.
     */
    private String getIngredientNameFromButton(Button button) {
        if (button == riceRestockButton) return "Rice";
        if (button == salmonRestockButton) return "Salmon";
        if (button == tunaRestockButton) return "Tuna";
        if (button == shrimpRestockButton) return "Shrimp";
        if (button == crabRestockButton) return "Crab";
        if (button == eelRestockButton) return "Eel";
        if (button == avocadoRestockButton) return "Avocado";
        if (button == cucumberRestockButton) return "Cucumber";
        if (button == carrotRestockButton) return "Carrot";
        if (button == noriRestockButton) return "Nori";
        return null;
    }

    /**
     * Handle the Back button.
     */
    @FXML
    private void handleBack(ActionEvent event) {
        // Go back to the ordering screen
        // (In a more complete version, we'd go back to wherever we came from)
        game.setCurrentState(GameState.ORDERING);
        Main.loadScreen("ordering.fxml");
    }
}
