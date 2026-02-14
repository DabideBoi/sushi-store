package com.sushigame;

import com.sushigame.model.Game;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Main entry point for the Sushi Bar Simulator game.
 * This class starts the JavaFX application and loads the first screen.
 */
public class Main extends Application {
    
    // The main window of our application
    private static Stage primaryStage;
    
    // The game instance that holds all game data
    private static Game game;

    /**
     * This method is called when the application starts.
     * It sets up the window and loads the first screen.
     */
    @Override
    public void start(Stage stage) {
        try {
            // Save the stage so other classes can access it
            primaryStage = stage;
            
            // Create a new game
            game = new Game();
            
            // Load the ordering screen (first screen)
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("/com/sushigame/ordering.fxml"));
            Parent root = loader.load();
            
            // Create the scene with our FXML content
            Scene scene = new Scene(root, 800, 600);
            
            // Add our CSS stylesheet
            scene.getStylesheets().add(
                getClass().getResource("/com/sushigame/styles.css").toExternalForm()
            );
            
            // Set up the window
            stage.setTitle("Sushi Bar Simulator");
            stage.setScene(scene);
            stage.setResizable(false);
            
            // Show the window
            stage.show();
            
            System.out.println("Game started successfully!");
            
        } catch (Exception e) {
            System.out.println("Error starting the game: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Get the main stage (window) of the application.
     * Used by controllers to switch screens.
     */
    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    /**
     * Get the game instance.
     * Used by controllers to access game data.
     */
    public static Game getGame() {
        return game;
    }

    /**
     * Helper method to load a new screen.
     * Makes it easy for controllers to switch between screens.
     */
    public static void loadScreen(String fxmlFile) {
        try {
            // Load the FXML file
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(Main.class.getResource("/com/sushigame/" + fxmlFile));
            Parent root = loader.load();
            
            // Create a new scene
            Scene scene = new Scene(root, 800, 600);
            
            // Add our CSS stylesheet
            scene.getStylesheets().add(
                Main.class.getResource("/com/sushigame/styles.css").toExternalForm()
            );
            
            // Set the new scene on the stage
            primaryStage.setScene(scene);
            
        } catch (Exception e) {
            System.out.println("Error loading screen: " + fxmlFile);
            e.printStackTrace();
        }
    }

    /**
     * Main method - entry point of the application.
     */
    public static void main(String[] args) {
        launch(args);
    }
}
