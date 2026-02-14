# Sushi Bar Simulator - Step-by-Step Implementation Guide

## Table of Contents
1. [Introduction](#1-introduction)
2. [Project Setup](#2-project-setup)
3. [Architecture Overview](#3-architecture-overview)
4. [Step-by-Step Implementation](#4-step-by-step-implementation)
   - [Step 1: Setting Up the Project Structure](#step-1-setting-up-the-project-structure)
   - [Step 2: Creating the Model Classes](#step-2-creating-the-model-classes)
   - [Step 3: Designing the FXML Views](#step-3-designing-the-fxml-views)
   - [Step 4: Implementing the Controllers](#step-4-implementing-the-controllers)
   - [Step 5: Wiring Everything Together in Main.java](#step-5-wiring-everything-together-in-mainjava)
   - [Step 6: Adding Styling with CSS](#step-6-adding-styling-with-css)
   - [Step 7: Testing and Debugging](#step-7-testing-and-debugging)
5. [Key Implementation Details](#5-key-implementation-details)
6. [Running the Application](#6-running-the-application)
7. [Common Pitfalls and Solutions](#7-common-pitfalls-and-solutions)
8. [Quick Reference](#8-quick-reference)

---

## 1. Introduction

This guide walks you through building a **Sushi Bar Simulator** game from scratch using JavaFX. The game follows the Model-View-Controller (MVC) pattern and demonstrates fundamental concepts of JavaFX application development including:

- FXML-based UI design
- Controller classes for handling user interactions
- Model classes for game logic and data
- CSS styling for visual appearance
- Screen navigation and state management

### What You'll Build

A simulation game where players:
- Accept customer orders for various sushi dishes
- Select ingredients to prepare sushi on a preparation mat
- Serve customers and earn money based on order accuracy and speed
- Manage ingredient inventory through a restocking system

### Prerequisites

- Java Development Kit (JDK) 17 or higher
- Maven 3.6 or higher
- An IDE (IntelliJ IDEA, Eclipse, or VS Code with Java extensions)
- Basic understanding of Java programming
- Familiarity with XML syntax (for FXML files)

---

## 2. Project Setup

### 2.1 Maven Configuration

Create a new Maven project and configure your [`pom.xml`](../pom.xml) with the following structure:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.sushigame</groupId>
    <artifactId>sushi-bar-simulator</artifactId>
    <version>1.0-SNAPSHOT</version>
    <packaging>jar</packaging>

    <name>Sushi Bar Simulator</name>
    <description>A JavaFX sushi bar simulation game</description>

    <properties>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
        <maven.compiler.source>17</maven.compiler.source>
        <maven.compiler.target>17</maven.compiler.target>
        <javafx.version>17.0.2</javafx.version>
    </properties>

    <dependencies>
        <!-- JavaFX Dependencies -->
        <dependency>
            <groupId>org.openjfx</groupId>
            <artifactId>javafx-controls</artifactId>
            <version>${javafx.version}</version>
        </dependency>
        <dependency>
            <groupId>org.openjfx</groupId>
            <artifactId>javafx-fxml</artifactId>
            <version>${javafx.version}</version>
        </dependency>
        <dependency>
            <groupId>org.openjfx</groupId>
            <artifactId>javafx-graphics</artifactId>
            <version>${javafx.version}</version>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-compiler-plugin</artifactId>
                <version>3.10.1</version>
                <configuration>
                    <source>17</source>
                    <target>17</target>
                </configuration>
            </plugin>
            <plugin>
                <groupId>org.openjfx</groupId>
                <artifactId>javafx-maven-plugin</artifactId>
                <version>0.0.8</version>
                <configuration>
                    <mainClass>com.sushigame.Main</mainClass>
                </configuration>
            </plugin>
        </plugins>
    </build>
</project>
```

### 2.2 Module Configuration

JavaFX requires a module descriptor. Create [`module-info.java`](../src/main/java/module-info.java) in `src/main/java/`:

```java
module com.sushigame {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    
    opens com.sushigame to javafx.fxml;
    opens com.sushigame.controller to javafx.fxml;
    opens com.sushigame.model to javafx.fxml;
    opens com.sushigame.util to javafx.fxml;
    
    exports com.sushigame;
    exports com.sushigame.controller;
    exports com.sushigame.model;
    exports com.sushigame.util;
}
```

**Key Points:**
- `requires` statements declare dependencies on JavaFX modules
- `opens` statements allow JavaFX to access classes via reflection (needed for FXML)
- `exports` statements make packages available to other modules

### 2.3 Project Directory Structure

```
sushi-bar-simulator/
├── pom.xml
├── src/
│   └── main/
│       ├── java/
│       │   ├── module-info.java
│       │   └── com/
│       │       └── sushigame/
│       │           ├── Main.java
│       │           ├── controller/
│       │           │   ├── OrderingController.java
│       │           │   ├── PreparationController.java
│       │           │   └── RestockingController.java
│       │           ├── model/
│       │           │   ├── Game.java
│       │           │   ├── Customer.java
│       │           │   ├── Ingredient.java
│       │           │   ├── SushiType.java
│       │           │   └── GameState.java
│       │           └── util/
│       │               └── GameConstants.java
│       └── resources/
│           └── com/
│               └── sushigame/
│                   ├── ordering.fxml
│                   ├── preparation.fxml
│                   ├── restocking.fxml
│                   ├── styles.css
│                   └── images/
│                       └── (image files)
└── docs/
    ├── technical_specification.md
    └── implementation_guide.md
```

---

## 3. Architecture Overview

### 3.1 MVC Pattern Explanation

The game follows the **Model-View-Controller (MVC)** architectural pattern:

```
┌─────────────────────────────────────────────────────────────┐
│                         USER                                 │
│                          │                                   │
│                          ▼                                   │
│  ┌─────────────────────────────────────────────────────┐   │
│  │                    VIEW (FXML)                       │   │
│  │  • ordering.fxml                                     │   │
│  │  • preparation.fxml                                  │   │
│  │  • restocking.fxml                                   │   │
│  └─────────────────────────────────────────────────────┘   │
│                          │                                   │
│                          ▼                                   │
│  ┌─────────────────────────────────────────────────────┐   │
│  │                   CONTROLLER                         │   │
│  │  • OrderingController.java                           │   │
│  │  • PreparationController.java                        │   │
│  │  • RestockingController.java                         │   │
│  └─────────────────────────────────────────────────────┘   │
│                          │                                   │
│                          ▼                                   │
│  ┌─────────────────────────────────────────────────────┐   │
│  │                     MODEL                            │   │
│  │  • Game.java (main game logic)                       │   │
│  │  • Customer.java (customer data)                     │   │
│  │  • Ingredient.java (ingredient data)                 │   │
│  │  • SushiType.java (sushi definitions)                │   │
│  │  • GameState.java (state tracking)                   │   │
│  └─────────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────────┘
```

### 3.2 Component Responsibilities

| Component | Responsibility |
|-----------|----------------|
| **Model** | Contains game data and business logic. No knowledge of UI. |
| **View** | FXML files defining the UI layout. No logic. |
| **Controller** | Handles user input, updates model, refreshes view. |

### 3.3 Screen Navigation Flow

```
┌──────────────┐     Accept Order    ┌──────────────────┐
│   ORDERING   │ ─────────────────▶  │   PREPARATION    │
│    SCREEN    │                     │      SCREEN      │
└──────────────┘                     └──────────────────┘
       │                                      │
       │ Restock                    Serve     │ Restock
       │                                      │
       ▼                                      ▼
┌──────────────────────────────────────────────────────┐
│                   RESTOCKING SCREEN                   │
└──────────────────────────────────────────────────────┘
```

---

## 4. Step-by-Step Implementation

### Step 1: Setting Up the Project Structure

#### 1.1 Create the Directory Structure

Create all the necessary directories:

```bash
mkdir -p src/main/java/com/sushigame/model
mkdir -p src/main/java/com/sushigame/controller
mkdir -p src/main/java/com/sushigame/util
mkdir -p src/main/resources/com/sushigame/images
mkdir -p docs
```

#### 1.2 Verify Maven Setup

Run the following command to ensure Maven is configured correctly:

```bash
mvn clean compile
```

If successful, you're ready to start coding!

---

### Step 2: Creating the Model Classes

Create the model classes in the order of their dependencies (simplest first).

#### 2.1 GameState Enum

Create [`GameState.java`](../src/main/java/com/sushigame/model/GameState.java):

```java
package com.sushigame.model;

/**
 * Represents the different states the game can be in.
 * Simple enum to track what screen we're on.
 */
public enum GameState {
    ORDERING,    // Customer is ordering, we're on the ordering screen
    PREPARING,   // We're making sushi on the preparation screen
    RESTOCKING,  // We're buying more ingredients on the restock screen
    GAME_OVER    // Game has ended
}
```

**Why this class?** The game needs to track which screen is active and what actions are valid. An enum provides type-safe state management.

#### 2.2 SushiType Enum

Create [`SushiType.java`](../src/main/java/com/sushigame/model/SushiType.java):

```java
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
    CALIFORNIA_ROLL("California Roll", 8, 
        Arrays.asList("Rice", "Crab", "Avocado", "Cucumber", "Nori")),
    VEGETABLE_ROLL("Vegetable Roll", 6, 
        Arrays.asList("Rice", "Avocado", "Cucumber", "Carrot", "Nori")),
    DRAGON_ROLL("Dragon Roll", 10, 
        Arrays.asList("Rice", "Eel", "Avocado", "Cucumber", "Nori")),
    RAINBOW_ROLL("Rainbow Roll", 12, 
        Arrays.asList("Rice", "Salmon", "Tuna", "Shrimp", "Avocado", "Nori"));

    private String displayName;
    private int basePrice;
    private List<String> requiredIngredients;

    SushiType(String displayName, int basePrice, List<String> requiredIngredients) {
        this.displayName = displayName;
        this.basePrice = basePrice;
        this.requiredIngredients = requiredIngredients;
    }

    public String getDisplayName() { return displayName; }
    public int getBasePrice() { return basePrice; }
    public List<String> getRequiredIngredients() { return requiredIngredients; }
}
```

**Key Design Decision:** Using an enum with fields allows us to define all sushi recipes in one place. Adding a new sushi type only requires adding a new enum constant.

#### 2.3 Ingredient Class

Create [`Ingredient.java`](../src/main/java/com/sushigame/model/Ingredient.java):

```java
package com.sushigame.model;

/**
 * Represents an ingredient in our sushi bar.
 * Each ingredient has a name, stock amount, and cost to restock.
 */
public class Ingredient {
    
    private String name;
    private int currentStock;
    private int maxStock;
    private int restockCost;

    /**
     * Create a new ingredient. Starts with full stock.
     */
    public Ingredient(String name, int maxStock, int restockCost) {
        this.name = name;
        this.maxStock = maxStock;
        this.currentStock = maxStock;  // Start fully stocked
        this.restockCost = restockCost;
    }

    // Getters
    public String getName() { return name; }
    public int getCurrentStock() { return currentStock; }
    public int getMaxStock() { return maxStock; }
    public int getRestockCost() { return restockCost; }

    /**
     * Use one of this ingredient.
     * Returns true if successful, false if out of stock.
     */
    public boolean useOne() {
        if (currentStock > 0) {
            currentStock--;
            return true;
        }
        return false;
    }

    /**
     * Refill this ingredient back to maximum.
     */
    public void restock() {
        currentStock = maxStock;
    }

    /**
     * Check if this ingredient is available.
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
```

#### 2.4 Customer Class

Create [`Customer.java`](../src/main/java/com/sushigame/model/Customer.java):

```java
package com.sushigame.model;

/**
 * Represents a customer who wants to order sushi.
 * Each customer has a name, what they want to order, and patience.
 */
public class Customer {
    
    private String name;
    private SushiType order;
    private int patience;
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

    // Getters
    public String getName() { return name; }
    public SushiType getOrder() { return order; }
    public int getPatience() { return patience; }
    public int getMaxPatience() { return maxPatience; }

    /**
     * Decrease patience by a certain amount.
     */
    public void decreasePatience(int amount) {
        patience = Math.max(0, patience - amount);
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
```

#### 2.5 Game Class (Main Game Logic)

Create [`Game.java`](../src/main/java/com/sushigame/model/Game.java):

```java
package com.sushigame.model;

import java.util.*;

/**
 * The main game class that manages everything.
 * This is like the "brain" of our sushi bar game.
 */
public class Game {
    
    private int playerMoney;
    private Customer currentCustomer;
    private Map<String, Ingredient> ingredients;
    private GameState currentState;
    private List<String> selectedIngredients;
    private boolean sushiPrepared;
    private int customersServed;
    private Random random;
    
    private String[] customerNames = {
        "Tanaka", "Yamamoto", "Suzuki", "Watanabe", "Sato",
        "Takahashi", "Kobayashi", "Nakamura", "Ito", "Kato"
    };

    private static final int STARTING_MONEY = 50;

    /**
     * Create a new game.
     */
    public Game() {
        this.playerMoney = STARTING_MONEY;
        this.currentState = GameState.ORDERING;
        this.selectedIngredients = new ArrayList<>();
        this.sushiPrepared = false;
        this.customersServed = 0;
        this.random = new Random();
        
        setupIngredients();
        generateNewCustomer();
    }

    /**
     * Set up all the ingredients with their stock and costs.
     */
    private void setupIngredients() {
        ingredients = new HashMap<>();
        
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
        String name = customerNames[random.nextInt(customerNames.length)];
        SushiType[] sushiTypes = SushiType.values();
        SushiType order = sushiTypes[random.nextInt(sushiTypes.length)];
        currentCustomer = new Customer(name, order);
    }

    // Getters and state management
    public Customer getCurrentCustomer() { return currentCustomer; }
    public int getPlayerMoney() { return playerMoney; }
    public GameState getCurrentState() { return currentState; }
    public void setCurrentState(GameState state) { this.currentState = state; }
    public Ingredient getIngredient(String name) { return ingredients.get(name); }
    public List<Ingredient> getAllIngredients() { 
        return new ArrayList<>(ingredients.values()); 
    }
    public List<String> getSelectedIngredients() { return selectedIngredients; }
    public boolean isSushiPrepared() { return sushiPrepared; }
    public int getCustomersServed() { return customersServed; }

    // Money management
    public void addMoney(int amount) { playerMoney += amount; }
    
    public boolean spendMoney(int amount) {
        if (playerMoney >= amount) {
            playerMoney -= amount;
            return true;
        }
        return false;
    }
    
    public boolean canAfford(int amount) { return playerMoney >= amount; }

    // Ingredient selection
    public void addSelectedIngredient(String ingredientName) {
        selectedIngredients.add(ingredientName);
    }

    public void clearSelectedIngredients() {
        selectedIngredients.clear();
        sushiPrepared = false;
    }

    public void prepareSushi() { sushiPrepared = true; }

    /**
     * Check if the selected ingredients match the order.
     */
    public boolean checkOrder() {
        if (currentCustomer == null) return false;
        
        List<String> required = currentCustomer.getOrder().getRequiredIngredients();
        List<String> requiredSorted = new ArrayList<>(required);
        List<String> selectedSorted = new ArrayList<>(selectedIngredients);
        
        Collections.sort(requiredSorted);
        Collections.sort(selectedSorted);
        
        return requiredSorted.equals(selectedSorted);
    }

    /**
     * Calculate payment including patience bonus.
     */
    public int calculatePayment() {
        if (currentCustomer == null) return 0;
        
        int basePrice = currentCustomer.getOrder().getBasePrice();
        int patiencePercent = currentCustomer.getPatiencePercent();
        int bonus = (basePrice * patiencePercent) / 200;
        
        return basePrice + bonus;
    }

    /**
     * Serve the sushi and handle the result.
     */
    public int serveSushi() {
        int payment = 0;
        
        if (checkOrder()) {
            payment = calculatePayment();
            addMoney(payment);
            customersServed++;
        }
        
        clearSelectedIngredients();
        generateNewCustomer();
        
        return payment;
    }

    /**
     * Restock an ingredient if we can afford it.
     */
    public boolean restockIngredient(String ingredientName) {
        Ingredient ingredient = ingredients.get(ingredientName);
        if (ingredient == null) return false;
        
        if (spendMoney(ingredient.getRestockCost())) {
            ingredient.restock();
            return true;
        }
        return false;
    }

    /**
     * Use an ingredient (decrease its stock by 1).
     */
    public boolean useIngredient(String ingredientName) {
        Ingredient ingredient = ingredients.get(ingredientName);
        if (ingredient != null && ingredient.isAvailable()) {
            return ingredient.useOne();
        }
        return false;
    }
}
```

#### 2.6 GameConstants Utility Class

Create [`GameConstants.java`](../src/main/java/com/sushigame/util/GameConstants.java) for centralized configuration:

```java
package com.sushigame.util;

/**
 * GameConstants - Stores all game configuration values.
 * This makes it easy to adjust values in one place.
 */
public class GameConstants {
    
    // Window settings
    public static final int WINDOW_WIDTH = 800;
    public static final int WINDOW_HEIGHT = 600;
    public static final String WINDOW_TITLE = "Sushi Bar Simulator";
    
    // Game timing
    public static final int PATIENCE_DECREASE_RATE = 2; // per second
    
    // Game values
    public static final int STARTING_MONEY = 50;
    
    // FXML paths
    public static final String ORDERING_FXML = "ordering.fxml";
    public static final String PREPARATION_FXML = "preparation.fxml";
    public static final String RESTOCKING_FXML = "restocking.fxml";
    
    // CSS path
    public static final String STYLES_CSS = "styles.css";
    
    // Private constructor to prevent instantiation
    private GameConstants() {}
}
```

---

### Step 3: Designing the FXML Views

FXML files define the UI layout declaratively. Each screen has its own FXML file.

#### 3.1 Understanding FXML Structure

FXML uses XML syntax to define JavaFX UI components:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>

<BorderPane xmlns:fx="http://javafx.com/fxml"
            fx:controller="com.sushigame.controller.MyController">
    <!-- UI components go here -->
</BorderPane>
```

**Key Attributes:**
- `fx:controller` - Links the FXML to a Java controller class
- `fx:id` - Gives a component an ID for controller access
- `onAction` - Specifies the handler method for button clicks

#### 3.2 Ordering Screen (ordering.fxml)

Create [`ordering.fxml`](../src/main/resources/com/sushigame/ordering.fxml):

```xml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>
<?import javafx.geometry.Insets?>

<BorderPane xmlns:fx="http://javafx.com/fxml"
            fx:controller="com.sushigame.controller.OrderingController"
            prefWidth="800" prefHeight="600"
            styleClass="root">
    
    <padding>
        <Insets top="10" right="10" bottom="10" left="10"/>
    </padding>
    
    <center>
        <BorderPane fx:id="cashierScreenPane" styleClass="panel">
            <padding>
                <Insets top="20" right="20" bottom="20" left="20"/>
            </padding>
            
            <!-- Top: Order and Customer Info -->
            <top>
                <HBox spacing="30" alignment="CENTER">
                    <padding><Insets bottom="20"/></padding>
                    
                    <!-- Order Display -->
                    <FlowPane prefWidth="300" prefHeight="100" alignment="CENTER"
                              style="-fx-background-color: #7ec8c8; -fx-background-radius: 5;">
                        <padding><Insets top="15" right="20" bottom="15" left="20"/></padding>
                        <VBox alignment="CENTER" spacing="10">
                            <Label text="Customer Order:" 
                                   style="-fx-font-weight: bold; -fx-font-size: 16px;"/>
                            <Label fx:id="orderLabel" text="Waiting for customer..."/>
                        </VBox>
                    </FlowPane>
                    
                    <!-- Customer Info -->
                    <FlowPane prefWidth="200" prefHeight="200" alignment="CENTER"
                              style="-fx-background-color: #a8d5a2; -fx-background-radius: 5;">
                        <padding><Insets top="15" right="20" bottom="15" left="20"/></padding>
                        <VBox alignment="CENTER" spacing="10">
                            <Label fx:id="customerNameLabel" text="Customer" 
                                   style="-fx-font-size: 20px; -fx-font-weight: bold;"/>
                            <Label fx:id="patienceLabel" text="Patience: 100%" 
                                   styleClass="patience-label"/>
                            <ProgressBar fx:id="patienceBar" progress="1.0" prefWidth="150"/>
                            <HBox spacing="10" alignment="CENTER">
                                <Label text="Money: "/>
                                <Label fx:id="currencyLabel" text="$50" 
                                       styleClass="currency-label"/>
                            </HBox>
                        </VBox>
                    </FlowPane>
                </HBox>
            </top>
            
            <!-- Center: Cashier Station -->
            <center>
                <HBox spacing="20" alignment="CENTER">
                    <FlowPane prefWidth="500" prefHeight="300" alignment="CENTER"
                              style="-fx-background-color: #c8c8e0; -fx-background-radius: 5;">
                        <VBox alignment="CENTER" spacing="20">
                            <Label text="Cashier Station" 
                                   style="-fx-font-size: 18px; -fx-font-weight: bold;"/>
                            <Label text="Customers Served:"/>
                            <Label fx:id="customersServedLabel" text="0" 
                                   style="-fx-font-size: 24px; -fx-font-weight: bold;"/>
                            <Button fx:id="restockButton" text="Restock Ingredients" 
                                    onAction="#handleGoToRestock"/>
                        </VBox>
                    </FlowPane>
                    
                    <!-- Accept Button -->
                    <FlowPane prefWidth="150" prefHeight="80" alignment="CENTER"
                              style="-fx-background-color: #7ec8c8; -fx-background-radius: 5;">
                        <Button fx:id="acceptOrderButton" text="Accept Order" 
                                onAction="#handleAcceptOrder"
                                style="-fx-background-color: #4CAF50; -fx-text-fill: white;"/>
                    </FlowPane>
                </HBox>
            </center>
        </BorderPane>
    </center>
</BorderPane>
```

#### 3.3 Preparation Screen (preparation.fxml)

Create [`preparation.fxml`](../src/main/resources/com/sushigame/preparation.fxml). This screen contains:
- Top bar with patience indicator, receipt button, currency, and serve button
- Grid of ingredient buttons (10 ingredients in 2 rows)
- Preparation mat showing selected ingredients
- Action buttons (Clear, Prepare, Restock, Back)

The key structure uses a `BorderPane` with:
- **Top**: Order details panel with patience and currency
- **Center**: Ingredient grid and preparation mat

```xml
<?xml version="1.0" encoding="UTF-8"?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>
<?import javafx.geometry.Insets?>

<BorderPane xmlns:fx="http://javafx.com/fxml"
            fx:controller="com.sushigame.controller.PreparationController"
            prefWidth="800" prefHeight="600" styleClass="root">
    
    <center>
        <BorderPane fx:id="sushiPane" styleClass="panel">
            <!-- Top: Order details with patience, receipt, currency, serve -->
            <top>
                <BorderPane fx:id="orderDetailsPane">
                    <left>
                        <HBox spacing="15">
                            <!-- Patience display -->
                            <VBox alignment="CENTER">
                                <Label fx:id="patienceLabel" text="Patience: 100%"/>
                                <ProgressBar fx:id="patienceBar" progress="1.0"/>
                            </VBox>
                            <!-- Receipt button -->
                            <Button fx:id="receiptButton" text="View Order" 
                                    onAction="#handleViewReceipt"/>
                        </HBox>
                    </left>
                    <right>
                        <HBox spacing="15">
                            <Label fx:id="currencyLabel" text="$50" styleClass="currency-label"/>
                            <Button fx:id="serveButton" text="Serve" disable="true" 
                                    onAction="#handleServe"/>
                        </HBox>
                    </right>
                </BorderPane>
            </top>
            
            <!-- Center: Ingredients and preparation mat -->
            <center>
                <VBox spacing="15" alignment="CENTER">
                    <!-- Row 1: First 5 ingredients -->
                    <HBox spacing="15" alignment="CENTER">
                        <VBox alignment="CENTER">
                            <Button fx:id="riceButton" text="Rice" 
                                    styleClass="ingredient-button" 
                                    onAction="#handleIngredientClick"/>
                            <Label fx:id="riceStock" text="20"/>
                        </VBox>
                        <!-- Repeat for salmon, tuna, shrimp, crab -->
                    </HBox>
                    
                    <!-- Row 2: Preparation mat + remaining ingredients -->
                    <HBox spacing="15">
                        <!-- Preparation Mat -->
                        <VBox alignment="CENTER" styleClass="preparation-mat">
                            <Label text="Preparation Mat:"/>
                            <Label fx:id="preparationMatLabel" 
                                   text="Click ingredients to add them here..."/>
                            <HBox spacing="10">
                                <Button fx:id="clearButton" text="Clear" 
                                        onAction="#handleClear"/>
                                <Button fx:id="prepareButton" text="Prepare" 
                                        onAction="#handlePrepare"/>
                            </HBox>
                        </VBox>
                        <!-- Remaining ingredients: eel, avocado, cucumber, carrot, nori -->
                    </HBox>
                    
                    <!-- Bottom buttons -->
                    <HBox spacing="15" alignment="CENTER">
                        <Button fx:id="restockButton" text="Restock" 
                                onAction="#handleGoToRestock"/>
                        <Button fx:id="backButton" text="Back" 
                                onAction="#handleBack"/>
                    </HBox>
                </VBox>
            </center>
        </BorderPane>
    </center>
</BorderPane>
```

> **Note:** The actual [`preparation.fxml`](../src/main/resources/com/sushigame/preparation.fxml) file contains the complete implementation with all 10 ingredient buttons properly laid out.

#### 3.4 Restocking Screen (restocking.fxml)

Create [`restocking.fxml`](../src/main/resources/com/sushigame/restocking.fxml). This screen displays:
- Current money at the top
- Grid of all ingredients with their stock levels
- Restock buttons with costs for each ingredient
- Back button to return to previous screen

```xml
<?xml version="1.0" encoding="UTF-8"?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>
<?import javafx.geometry.Insets?>

<BorderPane xmlns:fx="http://javafx.com/fxml"
            fx:controller="com.sushigame.controller.RestockingController"
            prefWidth="800" prefHeight="600" styleClass="root">
    
    <center>
        <BorderPane styleClass="panel">
            <!-- Top: Title and currency -->
            <top>
                <HBox alignment="CENTER" spacing="20">
                    <Label text="Restocking Station" 
                           style="-fx-font-size: 24px; -fx-font-weight: bold;"/>
                    <Region HBox.hgrow="ALWAYS"/>
                    <Label text="Your Money: "/>
                    <Label fx:id="currencyLabel" text="$50" styleClass="currency-label"/>
                </HBox>
            </top>
            
            <!-- Center: Grid of ingredients -->
            <center>
                <GridPane fx:id="restockScreenPane" hgap="15" vgap="10" alignment="CENTER">
                    <!-- Row 0: Ingredient info (Rice, Salmon, Tuna, Shrimp, Crab) -->
                    <VBox GridPane.columnIndex="0" GridPane.rowIndex="0">
                        <Label text="Rice" style="-fx-font-weight: bold;"/>
                        <Label fx:id="riceStockLabel" text="Stock: 20/20"/>
                    </VBox>
                    <!-- ... more ingredients ... -->
                    
                    <!-- Row 1: Restock buttons -->
                    <Button fx:id="riceRestockButton" text="Restock $2" 
                            GridPane.columnIndex="0" GridPane.rowIndex="1"
                            onAction="#handleRestock"/>
                    <!-- ... more restock buttons ... -->
                    
                    <!-- Rows 2-3: Second row of ingredients and buttons -->
                </GridPane>
            </center>
            
            <!-- Bottom: Back button -->
            <bottom>
                <HBox alignment="CENTER">
                    <Button fx:id="backButton" text="Back" onAction="#handleBack"/>
                </HBox>
            </bottom>
        </BorderPane>
    </center>
</BorderPane>
```

---

### Step 4: Implementing the Controllers

Controllers handle user interactions and update the model and view accordingly.

#### 4.1 OrderingController

Create [`OrderingController.java`](../src/main/java/com/sushigame/controller/OrderingController.java):

```java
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
 * Handles customer display and order acceptance.
 */
public class OrderingController {
    
    // FXML-injected UI components
    @FXML private Label currencyLabel;
    @FXML private Label orderLabel;
    @FXML private Label customerNameLabel;
    @FXML private Label patienceLabel;
    @FXML private ProgressBar patienceBar;
    @FXML private Button acceptOrderButton;
    @FXML private Button restockButton;
    @FXML private Label customersServedLabel;
    
    private Game game;
    private Timeline patienceTimer;

    /**
     * Called automatically when FXML is loaded.
     */
    @FXML
    public void initialize() {
        game = Main.getGame();
        updateDisplay();
        startPatienceTimer();
    }

    /**
     * Update all UI elements with current game state.
     */
    private void updateDisplay() {
        currencyLabel.setText("$" + game.getPlayerMoney());
        customersServedLabel.setText(String.valueOf(game.getCustomersServed()));
        
        Customer customer = game.getCurrentCustomer();
        if (customer != null) {
            customerNameLabel.setText(customer.getName());
            orderLabel.setText(customer.getOrderDescription());
            updatePatienceDisplay();
        }
    }

    /**
     * Update patience indicator with color coding.
     */
    private void updatePatienceDisplay() {
        Customer customer = game.getCurrentCustomer();
        if (customer != null) {
            int patiencePercent = customer.getPatiencePercent();
            patienceLabel.setText("Patience: " + patiencePercent + "%");
            patienceBar.setProgress(patiencePercent / 100.0);
            
            // Color coding based on patience level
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
     * Start timer that decreases customer patience.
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

    private void stopPatienceTimer() {
        if (patienceTimer != null) {
            patienceTimer.stop();
        }
    }

    private void handleCustomerLeft() {
        game.generateNewCustomer();
        updateDisplay();
    }

    /**
     * Handle Accept Order button - navigate to preparation screen.
     */
    @FXML
    private void handleAcceptOrder(ActionEvent event) {
        if (game.getCurrentCustomer() == null) return;
        
        stopPatienceTimer();
        game.setCurrentState(GameState.PREPARING);
        Main.loadScreen("preparation.fxml");
    }

    /**
     * Handle Restock button - navigate to restocking screen.
     */
    @FXML
    private void handleGoToRestock(ActionEvent event) {
        stopPatienceTimer();
        game.setCurrentState(GameState.RESTOCKING);
        Main.loadScreen("restocking.fxml");
    }
}
```

**Key Patterns:**
1. **`@FXML` annotation** - Marks fields that should be injected from FXML
2. **`initialize()` method** - Called automatically after FXML loading
3. **Timeline for animation** - Used for the patience countdown timer
4. **Event handlers** - Methods prefixed with `handle` respond to user actions

#### 4.2 PreparationController

Create [`PreparationController.java`](../src/main/java/com/sushigame/controller/PreparationController.java):

```java
package com.sushigame.controller;

import com.sushigame.Main;
import com.sushigame.model.*;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.Duration;
import java.util.List;

/**
 * Controller for the Preparation Screen.
 * Handles ingredient selection and sushi preparation.
 */
public class PreparationController {
    
    // Top bar elements
    @FXML private Label patienceLabel;
    @FXML private ProgressBar patienceBar;
    @FXML private Button receiptButton;
    @FXML private Label currencyLabel;
    @FXML private Button serveButton;
    
    // Ingredient buttons (one for each ingredient)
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
    // ... (one for each ingredient)
    
    // Preparation area
    @FXML private Label preparationMatLabel;
    @FXML private Button clearButton;
    @FXML private Button prepareButton;
    
    private Game game;
    private Timeline patienceTimer;

    @FXML
    public void initialize() {
        game = Main.getGame();
        updateAllDisplays();
        startPatienceTimer();
    }

    private void updateAllDisplays() {
        updateCurrencyDisplay();
        updatePatienceDisplay();
        updateStockDisplays();
        updatePreparationMat();
        updateServeButton();
    }

    /**
     * Handle clicking an ingredient button.
     */
    @FXML
    private void handleIngredientClick(ActionEvent event) {
        if (game.isSushiPrepared()) return;
        
        Button clickedButton = (Button) event.getSource();
        String ingredientName = getIngredientNameFromButton(clickedButton);
        
        if (ingredientName != null && game.useIngredient(ingredientName)) {
            game.addSelectedIngredient(ingredientName);
            updateStockDisplays();
            updatePreparationMat();
        }
    }

    /**
     * Map button to ingredient name.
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
     * Show order details in a popup.
     */
    @FXML
    private void handleViewReceipt(ActionEvent event) {
        Customer customer = game.getCurrentCustomer();
        if (customer != null) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Order Receipt");
            alert.setHeaderText(customer.getOrder().getDisplayName());
            
            List<String> ingredients = customer.getOrder().getRequiredIngredients();
            alert.setContentText(
                "Customer: " + customer.getName() + "\n" +
                "Required: " + String.join(", ", ingredients) + "\n" +
                "Price: $" + customer.getOrder().getBasePrice()
            );
            alert.showAndWait();
        }
    }

    @FXML
    private void handleClear(ActionEvent event) {
        game.clearSelectedIngredients();
        updatePreparationMat();
        updateServeButton();
    }

    @FXML
    private void handlePrepare(ActionEvent event) {
        if (game.getSelectedIngredients().isEmpty()) {
            showWarning("No ingredients selected!");
            return;
        }
        
        game.prepareSushi();
        updateServeButton();
        disableIngredientButtons();
    }

    @FXML
    private void handleServe(ActionEvent event) {
        stopPatienceTimer();
        
        boolean isCorrect = game.checkOrder();
        if (isCorrect) {
            int payment = game.serveSushi();
            showInfo("Great job! You earned $" + payment);
        } else {
            game.clearSelectedIngredients();
            game.generateNewCustomer();
            showError("Wrong order! Customer left unhappy.");
        }
        
        game.setCurrentState(GameState.ORDERING);
        Main.loadScreen("ordering.fxml");
    }

    // Helper methods for alerts
    private void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showWarning(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // ... (timer methods similar to OrderingController)
}
```

#### 4.3 RestockingController

Create [`RestockingController.java`](../src/main/java/com/sushigame/controller/RestockingController.java):

```java
package com.sushigame.controller;

import com.sushigame.Main;
import com.sushigame.model.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

/**
 * Controller for the Restocking Screen.
 * Handles ingredient restocking.
 */
public class RestockingController {
    
    @FXML private Label currencyLabel;
    
    // Stock labels for each ingredient
    @FXML private Label riceStockLabel;
    @FXML private Label salmonStockLabel;
    // ... (one for each ingredient)
    
    // Restock buttons
    @FXML private Button riceRestockButton;
    @FXML private Button salmonRestockButton;
    // ... (one for each ingredient)
    
    @FXML private Button backButton;
    
    private Game game;

    @FXML
    public void initialize() {
        game = Main.getGame();
        updateAllDisplays();
    }

    private void updateAllDisplays() {
        updateCurrencyDisplay();
        updateAllStockDisplays();
    }

    private void updateCurrencyDisplay() {
        currencyLabel.setText("$" + game.getPlayerMoney());
    }

    private void updateAllStockDisplays() {
        updateSingleStockDisplay("Rice", riceStockLabel, riceRestockButton);
        updateSingleStockDisplay("Salmon", salmonStockLabel, salmonRestockButton);
        // ... (repeat for all ingredients)
    }

    private void updateSingleStockDisplay(String name, Label stockLabel, Button restockBtn) {
        Ingredient ingredient = game.getIngredient(name);
        if (ingredient != null) {
            int current = ingredient.getCurrentStock();
            int max = ingredient.getMaxStock();
            
            stockLabel.setText("Stock: " + current + "/" + max);
            restockBtn.setDisable(current >= max);
            
            // Color coding
            if (current == 0) {
                stockLabel.setStyle("-fx-text-fill: red;");
            } else if (current < max / 2) {
                stockLabel.setStyle("-fx-text-fill: orange;");
            } else {
                stockLabel.setStyle("-fx-text-fill: green;");
            }
        }
    }

    @FXML
    private void handleRestock(ActionEvent event) {
        Button clickedButton = (Button) event.getSource();
        String ingredientName = getIngredientNameFromButton(clickedButton);
        
        if (ingredientName != null) {
            Ingredient ingredient = game.getIngredient(ingredientName);
            int cost = ingredient.getRestockCost();
            
            if (game.canAfford(cost)) {
                game.restockIngredient(ingredientName);
                updateAllDisplays();
            } else {
                showNotEnoughMoney(ingredientName, cost);
            }
        }
    }

    private void showNotEnoughMoney(String ingredient, int cost) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Not Enough Money");
        alert.setContentText(
            "You need $" + cost + " to restock " + ingredient + ".\n" +
            "You only have $" + game.getPlayerMoney() + "."
        );
        alert.showAndWait();
    }

    @FXML
    private void handleBack(ActionEvent event) {
        game.setCurrentState(GameState.ORDERING);
        Main.loadScreen("ordering.fxml");
    }

    private String getIngredientNameFromButton(Button button) {
        if (button == riceRestockButton) return "Rice";
        if (button == salmonRestockButton) return "Salmon";
        // ... (map all buttons)
        return null;
    }
}
```

---

### Step 5: Wiring Everything Together in Main.java

Create [`Main.java`](../src/main/java/com/sushigame/Main.java):

```java
package com.sushigame;

import com.sushigame.model.Game;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Main entry point for the Sushi Bar Simulator game.
 */
public class Main extends Application {
    
    private static Stage primaryStage;
    private static Game game;

    @Override
    public void start(Stage stage) {
        try {
            primaryStage = stage;
            game = new Game();
            
            // Load the initial screen
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("/com/sushigame/ordering.fxml"));
            Parent root = loader.load();
            
            // Create scene with CSS
            Scene scene = new Scene(root, 800, 600);
            scene.getStylesheets().add(
                getClass().getResource("/com/sushigame/styles.css").toExternalForm()
            );
            
            // Configure and show window
            stage.setTitle("Sushi Bar Simulator");
            stage.setScene(scene);
            stage.setResizable(false);
            stage.show();
            
        } catch (Exception e) {
            System.out.println("Error starting the game: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Get the main stage for screen switching.
     */
    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    /**
     * Get the game instance for controllers.
     */
    public static Game getGame() {
        return game;
    }

    /**
     * Helper method to load a new screen.
     */
    public static void loadScreen(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(Main.class.getResource("/com/sushigame/" + fxmlFile));
            Parent root = loader.load();
            
            Scene scene = new Scene(root, 800, 600);
            scene.getStylesheets().add(
                Main.class.getResource("/com/sushigame/styles.css").toExternalForm()
            );
            
            primaryStage.setScene(scene);
        } catch (Exception e) {
            System.out.println("Error loading screen: " + fxmlFile);
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
```

**Key Design Decisions:**
1. **Static game instance** - Allows all controllers to access the same game state
2. **Static loadScreen method** - Provides a simple API for screen navigation
3. **CSS applied to every scene** - Ensures consistent styling across screens

---

### Step 6: Adding Styling with CSS

Create [`styles.css`](../src/main/resources/com/sushigame/styles.css):

```css
/* Root styling - background for all screens */
.root {
    -fx-background-color: #FFF8E7;
    -fx-font-family: "Arial";
    -fx-font-size: 14px;
}

/* Regular button styling */
.button {
    -fx-background-color: #FA8072;
    -fx-text-fill: white;
    -fx-font-size: 14px;
    -fx-padding: 10px 20px;
    -fx-cursor: hand;
    -fx-background-radius: 5px;
}

.button:hover {
    -fx-background-color: #E76F61;
}

.button:pressed {
    -fx-background-color: #D45D4F;
}

.button:disabled {
    -fx-background-color: #CCCCCC;
    -fx-text-fill: #666666;
}

/* Ingredient button styling - green color */
.ingredient-button {
    -fx-background-color: #2E8B57;
    -fx-text-fill: white;
    -fx-min-width: 80px;
    -fx-min-height: 50px;
    -fx-font-size: 12px;
    -fx-background-radius: 5px;
}

.ingredient-button:hover {
    -fx-background-color: #267349;
}

.ingredient-button:disabled {
    -fx-background-color: #AAAAAA;
}

/* Label styling */
.label {
    -fx-text-fill: #3E2723;
}

/* Currency label - gold color */
.currency-label {
    -fx-font-size: 20px;
    -fx-font-weight: bold;
    -fx-text-fill: #B8860B;
}

/* Patience label */
.patience-label {
    -fx-font-size: 16px;
    -fx-font-weight: bold;
}

/* Panel styling - white box with shadow */
.panel {
    -fx-padding: 15px;
    -fx-background-color: #FFFFFF;
    -fx-border-color: #DDDDDD;
    -fx-border-radius: 8px;
    -fx-background-radius: 8px;
    -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);
}

/* Preparation mat - brown wooden look */
.preparation-mat {
    -fx-background-color: #8B4513;
    -fx-padding: 15px;
    -fx-border-radius: 10px;
    -fx-background-radius: 10px;
    -fx-border-color: #654321;
    -fx-border-width: 3px;
}

/* Progress bar styling */
.progress-bar {
    -fx-accent: #4CAF50;
}

.progress-bar > .track {
    -fx-background-color: #DDDDDD;
    -fx-background-radius: 5px;
}

.progress-bar > .bar {
    -fx-background-color: #4CAF50;
    -fx-background-radius: 5px;
}
```

**CSS Naming Conventions:**
- Use `.class-name` for style classes applied via `styleClass` attribute
- Use `#id-name` for styles applied to specific `fx:id` elements
- Use pseudo-classes like `:hover`, `:pressed`, `:disabled` for states

---

### Step 7: Testing and Debugging

#### 7.1 Manual Testing Checklist

Use this checklist to verify your implementation:

- [ ] **Game Startup**
  - [ ] Application launches without errors
  - [ ] Ordering screen displays correctly
  - [ ] Customer appears with an order

- [ ] **Ordering Screen**
  - [ ] Customer name and order are displayed
  - [ ] Patience decreases over time
  - [ ] Patience bar color changes (green → orange → red)
  - [ ] Accept Order button navigates to preparation screen
  - [ ] Restock button navigates to restocking screen
  - [ ] Customer leaves when patience reaches 0

- [ ] **Preparation Screen**
  - [ ] All 10 ingredient buttons are visible
  - [ ] Clicking ingredient adds it to preparation mat
  - [ ] Stock count decreases when ingredient is used
  - [ ] Out-of-stock ingredients are disabled
  - [ ] View Order shows correct recipe
  - [ ] Clear button removes selected ingredients
  - [ ] Prepare button enables Serve button
  - [ ] Correct order shows success message and payment
  - [ ] Incorrect order shows error message

- [ ] **Restocking Screen**
  - [ ] All ingredients show current/max stock
  - [ ] Restock buttons show correct prices
  - [ ] Restocking deducts money
  - [ ] Restocking fills ingredient to max
  - [ ] Full-stock ingredients have disabled buttons
  - [ ] Insufficient funds shows warning

#### 7.2 Common Debugging Techniques

**1. Check Console Output**
Add print statements to track execution:
```java
System.out.println("Button clicked: " + ingredientName);
System.out.println("Current stock: " + ingredient.getCurrentStock());
```

**2. Verify FXML-Controller Connection**
Ensure `fx:controller` matches your controller class:
```xml
fx:controller="com.sushigame.controller.PreparationController"
```

**3. Check fx:id Matching**
FXML `fx:id` must exactly match `@FXML` field names:
```xml
<Button fx:id="riceButton" .../>
```
```java
@FXML private Button riceButton;  // Must match exactly
```

**4. Resource Path Issues**
Use leading slash for absolute paths:
```java
// Correct
getClass().getResource("/com/sushigame/ordering.fxml")

// Incorrect - relative path may fail
getClass().getResource("ordering.fxml")
```

---

## 5. Key Implementation Details

### 5.1 Order Validation Logic

The order checking uses sorted list comparison to ignore ingredient order:

```java
public boolean checkOrder() {
    List<String> required = currentCustomer.getOrder().getRequiredIngredients();
    List<String> requiredSorted = new ArrayList<>(required);
    List<String> selectedSorted = new ArrayList<>(selectedIngredients);
    
    // Sort both lists so order doesn't matter
    Collections.sort(requiredSorted);
    Collections.sort(selectedSorted);
    
    return requiredSorted.equals(selectedSorted);
}
```

**Why this approach?**
- Players can add ingredients in any order
- Sorting both lists ensures fair comparison
- Using `equals()` on sorted lists is simple and reliable

### 5.2 Payment Calculation with Patience Bonus

```java
public int calculatePayment() {
    int basePrice = currentCustomer.getOrder().getBasePrice();
    int patiencePercent = currentCustomer.getPatiencePercent();
    
    // Bonus is up to 50% of base price based on remaining patience
    int bonus = (basePrice * patiencePercent) / 200;
    
    return basePrice + bonus;
}
```

**Example:**
- California Roll base price: $8
- Customer patience: 80%
- Bonus: ($8 × 80) / 200 = $3.20 → $3
- Total payment: $8 + $3 = $11

### 5.3 Timer Management Pattern

The patience timer uses JavaFX's `Timeline` class:

```java
private Timeline patienceTimer;

private void startPatienceTimer() {
    patienceTimer = new Timeline(
        new KeyFrame(Duration.seconds(1), event -> {
            // This code runs every second
            customer.decreasePatience(2);
            updatePatienceDisplay();
            
            if (!customer.isPatient()) {
                handleCustomerLeft();
            }
        })
    );
    patienceTimer.setCycleCount(Timeline.INDEFINITE);
    patienceTimer.play();
}

private void stopPatienceTimer() {
    if (patienceTimer != null) {
        patienceTimer.stop();
    }
}
```

**Important:** Always stop the timer when:
- Navigating to another screen
- Serving the customer
- Customer leaves

### 5.4 Screen Navigation Pattern

All screen navigation goes through [`Main.loadScreen()`](../src/main/java/com/sushigame/Main.java:84):

```java
// In any controller:
Main.loadScreen("preparation.fxml");

// The loadScreen method handles:
// 1. Loading the FXML file
// 2. Creating a new Scene
// 3. Applying CSS stylesheet
// 4. Setting the scene on the primary stage
```

### 5.5 Button-to-Data Mapping Pattern

Controllers map UI buttons to data using helper methods:

```java
private String getIngredientNameFromButton(Button button) {
    if (button == riceButton) return "Rice";
    if (button == salmonButton) return "Salmon";
    if (button == tunaButton) return "Tuna";
    // ... etc
    return null;
}
```

**Alternative approach using userData:**
```xml
<Button fx:id="riceButton" text="Rice" userData="Rice"/>
```
```java
String ingredientName = (String) clickedButton.getUserData();
```

---

## 6. Running the Application

### 6.1 Using Maven

**Compile the project:**
```bash
mvn clean compile
```

**Run the application:**
```bash
mvn javafx:run
```

**Package as JAR:**
```bash
mvn clean package
```

### 6.2 Using an IDE

**IntelliJ IDEA:**
1. Open the project (File → Open → select `pom.xml`)
2. Wait for Maven to import dependencies
3. Right-click `Main.java` → Run 'Main.main()'

**Eclipse:**
1. Import as Maven project
2. Right-click project → Run As → Java Application
3. Select `Main` class

**VS Code:**
1. Install "Extension Pack for Java"
2. Open the project folder
3. Click "Run" above the `main` method in `Main.java`

### 6.3 Troubleshooting Startup Issues

| Issue | Solution |
|-------|----------|
| `ClassNotFoundException` for JavaFX | Ensure JavaFX dependencies are in `pom.xml` |
| `IllegalAccessError` | Check `module-info.java` has correct `opens` statements |
| FXML not found | Verify file is in `src/main/resources/com/sushigame/` |
| CSS not applied | Check path in `getResource()` starts with `/` |

---

## 7. Common Pitfalls and Solutions

### 7.1 FXML Controller Not Found

**Error:** `javafx.fxml.LoadException: No controller specified`

**Solution:** Add `fx:controller` attribute to root element:
```xml
<BorderPane fx:controller="com.sushigame.controller.OrderingController">
```

### 7.2 @FXML Field is Null

**Error:** `NullPointerException` when accessing FXML-injected field

**Causes and Solutions:**
1. **fx:id doesn't match field name** - Ensure exact match (case-sensitive)
2. **Field not annotated with @FXML** - Add the annotation
3. **Accessing field before initialize()** - Move code to `initialize()` method

### 7.3 Resource Not Found

**Error:** `NullPointerException` from `getResource()`

**Solution:** Use absolute path with leading slash:
```java
// Correct
getClass().getResource("/com/sushigame/ordering.fxml")

// Incorrect
getClass().getResource("ordering.fxml")
```

### 7.4 Module Access Issues

**Error:** `IllegalAccessError` or `InaccessibleObjectException`

**Solution:** Add `opens` directive in `module-info.java`:
```java
opens com.sushigame.controller to javafx.fxml;
```

### 7.5 Timer Continues After Screen Change

**Problem:** Patience keeps decreasing on wrong screen

**Solution:** Always stop timer before navigation:
```java
@FXML
private void handleAcceptOrder(ActionEvent event) {
    stopPatienceTimer();  // Stop first!
    Main.loadScreen("preparation.fxml");
}
```

### 7.6 Ingredients Not Updating

**Problem:** Stock labels don't reflect changes

**Solution:** Call update methods after modifying data:
```java
game.useIngredient(ingredientName);
updateStockDisplays();  // Don't forget this!
```

---

## 8. Quick Reference

### 8.1 Sushi Recipes

| Sushi Type | Ingredients | Price |
|------------|-------------|-------|
| Salmon Nigiri | Rice, Salmon | $5 |
| Tuna Nigiri | Rice, Tuna | $6 |
| Shrimp Nigiri | Rice, Shrimp | $5 |
| Salmon Roll | Rice, Salmon, Nori | $7 |
| Tuna Roll | Rice, Tuna, Nori | $7 |
| California Roll | Rice, Crab, Avocado, Cucumber, Nori | $8 |
| Vegetable Roll | Rice, Avocado, Cucumber, Carrot, Nori | $6 |
| Dragon Roll | Rice, Eel, Avocado, Cucumber, Nori | $10 |
| Rainbow Roll | Rice, Salmon, Tuna, Shrimp, Avocado, Nori | $12 |

### 8.2 Ingredient Costs

| Ingredient | Max Stock | Restock Cost |
|------------|-----------|--------------|
| Rice | 20 | $2 |
| Salmon | 15 | $5 |
| Tuna | 15 | $6 |
| Shrimp | 15 | $4 |
| Crab | 10 | $5 |
| Eel | 10 | $7 |
| Avocado | 15 | $3 |
| Cucumber | 20 | $2 |
| Carrot | 20 | $2 |
| Nori | 20 | $2 |

### 8.3 Game Constants

| Constant | Value |
|----------|-------|
| Starting Money | $50 |
| Window Size | 800 × 600 |
| Patience Decrease Rate | 2 per second |
| Max Patience | 100 |

### 8.4 File Locations

| File Type | Location |
|-----------|----------|
| Java Source | `src/main/java/com/sushigame/` |
| FXML Views | `src/main/resources/com/sushigame/` |
| CSS Styles | `src/main/resources/com/sushigame/styles.css` |
| Images | `src/main/resources/com/sushigame/images/` |

### 8.5 Key Classes Summary

| Class | Purpose |
|-------|---------|
| [`Main`](../src/main/java/com/sushigame/Main.java) | Application entry point, screen navigation |
| [`Game`](../src/main/java/com/sushigame/model/Game.java) | Core game logic and state |
| [`Customer`](../src/main/java/com/sushigame/model/Customer.java) | Customer data and patience |
| [`Ingredient`](../src/main/java/com/sushigame/model/Ingredient.java) | Ingredient stock management |
| [`SushiType`](../src/main/java/com/sushigame/model/SushiType.java) | Sushi definitions and recipes |
| [`GameState`](../src/main/java/com/sushigame/model/GameState.java) | Game state enumeration |
| [`OrderingController`](../src/main/java/com/sushigame/controller/OrderingController.java) | Ordering screen logic |
| [`PreparationController`](../src/main/java/com/sushigame/controller/PreparationController.java) | Preparation screen logic |
| [`RestockingController`](../src/main/java/com/sushigame/controller/RestockingController.java) | Restocking screen logic |

---

## Conclusion

This guide has walked you through building a complete JavaFX game from scratch. The key concepts covered include:

1. **Project Setup** - Maven configuration and module system
2. **MVC Architecture** - Separating concerns between Model, View, and Controller
3. **FXML Design** - Declarative UI definition
4. **Controller Implementation** - Handling user interactions
5. **State Management** - Tracking game state across screens
6. **Styling** - CSS for visual appearance

For more detailed specifications, refer to the [Technical Specification](technical_specification.md).

---

*Document Version: 1.0*  
*Last Updated: 2024*  
*Target Implementation: JavaFX 17 with Maven*