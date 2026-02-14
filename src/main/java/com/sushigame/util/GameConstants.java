package com.sushigame.util;

/**
 * GameConstants - Stores all game configuration values
 * This makes it easy to adjust sizes, positions, and paths in one place
 * 
 * Layout Reference:
 * - Screen 1: Sushi Preparation Screen (preparation.fxml)
 * - Screen 2: Ordering/Cashier Screen (ordering.fxml)
 * - Screen 3: Restocking Screen (restocking.fxml)
 */
public class GameConstants {
    
    // ===== WINDOW SETTINGS =====
    public static final int WINDOW_WIDTH = 800;
    public static final int WINDOW_HEIGHT = 600;
    public static final String WINDOW_TITLE = "Sushi Bar Simulator";
    
    // ===== PADDING AND SPACING =====
    public static final int DEFAULT_PADDING = 10;
    public static final int LARGE_PADDING = 20;
    public static final int DEFAULT_SPACING = 15;
    public static final int LARGE_SPACING = 30;
    
    // ===== BUTTON SIZES =====
    public static final int BUTTON_WIDTH = 100;
    public static final int BUTTON_HEIGHT = 40;
    public static final int LARGE_BUTTON_WIDTH = 150;
    public static final int LARGE_BUTTON_HEIGHT = 50;
    
    // ===== INGREDIENT BUTTON SETTINGS =====
    // Based on layout: 5 columns x 2 rows grid
    public static final int INGREDIENT_BUTTON_SIZE = 80;
    public static final int INGREDIENT_BUTTON_SPACING = 15;
    public static final int INGREDIENT_GRID_COLUMNS = 5;
    public static final int INGREDIENT_GRID_ROWS = 2;
    public static final int INGREDIENT_GRID_HGAP = 15;
    public static final int INGREDIENT_GRID_VGAP = 15;
    
    // ===== PREPARATION SCREEN LAYOUT =====
    // Based on Screen 1 layout reference
    // OrderdetailsPane (top) - contains PatiencePane, OrderPane, CustomerPane, ServePane
    public static final int ORDER_DETAILS_HEIGHT = 80;
    public static final int PATIENCE_PANE_WIDTH = 150;
    public static final int ORDER_PANE_WIDTH = 150;
    public static final int CUSTOMER_PANE_WIDTH = 150;
    public static final int SERVE_PANE_WIDTH = 100;
    
    // PreparationPane (center) - contains PreparePane and IngredientPanes
    public static final int PREP_MAT_WIDTH = 400;
    public static final int PREP_MAT_HEIGHT = 250;
    public static final int PREP_MAT_MIN_WIDTH = 500;
    public static final int PREP_MAT_MIN_HEIGHT = 60;
    
    // ===== ORDERING SCREEN LAYOUT =====
    // Based on Screen 2 layout reference
    // OrderBoxPane (top center), CustomerPane (top right)
    public static final int ORDER_BOX_WIDTH = 300;
    public static final int ORDER_BOX_HEIGHT = 100;
    public static final int CUSTOMER_PANE_HEIGHT = 200;
    
    // CashierTablePane (bottom) - large area
    public static final int CASHIER_TABLE_WIDTH = 600;
    public static final int CASHIER_TABLE_HEIGHT = 300;
    
    // AcceptPane (right side)
    public static final int ACCEPT_PANE_WIDTH = 150;
    public static final int ACCEPT_PANE_HEIGHT = 80;
    
    // ===== RESTOCKING SCREEN LAYOUT =====
    // Based on Screen 3 layout reference
    // Grid with 10 IngredientsPanes and 10 RestockPanes (5 columns x 2 rows each)
    public static final int RESTOCK_GRID_COLUMNS = 5;
    public static final int RESTOCK_GRID_ROWS = 2;
    public static final int RESTOCK_GRID_HGAP = 20;
    public static final int RESTOCK_GRID_VGAP = 20;
    public static final int RESTOCK_PANEL_MIN_WIDTH = 130;
    public static final int RESTOCK_PANEL_PADDING = 10;
    
    // ===== PROGRESS BAR SETTINGS =====
    public static final int PATIENCE_BAR_WIDTH = 100;
    public static final int PATIENCE_BAR_WIDTH_LARGE = 200;
    
    // ===== SCALES =====
    public static final double INGREDIENT_ICON_SCALE = 1.0;
    public static final double SUSHI_ICON_SCALE = 1.5;
    
    // ===== IMAGE PATHS =====
    // Base path for images
    public static final String IMAGE_BASE_PATH = "/com/sushigame/images/";
    
    // Ingredient images
    public static final String RICE_IMAGE = IMAGE_BASE_PATH + "rice.png";
    public static final String SALMON_IMAGE = IMAGE_BASE_PATH + "salmon.png";
    public static final String TUNA_IMAGE = IMAGE_BASE_PATH + "tuna.png";
    public static final String SHRIMP_IMAGE = IMAGE_BASE_PATH + "shrimp.png";
    public static final String CRAB_IMAGE = IMAGE_BASE_PATH + "crab.png";
    public static final String EEL_IMAGE = IMAGE_BASE_PATH + "eel.png";
    public static final String AVOCADO_IMAGE = IMAGE_BASE_PATH + "avocado.png";
    public static final String CUCUMBER_IMAGE = IMAGE_BASE_PATH + "cucumber.png";
    public static final String CARROT_IMAGE = IMAGE_BASE_PATH + "carrot.png";
    public static final String NORI_IMAGE = IMAGE_BASE_PATH + "nori.png";
    
    // Sushi images
    public static final String NIGIRI_IMAGE = IMAGE_BASE_PATH + "nigiri.png";
    public static final String MAKI_IMAGE = IMAGE_BASE_PATH + "maki.png";
    public static final String SASHIMI_IMAGE = IMAGE_BASE_PATH + "sashimi.png";
    public static final String TEMAKI_IMAGE = IMAGE_BASE_PATH + "temaki.png";
    
    // UI images
    public static final String CUSTOMER_IMAGE = IMAGE_BASE_PATH + "customer.png";
    public static final String PREP_MAT_IMAGE = IMAGE_BASE_PATH + "prep_mat.png";
    public static final String BACKGROUND_IMAGE = IMAGE_BASE_PATH + "background.png";
    
    // ===== FXML PATHS =====
    public static final String ORDERING_FXML = "ordering.fxml";
    public static final String PREPARATION_FXML = "preparation.fxml";
    public static final String RESTOCKING_FXML = "restocking.fxml";
    
    // ===== CSS PATHS =====
    public static final String STYLES_CSS = "styles.css";
    
    // ===== GAME TIMING =====
    public static final int CUSTOMER_PATIENCE_SECONDS = 60;
    public static final int TIMER_UPDATE_INTERVAL_MS = 1000;
    public static final int PATIENCE_DECREASE_RATE = 1; // per second
    
    // ===== GAME VALUES =====
    public static final int STARTING_MONEY = 50;
    public static final int INGREDIENT_RESTOCK_AMOUNT = 5;
    
    // Ingredient restock costs (matching current FXML values)
    public static final int RICE_RESTOCK_COST = 2;
    public static final int SALMON_RESTOCK_COST = 5;
    public static final int TUNA_RESTOCK_COST = 6;
    public static final int SHRIMP_RESTOCK_COST = 4;
    public static final int CRAB_RESTOCK_COST = 5;
    public static final int EEL_RESTOCK_COST = 7;
    public static final int AVOCADO_RESTOCK_COST = 3;
    public static final int CUCUMBER_RESTOCK_COST = 2;
    public static final int CARROT_RESTOCK_COST = 2;
    public static final int NORI_RESTOCK_COST = 2;
    
    // Initial stock amounts
    public static final int RICE_INITIAL_STOCK = 20;
    public static final int SALMON_INITIAL_STOCK = 15;
    public static final int TUNA_INITIAL_STOCK = 15;
    public static final int SHRIMP_INITIAL_STOCK = 15;
    public static final int CRAB_INITIAL_STOCK = 10;
    public static final int EEL_INITIAL_STOCK = 10;
    public static final int AVOCADO_INITIAL_STOCK = 15;
    public static final int CUCUMBER_INITIAL_STOCK = 20;
    public static final int CARROT_INITIAL_STOCK = 20;
    public static final int NORI_INITIAL_STOCK = 20;
    
    // ===== FONT SIZES =====
    public static final int FONT_SIZE_SMALL = 12;
    public static final int FONT_SIZE_NORMAL = 14;
    public static final int FONT_SIZE_LARGE = 16;
    public static final int FONT_SIZE_TITLE = 20;
    public static final int FONT_SIZE_HEADER = 24;
    
    // ===== COLORS (for reference in CSS) =====
    public static final String COLOR_SERVE_BUTTON = "#4CAF50";
    public static final String COLOR_WHITE = "white";
    
    // Private constructor to prevent instantiation
    private GameConstants() {}
}
