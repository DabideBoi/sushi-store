# Sushi Bar Simulator - Technical Specification

## Table of Contents
1. [Overview](#1-overview)
2. [Game Mechanics](#2-game-mechanics)
3. [User Interface Design](#3-user-interface-design)
4. [Data Models](#4-data-models)
5. [Game States](#5-game-states)
6. [Input Handling](#6-input-handling)
7. [Technical Architecture](#7-technical-architecture)
8. [Implementation Notes](#8-implementation-notes)

---

## 1. Overview

### 1.1 Game Concept
**Sushi Bar Simulator** is a single-player simulation game where the player takes on the role of a sushi chef running their own sushi bar. Players must manage customer orders, prepare sushi dishes using various ingredients, maintain ingredient stock levels, and earn currency to keep the business running.

### 1.2 Game Objectives
- **Primary Goal**: Successfully serve customers by preparing their sushi orders correctly and on time
- **Secondary Goals**:
  - Maximize earnings by serving customers before their patience runs out
  - Manage ingredient inventory efficiently
  - Build a successful sushi bar business

### 1.3 Target Audience
- Casual gamers interested in simulation/management games
- Players who enjoy time-management gameplay
- Ages 10 and up
- No prior gaming experience required

### 1.4 Core Gameplay Loop
```
Customer Arrives → View Order → Accept Order → Prepare Sushi → Serve → Earn Currency → Restock (if needed) → Repeat
```

---

## 2. Game Mechanics

### 2.1 Customer System

#### 2.1.1 Customer Arrival
- Customers arrive at the sushi bar one at a time
- Each customer has a specific sushi order they want
- Customers are displayed on the Ordering Screen

#### 2.1.2 Customer Patience
- Each customer has a **patience meter** displayed as a percentage (0-100%)
- Patience decreases over time while waiting for their order
- If patience reaches 0%, the customer leaves without paying
- Higher patience remaining = potential bonus earnings

#### 2.1.3 Customer Orders
- Each customer orders one sushi dish
- Orders consist of specific ingredients that must be combined correctly
- The order is displayed as a receipt that can be viewed during preparation

### 2.2 Order System

#### 2.2.1 Order Types (Sushi Dishes)
The game features various sushi dishes, each requiring specific ingredients:

| Sushi Type | Required Ingredients | Base Price |
|------------|---------------------|------------|
| Salmon Nigiri | Rice, Salmon | $5 |
| Tuna Nigiri | Rice, Tuna | $6 |
| Shrimp Nigiri | Rice, Shrimp | $5 |
| California Roll | Rice, Crab, Avocado, Cucumber, Nori | $8 |
| Salmon Roll | Rice, Salmon, Nori | $7 |
| Tuna Roll | Rice, Tuna, Nori | $7 |
| Vegetable Roll | Rice, Avocado, Cucumber, Carrot, Nori | $6 |
| Dragon Roll | Rice, Eel, Avocado, Cucumber, Nori | $10 |
| Rainbow Roll | Rice, Salmon, Tuna, Shrimp, Avocado, Nori | $12 |

#### 2.2.2 Order Flow
1. Customer appears with their order displayed
2. Player clicks "Accept Order" button
3. Player is taken to Sushi Preparation Screen
4. Order details are shown on a clickable receipt button

### 2.3 Ingredient System

#### 2.3.1 Available Ingredients
The game features 9-10 ingredients:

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
| Nori (Seaweed) | 20 | $2 |

#### 2.3.2 Stock Management
- Each ingredient has a current stock count and maximum capacity
- Using an ingredient decreases its stock by 1
- When stock reaches 0, that ingredient cannot be used
- Players must navigate to the Restocking Screen to replenish ingredients

### 2.4 Sushi Preparation System

#### 2.4.1 Preparation Process
1. Player views the order (via receipt button)
2. Player clicks on ingredient buttons to add ingredients to the preparation mat
3. Ingredients are added in the order clicked
4. Player clicks "Prepare" button to finalize the sushi
5. Player clicks "Serve" button to deliver to customer

#### 2.4.2 Preparation Rules
- Ingredients must match the order exactly
- Order of ingredients may or may not matter (configurable)
- Wrong ingredients result in failed dish
- Player can reset/clear the preparation mat before preparing

#### 2.4.3 Serving
- Once prepared, the "Serve" button becomes active
- Clicking Serve delivers the dish to the customer
- If correct: Player earns currency based on dish price and patience bonus
- If incorrect: No payment, customer leaves unhappy

### 2.5 Currency System

#### 2.5.1 Earning Currency
- Base payment = Dish price
- Patience bonus = (Remaining patience % / 100) * Base price * 0.5
- Total earnings = Base payment + Patience bonus

#### 2.5.2 Spending Currency
- Restocking ingredients costs currency
- Each ingredient has a fixed restock cost
- Restocking fills the ingredient to maximum capacity

#### 2.5.3 Starting Currency
- Player starts with $50

### 2.6 Game Progression

#### 2.6.1 Difficulty Scaling (Optional for Prototype)
- Customer patience decreases faster as game progresses
- More complex orders appear over time
- More customers may queue up

#### 2.6.2 Game Over Conditions
- Player runs out of currency and cannot restock essential ingredients
- Optional: After serving a certain number of customers (win condition)

---

## 3. User Interface Design

### 3.1 Screen Overview

The game consists of three main screens:
1. **Ordering Screen** - Where customers arrive and place orders
2. **Sushi Preparation Screen** - Where sushi is made
3. **Restocking Screen** - Where ingredients are replenished

### 3.2 Screen Navigation Flow

```mermaid
stateDiagram-v2
    [*] --> OrderingScreen: Game Start
    OrderingScreen --> SushiPreparationScreen: Accept Order
    SushiPreparationScreen --> OrderingScreen: Serve Sushi
    SushiPreparationScreen --> RestockingScreen: Need Ingredients
    RestockingScreen --> SushiPreparationScreen: Done Restocking
    OrderingScreen --> RestockingScreen: Restock Button
    RestockingScreen --> OrderingScreen: Back Button
```

### 3.3 Screen 1: Ordering Screen

#### 3.3.1 Purpose
Display arriving customers and their orders, allow player to accept orders.

#### 3.3.2 Layout Structure
```
┌─────────────────────────────────────────────────────────────┐
│                      rootPane (BorderPane)                   │
│  ┌───────────────────────────────────────────────────────┐  │
│  │              cashierScreenPane (BorderPane)            │  │
│  │  ┌─────────────────────────────────────────────────┐  │  │
│  │  │           orderBoxPanel (FlowPane)              │  │  │
│  │  │  ┌─────────────────────────────────────────┐   │  │  │
│  │  │  │     Customer Order Display (Label)      │   │  │  │
│  │  │  │     "I would like a California Roll"    │   │  │  │
│  │  │  └─────────────────────────────────────────┘   │  │  │
│  │  └─────────────────────────────────────────────────┘  │  │
│  │  ┌─────────────────────────────────────────────────┐  │  │
│  │  │           customerPanel (FlowPane)              │  │  │
│  │  │  ┌─────────────────────────────────────────┐   │  │  │
│  │  │  │     Customer Avatar/Image               │   │  │  │
│  │  │  │     Patience: 100%                      │   │  │  │
│  │  │  └─────────────────────────────────────────┘   │  │  │
│  │  └─────────────────────────────────────────────────┘  │  │
│  │  ┌─────────────────────────────────────────────────┐  │  │
│  │  │         cashierTablePanel (BorderPane)          │  │  │
│  │  │  ┌─────────────────────────────────────────┐   │  │  │
│  │  │  │         acceptPanel (FlowPane)          │   │  │  │
│  │  │  │  ┌─────────────────────────────────┐   │   │  │  │
│  │  │  │  │    [Accept Order] Button        │   │   │  │  │
│  │  │  │  └─────────────────────────────────┘   │   │  │  │
│  │  │  │  ┌─────────────────────────────────┐   │   │  │  │
│  │  │  │  │    [Restock] Button             │   │   │  │  │
│  │  │  │  └─────────────────────────────────┘   │   │  │  │
│  │  │  └─────────────────────────────────────────┘   │  │  │
│  │  └─────────────────────────────────────────────────┘  │  │
│  └───────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
```

#### 3.3.3 Components
| Component ID | Type | Description |
|--------------|------|-------------|
| orderLabel | Label | Displays the customer's order text |
| customerImageView | ImageView | Shows customer avatar (optional) |
| patienceLabel | Label | Shows patience percentage |
| acceptOrderButton | Button | Accepts the order and navigates to preparation |
| restockButton | Button | Navigates to restocking screen |
| currencyLabel | Label | Displays current player currency |

#### 3.3.4 FXML Structure
```xml
<!-- ordering_screen.fxml -->
<BorderPane fx:id="rootPane" xmlns:fx="http://javafx.com/fxml">
    <center>
        <BorderPane fx:id="cashierScreenPane">
            <top>
                <FlowPane fx:id="orderBoxPanel" alignment="CENTER">
                    <Label fx:id="orderLabel" text="Customer Order Here"/>
                </FlowPane>
            </top>
            <center>
                <FlowPane fx:id="customerPanel" alignment="CENTER">
                    <VBox alignment="CENTER">
                        <ImageView fx:id="customerImageView"/>
                        <Label fx:id="patienceLabel" text="Patience: 100%"/>
                    </VBox>
                </FlowPane>
            </center>
            <bottom>
                <BorderPane fx:id="cashierTablePanel">
                    <center>
                        <FlowPane fx:id="acceptPanel" alignment="CENTER">
                            <VBox spacing="10">
                                <Button fx:id="acceptOrderButton" text="Accept Order"/>
                                <Button fx:id="restockButton" text="Restock"/>
                                <Label fx:id="currencyLabel" text="$50"/>
                            </VBox>
                        </FlowPane>
                    </center>
                </BorderPane>
            </bottom>
        </BorderPane>
    </center>
</BorderPane>
```

### 3.4 Screen 2: Sushi Preparation Screen

#### 3.4.1 Purpose
Allow player to select ingredients and prepare the sushi order.

#### 3.4.2 Layout Structure
```
┌─────────────────────────────────────────────────────────────────────┐
│                        gameScreen (BorderPane)                       │
│  ┌───────────────────────────────────────────────────────────────┐  │
│  │                    sushiPanel (BorderPane)                     │  │
│  │  ┌─────────────────────────────────────────────────────────┐  │  │
│  │  │              orderDetailsPanel (BorderPane)              │  │  │
│  │  │  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌─────────┐ │  │  │
│  │  │  │patience  │  │ order    │  │ currency │  │ serve   │ │  │  │
│  │  │  │Panel     │  │ Panel    │  │ Panel    │  │ Panel   │ │  │  │
│  │  │  │          │  │          │  │          │  │         │ │  │  │
│  │  │  │ 85%      │  │ [Receipt]│  │ $50      │  │ [Serve] │ │  │  │
│  │  │  └──────────┘  └──────────┘  └──────────┘  └─────────┘ │  │  │
│  │  └─────────────────────────────────────────────────────────┘  │  │
│  │  ┌─────────────────────────────────────────────────────────┐  │  │
│  │  │               preparationPanel (BorderPane)              │  │  │
│  │  │  ┌───────────────────────────────────────────────────┐  │  │  │
│  │  │  │            ingredientPanel (GridPane)             │  │  │  │
│  │  │  │  ┌─────┐ ┌─────┐ ┌─────┐ ┌─────┐ ┌─────┐        │  │  │  │
│  │  │  │  │Rice │ │Salm │ │Tuna │ │Shrimp│ │Crab │        │  │  │  │
│  │  │  │  │ 20  │ │ 15  │ │ 15  │ │ 15  │ │ 10  │        │  │  │  │
│  │  │  │  └─────┘ └─────┘ └─────┘ └─────┘ └─────┘        │  │  │  │
│  │  │  │  ┌─────┐ ┌─────┐ ┌─────┐ ┌─────┐ ┌─────┐        │  │  │  │
│  │  │  │  │Eel  │ │Avoc │ │Cucum│ │Carrot│ │Nori │        │  │  │  │
│  │  │  │  │ 10  │ │ 15  │ │ 20  │ │ 20  │ │ 20  │        │  │  │  │
│  │  │  │  └─────┘ └─────┘ └─────┘ └─────┘ └─────┘        │  │  │  │
│  │  │  └───────────────────────────────────────────────────┘  │  │  │
│  │  │  ┌───────────────────────────────────────────────────┐  │  │  │
│  │  │  │              preparePanel (FlowPane)              │  │  │  │
│  │  │  │  ┌─────────────────────────────────────────────┐ │  │  │  │
│  │  │  │  │     Preparation Mat (Selected Items)        │ │  │  │  │
│  │  │  │  │     [Rice] [Salmon] [Nori]                  │ │  │  │  │
│  │  │  │  └─────────────────────────────────────────────┘ │  │  │  │
│  │  │  │  ┌──────────┐  ┌──────────┐  ┌──────────┐       │  │  │  │
│  │  │  │  │ [Clear]  │  │[Prepare] │  │ [Back]   │       │  │  │  │
│  │  │  │  └──────────┘  └──────────┘  └──────────┘       │  │  │  │
│  │  │  └───────────────────────────────────────────────────┘  │  │  │
│  │  └─────────────────────────────────────────────────────────┘  │  │
│  └───────────────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────────────┘
```

#### 3.4.3 Components
| Component ID | Type | Description |
|--------------|------|-------------|
| patienceLabel | Label | Shows remaining patience percentage |
| receiptButton | Button | Clickable to show order details |
| currencyLabel | Label | Shows current currency |
| serveButton | Button | Serves the prepared sushi |
| ingredientButton1-10 | Button | Buttons for each ingredient |
| ingredientStockLabel1-10 | Label | Shows stock count for each ingredient |
| preparationMatLabel | Label | Shows selected ingredients |
| clearButton | Button | Clears selected ingredients |
| prepareButton | Button | Finalizes the sushi preparation |
| backButton | Button | Returns to ordering screen |

#### 3.4.4 FXML Structure
```xml
<!-- preparation_screen.fxml -->
<BorderPane fx:id="gameScreen" xmlns:fx="http://javafx.com/fxml">
    <center>
        <BorderPane fx:id="sushiPanel">
            <top>
                <BorderPane fx:id="orderDetailsPanel">
                    <left>
                        <FlowPane fx:id="patiencePanel">
                            <Label fx:id="patienceLabel" text="Patience: 100%"/>
                        </FlowPane>
                    </left>
                    <center>
                        <FlowPane fx:id="orderPanel">
                            <Button fx:id="receiptButton" text="View Order"/>
                        </FlowPane>
                    </center>
                    <right>
                        <HBox>
                            <FlowPane fx:id="currencyPanel">
                                <Label fx:id="currencyLabel" text="$50"/>
                            </FlowPane>
                            <FlowPane fx:id="servePanel">
                                <Button fx:id="serveButton" text="Serve" disable="true"/>
                            </FlowPane>
                        </HBox>
                    </right>
                </BorderPane>
            </top>
            <center>
                <BorderPane fx:id="preparationPanel">
                    <center>
                        <GridPane fx:id="ingredientPanel" hgap="10" vgap="10">
                            <!-- Row 1 -->
                            <FlowPane fx:id="ingredientPanel01" GridPane.columnIndex="0" GridPane.rowIndex="0">
                                <VBox><Button fx:id="riceButton" text="Rice"/><Label fx:id="riceStock" text="20"/></VBox>
                            </FlowPane>
                            <!-- ... more ingredient panels ... -->
                        </GridPane>
                    </center>
                    <bottom>
                        <FlowPane fx:id="preparePanel" alignment="CENTER">
                            <VBox spacing="10">
                                <Label fx:id="preparationMatLabel" text="Selected: "/>
                                <HBox spacing="10">
                                    <Button fx:id="clearButton" text="Clear"/>
                                    <Button fx:id="prepareButton" text="Prepare"/>
                                    <Button fx:id="backButton" text="Back"/>
                                </HBox>
                            </VBox>
                        </FlowPane>
                    </bottom>
                </BorderPane>
            </center>
        </BorderPane>
    </center>
</BorderPane>
```

### 3.5 Screen 3: Restocking Screen

#### 3.5.1 Purpose
Allow player to replenish ingredient stocks using currency.

#### 3.5.2 Layout Structure
```
┌─────────────────────────────────────────────────────────────────────┐
│                        rootPane (BorderPane)                         │
│  ┌───────────────────────────────────────────────────────────────┐  │
│  │                 Header Panel (Currency Display)                │  │
│  │                        Currency: $50                           │  │
│  └───────────────────────────────────────────────────────────────┘  │
│  ┌───────────────────────────────────────────────────────────────┐  │
│  │               restockScreenPane (GridPane)                     │  │
│  │  ┌─────────────────┐  ┌─────────────────┐  ┌────────────────┐ │  │
│  │  │ Rice            │  │ Salmon          │  │ Tuna           │ │  │
│  │  │ Stock: 20/20    │  │ Stock: 15/15    │  │ Stock: 15/15   │ │  │
│  │  │ [Restock $2]    │  │ [Restock $5]    │  │ [Restock $6]   │ │  │
│  │  └─────────────────┘  └─────────────────┘  └────────────────┘ │  │
│  │  ┌─────────────────┐  ┌─────────────────┐  ┌────────────────┐ │  │
│  │  │ Shrimp          │  │ Crab            │  │ Eel            │ │  │
│  │  │ Stock: 15/15    │  │ Stock: 10/10    │  │ Stock: 10/10   │ │  │
│  │  │ [Restock $4]    │  │ [Restock $5]    │  │ [Restock $7]   │ │  │
│  │  └─────────────────┘  └─────────────────┘  └────────────────┘ │  │
│  │  ┌─────────────────┐  ┌─────────────────┐  ┌────────────────┐ │  │
│  │  │ Avocado         │  │ Cucumber        │  │ Carrot         │ │  │
│  │  │ Stock: 15/15    │  │ Stock: 20/20    │  │ Stock: 20/20   │ │  │
│  │  │ [Restock $3]    │  │ [Restock $2]    │  │ [Restock $2]   │ │  │
│  │  └─────────────────┘  └─────────────────┘  └────────────────┘ │  │
│  │  ┌─────────────────┐                                          │  │
│  │  │ Nori            │                                          │  │
│  │  │ Stock: 20/20    │                                          │  │
│  │  │ [Restock $2]    │                                          │  │
│  │  └─────────────────┘                                          │  │
│  └───────────────────────────────────────────────────────────────┘  │
│  ┌───────────────────────────────────────────────────────────────┐  │
│  │                      [Back] Button                             │  │
│  └───────────────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────────────┘
```

#### 3.5.3 Components
| Component ID | Type | Description |
|--------------|------|-------------|
| currencyLabel | Label | Shows current currency |
| ingredientLabel1-10 | Label | Shows ingredient name |
| stockLabel1-10 | Label | Shows current/max stock |
| restockButton1-10 | Button | Restocks specific ingredient |
| backButton | Button | Returns to previous screen |

#### 3.5.4 FXML Structure
```xml
<!-- restocking_screen.fxml -->
<BorderPane fx:id="rootPane" xmlns:fx="http://javafx.com/fxml">
    <top>
        <FlowPane alignment="CENTER">
            <Label fx:id="currencyLabel" text="Currency: $50"/>
        </FlowPane>
    </top>
    <center>
        <GridPane fx:id="restockScreenPane" hgap="20" vgap="20" alignment="CENTER">
            <!-- Row 1 -->
            <VBox fx:id="ingredientsPanel01" GridPane.columnIndex="0" GridPane.rowIndex="0">
                <Label fx:id="ingredientLabel1" text="Rice"/>
                <Label fx:id="stockLabel1" text="Stock: 20/20"/>
                <Button fx:id="restockButton1" text="Restock $2"/>
            </VBox>
            <!-- ... more ingredient panels ... -->
        </GridPane>
    </center>
    <bottom>
        <FlowPane alignment="CENTER">
            <Button fx:id="backButton" text="Back"/>
        </FlowPane>
    </bottom>
</BorderPane>
```

### 3.6 Common UI Elements

#### 3.6.1 Color Scheme (Suggested)
| Element | Color | Hex Code |
|---------|-------|----------|
| Background | Light Cream | #FFF8E7 |
| Primary Buttons | Salmon Pink | #FA8072 |
| Secondary Buttons | Sea Green | #2E8B57 |
| Text | Dark Brown | #3E2723 |
| Accent | Gold | #FFD700 |
| Warning (Low Patience) | Red | #FF0000 |

#### 3.6.2 Font Recommendations
- Primary Font: Arial or System Default
- Size: 14px for body, 18px for headers, 24px for titles

---

## 4. Data Models

### 4.1 Class Diagram

```mermaid
classDiagram
    class Game {
        -Player player
        -Customer currentCustomer
        -List~Ingredient~ ingredients
        -GameState currentState
        +startGame()
        +generateCustomer()
        +processOrder()
        +endGame()
    }
    
    class Player {
        -int currency
        -List~Ingredient~ selectedIngredients
        +getCurrency() int
        +addCurrency(int amount)
        +spendCurrency(int amount) boolean
        +addIngredient(Ingredient ing)
        +clearSelectedIngredients()
        +getSelectedIngredients() List~Ingredient~
    }
    
    class Customer {
        -String name
        -Order order
        -int patience
        -int maxPatience
        +getOrder() Order
        +getPatience() int
        +decreasePatience(int amount)
        +isPatient() boolean
    }
    
    class Order {
        -SushiType sushiType
        -List~Ingredient~ requiredIngredients
        -int basePrice
        +getSushiType() SushiType
        +getRequiredIngredients() List~Ingredient~
        +getBasePrice() int
        +checkOrder(List~Ingredient~ provided) boolean
    }
    
    class Ingredient {
        -String name
        -int currentStock
        -int maxStock
        -int restockCost
        +getName() String
        +getCurrentStock() int
        +getMaxStock() int
        +useIngredient() boolean
        +restock()
        +getRestockCost() int
    }
    
    class SushiType {
        <<enumeration>>
        SALMON_NIGIRI
        TUNA_NIGIRI
        SHRIMP_NIGIRI
        CALIFORNIA_ROLL
        SALMON_ROLL
        TUNA_ROLL
        VEGETABLE_ROLL
        DRAGON_ROLL
        RAINBOW_ROLL
    }
    
    class GameState {
        <<enumeration>>
        MAIN_MENU
        ORDERING
        PREPARING
        RESTOCKING
        GAME_OVER
    }
    
    Game --> Player
    Game --> Customer
    Game --> Ingredient
    Game --> GameState
    Customer --> Order
    Order --> SushiType
    Order --> Ingredient
    Player --> Ingredient
```

### 4.2 Class Specifications

#### 4.2.1 Game Class
**Purpose**: Main game controller that manages game flow and state.

```java
public class Game {
    // Attributes
    private Player player;
    private Customer currentCustomer;
    private List<Ingredient> ingredients;
    private GameState currentState;
    private int customersServed;
    private int totalCustomers; // Optional: for win condition
    
    // Constructor
    public Game() {
        this.player = new Player();
        this.ingredients = initializeIngredients();
        this.currentState = GameState.ORDERING;
        this.customersServed = 0;
    }
    
    // Methods
    public void startGame();                    // Initialize game
    public Customer generateCustomer();         // Create new customer with random order
    public boolean processOrder();              // Check if prepared sushi matches order
    public void calculatePayment();             // Calculate and add earnings
    public void endGame();                      // Handle game over
    public GameState getCurrentState();         // Get current game state
    public void setCurrentState(GameState s);   // Change game state
    
    // Getters
    public Player getPlayer();
    public Customer getCurrentCustomer();
    public List<Ingredient> getIngredients();
    public Ingredient getIngredientByName(String name);
}
```

#### 4.2.2 Player Class
**Purpose**: Represents the player and their resources.

```java
public class Player {
    // Attributes
    private int currency;
    private List<Ingredient> selectedIngredients;
    
    // Constants
    private static final int STARTING_CURRENCY = 50;
    
    // Constructor
    public Player() {
        this.currency = STARTING_CURRENCY;
        this.selectedIngredients = new ArrayList<>();
    }
    
    // Methods
    public int getCurrency();
    public void addCurrency(int amount);
    public boolean spendCurrency(int amount);   // Returns false if insufficient funds
    public void addIngredient(Ingredient ing);  // Add to selected ingredients
    public void clearSelectedIngredients();     // Clear preparation mat
    public List<Ingredient> getSelectedIngredients();
    public boolean canAfford(int amount);       // Check if player has enough currency
}
```

#### 4.2.3 Customer Class
**Purpose**: Represents a customer with their order and patience.

```java
public class Customer {
    // Attributes
    private String name;
    private Order order;
    private int patience;
    private int maxPatience;
    
    // Constants
    private static final int DEFAULT_MAX_PATIENCE = 100;
    
    // Constructor
    public Customer(String name, Order order) {
        this.name = name;
        this.order = order;
        this.maxPatience = DEFAULT_MAX_PATIENCE;
        this.patience = maxPatience;
    }
    
    // Methods
    public String getName();
    public Order getOrder();
    public int getPatience();
    public int getMaxPatience();
    public void decreasePatience(int amount);   // Decrease patience over time
    public boolean isPatient();                 // Returns true if patience > 0
    public double getPatiencePercentage();      // Returns patience as percentage
}
```

#### 4.2.4 Order Class
**Purpose**: Represents a sushi order with required ingredients.

```java
public class Order {
    // Attributes
    private SushiType sushiType;
    private List<Ingredient> requiredIngredients;
    private int basePrice;
    
    // Constructor
    public Order(SushiType sushiType) {
        this.sushiType = sushiType;
        this.requiredIngredients = getIngredientsForSushi(sushiType);
        this.basePrice = getPriceForSushi(sushiType);
    }
    
    // Methods
    public SushiType getSushiType();
    public List<Ingredient> getRequiredIngredients();
    public int getBasePrice();
    public boolean checkOrder(List<Ingredient> providedIngredients);  // Verify order correctness
    public String getOrderDescription();        // Human-readable order description
    
    // Static helper methods
    private static List<Ingredient> getIngredientsForSushi(SushiType type);
    private static int getPriceForSushi(SushiType type);
}
```

#### 4.2.5 Ingredient Class
**Purpose**: Represents an ingredient with stock management.

```java
public class Ingredient {
    // Attributes
    private String name;
    private int currentStock;
    private int maxStock;
    private int restockCost;
    
    // Constructor
    public Ingredient(String name, int maxStock, int restockCost) {
        this.name = name;
        this.maxStock = maxStock;
        this.currentStock = maxStock;  // Start fully stocked
        this.restockCost = restockCost;
    }
    
    // Methods
    public String getName();
    public int getCurrentStock();
    public int getMaxStock();
    public int getRestockCost();
    public boolean useIngredient();     // Decrease stock by 1, returns false if empty
    public void restock();              // Restore to max stock
    public boolean isAvailable();       // Returns true if currentStock > 0
    public boolean needsRestock();      // Returns true if currentStock < maxStock
}
```

#### 4.2.6 SushiType Enum
**Purpose**: Defines all available sushi types in the game.

```java
public enum SushiType {
    SALMON_NIGIRI("Salmon Nigiri", 5),
    TUNA_NIGIRI("Tuna Nigiri", 6),
    SHRIMP_NIGIRI("Shrimp Nigiri", 5),
    CALIFORNIA_ROLL("California Roll", 8),
    SALMON_ROLL("Salmon Roll", 7),
    TUNA_ROLL("Tuna Roll", 7),
    VEGETABLE_ROLL("Vegetable Roll", 6),
    DRAGON_ROLL("Dragon Roll", 10),
    RAINBOW_ROLL("Rainbow Roll", 12);
    
    private final String displayName;
    private final int basePrice;
    
    SushiType(String displayName, int basePrice) {
        this.displayName = displayName;
        this.basePrice = basePrice;
    }
    
    public String getDisplayName() { return displayName; }
    public int getBasePrice() { return basePrice; }
}
```

#### 4.2.7 GameState Enum
**Purpose**: Defines all possible game states.

```java
public enum GameState {
    MAIN_MENU,      // Initial menu (optional for prototype)
    ORDERING,       // Customer is ordering
    PREPARING,      // Player is preparing sushi
    RESTOCKING,     // Player is restocking ingredients
    GAME_OVER       // Game has ended
}
```

### 4.3 Ingredient Configuration

| Ingredient Name | Variable Name | Max Stock | Restock Cost |
|-----------------|---------------|-----------|--------------|
| Rice | rice | 20 | $2 |
| Salmon | salmon | 15 | $5 |
| Tuna | tuna | 15 | $6 |
| Shrimp | shrimp | 15 | $4 |
| Crab | crab | 10 | $5 |
| Eel | eel | 10 | $7 |
| Avocado | avocado | 15 | $3 |
| Cucumber | cucumber | 20 | $2 |
| Carrot | carrot | 20 | $2 |
| Nori (Seaweed) | nori | 20 | $2 |

### 4.4 Sushi Recipe Configuration

| Sushi Type | Required Ingredients (in order) |
|------------|--------------------------------|
| SALMON_NIGIRI | Rice, Salmon |
| TUNA_NIGIRI | Rice, Tuna |
| SHRIMP_NIGIRI | Rice, Shrimp |
| CALIFORNIA_ROLL | Rice, Crab, Avocado, Cucumber, Nori |
| SALMON_ROLL | Rice, Salmon, Nori |
| TUNA_ROLL | Rice, Tuna, Nori |
| VEGETABLE_ROLL | Rice, Avocado, Cucumber, Carrot, Nori |
| DRAGON_ROLL | Rice, Eel, Avocado, Cucumber, Nori |
| RAINBOW_ROLL | Rice, Salmon, Tuna, Shrimp, Avocado, Nori |

---

## 5. Game States

### 5.1 State Machine Diagram

```mermaid
stateDiagram-v2
    [*] --> ORDERING: Game Start
    
    ORDERING --> PREPARING: Accept Order
    ORDERING --> RESTOCKING: Click Restock
    ORDERING --> GAME_OVER: No Currency & Cannot Serve
    
    PREPARING --> ORDERING: Serve Sushi
    PREPARING --> RESTOCKING: Need Ingredients
    PREPARING --> ORDERING: Cancel/Back
    
    RESTOCKING --> ORDERING: Back from Restock
    RESTOCKING --> PREPARING: Back to Preparation
    
    GAME_OVER --> [*]: Exit Game
```

### 5.2 State Descriptions

#### 5.2.1 ORDERING State
**Description**: The default state where customers arrive and place orders.

**Entry Actions**:
- Generate new customer (if none exists)
- Display customer and their order
- Start patience timer

**Valid Transitions**:
- → PREPARING: When player clicks "Accept Order"
- → RESTOCKING: When player clicks "Restock" button
- → GAME_OVER: When player cannot serve and has no money

**Exit Actions**:
- Pause patience timer (if going to RESTOCKING)
- Store current customer state

#### 5.2.2 PREPARING State
**Description**: The state where the player prepares sushi.

**Entry Actions**:
- Display preparation screen
- Show current order on receipt
- Resume patience timer
- Enable ingredient buttons

**Valid Transitions**:
- → ORDERING: When player serves sushi (success or fail)
- → RESTOCKING: When player needs to restock
- → ORDERING: When player clicks "Back" (cancels order)

**Exit Actions**:
- Clear selected ingredients (if served)
- Calculate payment (if successful)
- Update customer patience

#### 5.2.3 RESTOCKING State
**Description**: The state where the player restocks ingredients.

**Entry Actions**:
- Display restocking screen
- Show all ingredients with current stock
- Pause patience timer

**Valid Transitions**:
- → ORDERING: When player clicks "Back" (from ordering)
- → PREPARING: When player clicks "Back" (from preparing)

**Exit Actions**:
- Resume patience timer
- Update UI with new stock levels

#### 5.2.4 GAME_OVER State
**Description**: The end state when the game is over.

**Entry Conditions**:
- Player has $0 and cannot restock essential ingredients
- Optional: Player has served target number of customers (win)

**Entry Actions**:
- Display game over screen
- Show final statistics (customers served, total earnings)

**Valid Transitions**:
- → Exit: Player closes game
- → ORDERING: Player restarts game (optional)

### 5.3 State Transition Table

| Current State | Event | Next State | Condition |
|---------------|-------|------------|-----------|
| ORDERING | Accept Order | PREPARING | Customer exists |
| ORDERING | Click Restock | RESTOCKING | Always |
| ORDERING | Customer Leaves | ORDERING | Patience = 0, generate new customer |
| ORDERING | No Resources | GAME_OVER | Currency = 0 AND cannot make any order |
| PREPARING | Serve | ORDERING | Sushi prepared |
| PREPARING | Click Restock | RESTOCKING | Always |
| PREPARING | Click Back | ORDERING | Always |
| PREPARING | Patience Depleted | ORDERING | Patience = 0 |
| RESTOCKING | Click Back | Previous State | Always |
| RESTOCKING | Restock Item | RESTOCKING | Has enough currency |
| GAME_OVER | Restart | ORDERING | Player chooses restart |
| GAME_OVER | Exit | Exit | Player closes game |

### 5.4 Timer Management

#### 5.4.1 Patience Timer
- **Type**: JavaFX Timeline or AnimationTimer
- **Interval**: Decreases patience by 1 every 1 second
- **Active States**: ORDERING, PREPARING
- **Paused States**: RESTOCKING, GAME_OVER

```java
// Example Timer Implementation
Timeline patienceTimer = new Timeline(
    new KeyFrame(Duration.seconds(1), event -> {
        if (currentCustomer != null && currentCustomer.isPatient()) {
            currentCustomer.decreasePatience(1);
            updatePatienceDisplay();
            
            if (!currentCustomer.isPatient()) {
                handleCustomerLeft();
            }
        }
    })
);
patienceTimer.setCycleCount(Timeline.INDEFINITE);
```

---

## 6. Input Handling

### 6.1 Input Events Overview

The game uses mouse-based input through JavaFX button clicks and UI interactions.

### 6.2 Ordering Screen Events

| Component | Event Type | Handler Method | Action |
|-----------|------------|----------------|--------|
| acceptOrderButton | onAction | handleAcceptOrder() | Transition to PREPARING state |
| restockButton | onAction | handleGoToRestock() | Transition to RESTOCKING state |

#### 6.2.1 Event Handler Implementations

```java
// OrderingScreenController.java

@FXML
private void handleAcceptOrder(ActionEvent event) {
    // Validate customer exists
    if (game.getCurrentCustomer() == null) {
        return;
    }
    
    // Change state to PREPARING
    game.setCurrentState(GameState.PREPARING);
    
    // Load preparation screen
    loadScreen("preparation_screen.fxml");
}

@FXML
private void handleGoToRestock(ActionEvent event) {
    // Store previous state for return
    previousState = game.getCurrentState();
    
    // Change state to RESTOCKING
    game.setCurrentState(GameState.RESTOCKING);
    
    // Pause patience timer
    pausePatienceTimer();
    
    // Load restocking screen
    loadScreen("restocking_screen.fxml");
}
```

### 6.3 Preparation Screen Events

| Component | Event Type | Handler Method | Action |
|-----------|------------|----------------|--------|
| ingredientButton1-10 | onAction | handleIngredientClick() | Add ingredient to selection |
| receiptButton | onAction | handleViewReceipt() | Show order details popup |
| clearButton | onAction | handleClearSelection() | Clear selected ingredients |
| prepareButton | onAction | handlePrepare() | Finalize sushi preparation |
| serveButton | onAction | handleServe() | Serve sushi to customer |
| backButton | onAction | handleBack() | Return to ordering screen |

#### 6.3.1 Event Handler Implementations

```java
// PreparationScreenController.java

@FXML
private void handleIngredientClick(ActionEvent event) {
    Button clickedButton = (Button) event.getSource();
    String ingredientName = clickedButton.getId().replace("Button", "");
    
    Ingredient ingredient = game.getIngredientByName(ingredientName);
    
    // Check if ingredient is available
    if (ingredient != null && ingredient.isAvailable()) {
        // Add to player's selection
        game.getPlayer().addIngredient(ingredient);
        
        // Use one unit of ingredient
        ingredient.useIngredient();
        
        // Update UI
        updateIngredientDisplay(ingredient);
        updatePreparationMat();
    }
}

@FXML
private void handleViewReceipt(ActionEvent event) {
    // Show popup/dialog with order details
    Order currentOrder = game.getCurrentCustomer().getOrder();
    
    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setTitle("Order Receipt");
    alert.setHeaderText(currentOrder.getSushiType().getDisplayName());
    alert.setContentText("Required: " + currentOrder.getOrderDescription());
    alert.showAndWait();
}

@FXML
private void handleClearSelection(ActionEvent event) {
    // Return ingredients to stock (optional: may not return)
    // For simplicity, ingredients are lost when cleared
    
    // Clear player's selection
    game.getPlayer().clearSelectedIngredients();
    
    // Update UI
    updatePreparationMat();
}

@FXML
private void handlePrepare(ActionEvent event) {
    // Mark sushi as prepared
    sushiPrepared = true;
    
    // Enable serve button
    serveButton.setDisable(false);
    
    // Disable ingredient buttons and prepare button
    disableIngredientButtons();
    prepareButton.setDisable(true);
}

@FXML
private void handleServe(ActionEvent event) {
    // Check if order is correct
    Order currentOrder = game.getCurrentCustomer().getOrder();
    List<Ingredient> selectedIngredients = game.getPlayer().getSelectedIngredients();
    
    boolean orderCorrect = currentOrder.checkOrder(selectedIngredients);
    
    if (orderCorrect) {
        // Calculate payment
        int payment = calculatePayment();
        game.getPlayer().addCurrency(payment);
        
        // Show success message
        showMessage("Order served successfully! Earned $" + payment);
    } else {
        // Show failure message
        showMessage("Wrong order! Customer is unhappy.");
    }
    
    // Clear selection and generate new customer
    game.getPlayer().clearSelectedIngredients();
    game.generateCustomer();
    
    // Return to ordering screen
    game.setCurrentState(GameState.ORDERING);
    loadScreen("ordering_screen.fxml");
}

@FXML
private void handleBack(ActionEvent event) {
    // Clear any selected ingredients
    game.getPlayer().clearSelectedIngredients();
    
    // Return to ordering screen
    game.setCurrentState(GameState.ORDERING);
    loadScreen("ordering_screen.fxml");
}
```

### 6.4 Restocking Screen Events

| Component | Event Type | Handler Method | Action |
|-----------|------------|----------------|--------|
| restockButton1-10 | onAction | handleRestock() | Restock specific ingredient |
| backButton | onAction | handleBack() | Return to previous screen |

#### 6.4.1 Event Handler Implementations

```java
// RestockingScreenController.java

@FXML
private void handleRestock(ActionEvent event) {
    Button clickedButton = (Button) event.getSource();
    String ingredientName = getIngredientNameFromButton(clickedButton);
    
    Ingredient ingredient = game.getIngredientByName(ingredientName);
    
    if (ingredient != null) {
        int cost = ingredient.getRestockCost();
        
        // Check if player can afford
        if (game.getPlayer().canAfford(cost)) {
            // Spend currency
            game.getPlayer().spendCurrency(cost);
            
            // Restock ingredient
            ingredient.restock();
            
            // Update UI
            updateIngredientDisplay(ingredient);
            updateCurrencyDisplay();
        } else {
            showMessage("Not enough currency!");
        }
    }
}

@FXML
private void handleBack(ActionEvent event) {
    // Resume patience timer
    resumePatienceTimer();
    
    // Return to previous state
    game.setCurrentState(previousState);
    
    if (previousState == GameState.ORDERING) {
        loadScreen("ordering_screen.fxml");
    } else if (previousState == GameState.PREPARING) {
        loadScreen("preparation_screen.fxml");
    }
}
```

### 6.5 Keyboard Shortcuts (Optional)

For enhanced usability, keyboard shortcuts can be added:

| Key | Action | Screen |
|-----|--------|--------|
| Enter | Accept Order / Serve | Ordering / Preparing |
| Escape | Back / Cancel | All screens |
| R | Go to Restock | Ordering / Preparing |
| 1-9 | Select Ingredient | Preparing |
| C | Clear Selection | Preparing |
| P | Prepare | Preparing |

---

## 7. Technical Architecture

### 7.1 Maven Project Structure

```
sushi-bar-simulator/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── sushiBar/
│   │   │           ├── Main.java
│   │   │           ├── controller/
│   │   │           │   ├── OrderingScreenController.java
│   │   │           │   ├── PreparationScreenController.java
│   │   │           │   └── RestockingScreenController.java
│   │   │           ├── model/
│   │   │           │   ├── Game.java
│   │   │           │   ├── Player.java
│   │   │           │   ├── Customer.java
│   │   │           │   ├── Order.java
│   │   │           │   ├── Ingredient.java
│   │   │           │   ├── SushiType.java
│   │   │           │   └── GameState.java
│   │   │           └── util/
│   │   │               ├── ScreenManager.java
│   │   │               └── GameTimer.java
│   │   └── resources/
│   │       └── com/
│   │           └── sushiBar/
│   │               ├── view/
│   │               │   ├── ordering_screen.fxml
│   │               │   ├── preparation_screen.fxml
│   │               │   └── restocking_screen.fxml
│   │               ├── css/
│   │               │   └── styles.css
│   │               └── images/
│   │                   ├── ingredients/
│   │                   │   ├── rice.png
│   │                   │   ├── salmon.png
│   │                   │   └── ... (other ingredients)
│   │                   └── customers/
│   │                       └── customer1.png
│   └── test/
│       └── java/
│           └── com/
│               └── sushiBar/
│                   └── model/
│                       ├── GameTest.java
│                       └── OrderTest.java
└── README.md
```

### 7.2 Maven POM Configuration

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.sushiBar</groupId>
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

        <!-- Testing Dependencies -->
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter</artifactId>
            <version>5.9.0</version>
            <scope>test</scope>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <!-- Compiler Plugin -->
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-compiler-plugin</artifactId>
                <version>3.10.1</version>
                <configuration>
                    <source>17</source>
                    <target>17</target>
                </configuration>
            </plugin>

            <!-- JavaFX Maven Plugin -->
            <plugin>
                <groupId>org.openjfx</groupId>
                <artifactId>javafx-maven-plugin</artifactId>
                <version>0.0.8</version>
                <configuration>
                    <mainClass>com.sushiBar.Main</mainClass>
                </configuration>
            </plugin>
        </plugins>
    </build>
</project>
```

### 7.3 Package Organization

#### 7.3.1 com.sushiBar (Root Package)
Contains the main application entry point.

**Main.java** - Application entry point
```java
package com.sushiBar;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    
    private static Stage primaryStage;
    private static Game game;
    
    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;
        game = new Game();
        
        // Load initial screen
        Parent root = FXMLLoader.load(
            getClass().getResource("/com/sushiBar/view/ordering_screen.fxml")
        );
        
        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(
            getClass().getResource("/com/sushiBar/css/styles.css").toExternalForm()
        );
        
        stage.setTitle("Sushi Bar Simulator");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
    
    public static Stage getPrimaryStage() {
        return primaryStage;
    }
    
    public static Game getGame() {
        return game;
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
```

#### 7.3.2 com.sushiBar.controller (Controller Package)
Contains FXML controllers for each screen.

- **OrderingScreenController.java** - Handles ordering screen logic
- **PreparationScreenController.java** - Handles preparation screen logic
- **RestockingScreenController.java** - Handles restocking screen logic

#### 7.3.3 com.sushiBar.model (Model Package)
Contains all game data models.

- **Game.java** - Main game controller
- **Player.java** - Player data and actions
- **Customer.java** - Customer data
- **Order.java** - Order data and validation
- **Ingredient.java** - Ingredient data and stock management
- **SushiType.java** - Enum for sushi types
- **GameState.java** - Enum for game states

#### 7.3.4 com.sushiBar.util (Utility Package)
Contains helper classes.

- **ScreenManager.java** - Handles screen transitions
- **GameTimer.java** - Manages patience timer

### 7.4 Resource Organization

#### 7.4.1 FXML Files (/resources/com/sushiBar/view/)
- ordering_screen.fxml
- preparation_screen.fxml
- restocking_screen.fxml

#### 7.4.2 CSS Files (/resources/com/sushiBar/css/)
- styles.css - Main stylesheet

#### 7.4.3 Image Files (/resources/com/sushiBar/images/)
- /ingredients/ - Ingredient icons
- /customers/ - Customer avatars (optional)

### 7.5 Dependencies Summary

| Dependency | Version | Purpose |
|------------|---------|---------|
| JavaFX Controls | 17.0.2 | UI components |
| JavaFX FXML | 17.0.2 | FXML loading |
| JavaFX Graphics | 17.0.2 | Graphics rendering |
| JUnit Jupiter | 5.9.0 | Unit testing |

---

## 8. Implementation Notes

### 8.1 Beginner-Friendly Coding Guidelines

This section provides guidance for implementing the game in a simple, straightforward manner suitable for beginner programmers.

#### 8.1.1 Variable Naming Conventions
Use clear, descriptive variable names:

```java
// GOOD - Clear and descriptive
int playerCurrency;
String customerName;
List<Ingredient> selectedIngredients;
boolean isSushiPrepared;

// AVOID - Unclear or abbreviated
int pc;
String cn;
List<Ingredient> si;
boolean sp;
```

#### 8.1.2 Method Naming Conventions
Use verb-based names that describe the action:

```java
// GOOD - Describes what the method does
public void addIngredientToSelection(Ingredient ingredient) { }
public boolean checkIfOrderIsCorrect() { }
public void updatePatienceDisplay() { }

// AVOID - Vague or unclear
public void process() { }
public boolean check() { }
public void update() { }
```

#### 8.1.3 Code Organization
Keep methods short and focused on one task:

```java
// GOOD - Single responsibility
public void handleServeButton() {
    if (checkIfOrderIsCorrect()) {
        calculateAndAddPayment();
        showSuccessMessage();
    } else {
        showFailureMessage();
    }
    prepareForNextCustomer();
}

// AVOID - Too many responsibilities in one method
public void handleServeButton() {
    // 100+ lines of code doing everything
}
```

### 8.2 Step-by-Step Implementation Order

Follow this order to build the game incrementally:

#### Phase 1: Project Setup
1. Create Maven project with correct structure
2. Add JavaFX dependencies to pom.xml
3. Create Main.java with basic JavaFX application
4. Verify the application runs with a blank window

#### Phase 2: Data Models
1. Create GameState enum
2. Create SushiType enum
3. Create Ingredient class
4. Create Order class
5. Create Customer class
6. Create Player class
7. Create Game class

#### Phase 3: Basic UI
1. Create ordering_screen.fxml with basic layout
2. Create OrderingScreenController with placeholder methods
3. Test navigation from Main to ordering screen
4. Create preparation_screen.fxml
5. Create PreparationScreenController
6. Create restocking_screen.fxml
7. Create RestockingScreenController

#### Phase 4: Screen Navigation
1. Implement ScreenManager utility
2. Add navigation between screens
3. Test all screen transitions

#### Phase 5: Game Logic
1. Implement ingredient selection in preparation screen
2. Implement order checking logic
3. Implement currency system
4. Implement restocking logic
5. Implement patience timer

#### Phase 6: Polish
1. Add CSS styling
2. Add images (optional)
3. Test complete game flow
4. Fix bugs and edge cases

### 8.3 Common Pitfalls to Avoid

#### 8.3.1 FXML Controller Connection
Always ensure the controller is properly linked in FXML:

```xml
<!-- In FXML file -->
<BorderPane fx:controller="com.sushiBar.controller.OrderingScreenController">
```

#### 8.3.2 Resource Loading
Use the correct path format for resources:

```java
// CORRECT
getClass().getResource("/com/sushiBar/view/ordering_screen.fxml")

// INCORRECT - Missing leading slash
getClass().getResource("com/sushiBar/view/ordering_screen.fxml")
```

#### 8.3.3 FXML ID Matching
Ensure @FXML annotated fields match the fx:id in FXML:

```java
// In Controller
@FXML
private Button acceptOrderButton;  // Must match fx:id exactly
```

```xml
<!-- In FXML -->
<Button fx:id="acceptOrderButton" text="Accept Order"/>
```

#### 8.3.4 Null Checks
Always check for null before using objects:

```java
public void handleAcceptOrder() {
    Customer customer = game.getCurrentCustomer();
    
    // Always check for null
    if (customer == null) {
        System.out.println("No customer available");
        return;
    }
    
    // Safe to proceed
    Order order = customer.getOrder();
}
```

### 8.4 Testing Recommendations

#### 8.4.1 Manual Testing Checklist
- [ ] Game starts without errors
- [ ] Customer appears with order
- [ ] Accept order navigates to preparation screen
- [ ] Clicking ingredients adds them to selection
- [ ] Ingredient stock decreases when used
- [ ] Clear button removes selected ingredients
- [ ] Prepare button enables serve button
- [ ] Correct order gives payment
- [ ] Incorrect order shows failure message
- [ ] Restock screen shows all ingredients
- [ ] Restocking deducts currency
- [ ] Restocking increases stock
- [ ] Back buttons return to correct screens
- [ ] Patience decreases over time
- [ ] Customer leaves when patience reaches 0
- [ ] Game over triggers when appropriate

#### 8.4.2 Unit Test Examples

```java
// OrderTest.java
@Test
void testCorrectOrderValidation() {
    Order order = new Order(SushiType.SALMON_NIGIRI);
    
    List<Ingredient> provided = Arrays.asList(
        new Ingredient("Rice", 20, 2),
        new Ingredient("Salmon", 15, 5)
    );
    
    assertTrue(order.checkOrder(provided));
}

@Test
void testIncorrectOrderValidation() {
    Order order = new Order(SushiType.SALMON_NIGIRI);
    
    List<Ingredient> provided = Arrays.asList(
        new Ingredient("Rice", 20, 2),
        new Ingredient("Tuna", 15, 6)  // Wrong ingredient
    );
    
    assertFalse(order.checkOrder(provided));
}
```

### 8.5 Simplified Implementation Examples

#### 8.5.1 Simple Ingredient Class

```java
package com.sushiBar.model;

/**
 * Represents an ingredient in the sushi bar.
 * Simple implementation for beginner programmers.
 */
public class Ingredient {
    
    // What is this ingredient called?
    private String name;
    
    // How many do we have right now?
    private int currentStock;
    
    // What's the maximum we can hold?
    private int maxStock;
    
    // How much does it cost to restock?
    private int restockCost;
    
    /**
     * Create a new ingredient.
     * Starts with full stock.
     */
    public Ingredient(String name, int maxStock, int restockCost) {
        this.name = name;
        this.maxStock = maxStock;
        this.currentStock = maxStock;  // Start fully stocked
        this.restockCost = restockCost;
    }
    
    /**
     * Get the name of this ingredient.
     */
    public String getName() {
        return name;
    }
    
    /**
     * Get how many we have in stock.
     */
    public int getCurrentStock() {
        return currentStock;
    }
    
    /**
     * Get the maximum stock capacity.
     */
    public int getMaxStock() {
        return maxStock;
    }
    
    /**
     * Get the cost to restock this ingredient.
     */
    public int getRestockCost() {
        return restockCost;
    }
    
    /**
     * Use one unit of this ingredient.
     * Returns true if successful, false if out of stock.
     */
    public boolean useIngredient() {
        // Check if we have any in stock
        if (currentStock > 0) {
            currentStock = currentStock - 1;
            return true;  // Successfully used
        } else {
            return false;  // Out of stock!
        }
    }
    
    /**
     * Restock this ingredient to maximum.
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
}
```

#### 8.5.2 Simple Screen Navigation

```java
package com.sushiBar.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.sushiBar.Main;

/**
 * Helper class to switch between screens.
 * Simple implementation for beginner programmers.
 */
public class ScreenManager {
    
    /**
     * Load a new screen and display it.
     * 
     * @param fxmlFileName The name of the FXML file (e.g., "ordering_screen.fxml")
     */
    public static void loadScreen(String fxmlFileName) {
        try {
            // Build the full path to the FXML file
            String fullPath = "/com/sushiBar/view/" + fxmlFileName;
            
            // Load the FXML file
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(ScreenManager.class.getResource(fullPath));
            Parent root = loader.load();
            
            // Get the main stage from our Main class
            Stage stage = Main.getPrimaryStage();
            
            // Create a new scene with the loaded FXML
            Scene scene = new Scene(root, 800, 600);
            
            // Add our CSS stylesheet
            scene.getStylesheets().add(
                ScreenManager.class.getResource("/com/sushiBar/css/styles.css").toExternalForm()
            );
            
            // Show the new scene
            stage.setScene(scene);
            
        } catch (Exception e) {
            // If something goes wrong, print the error
            System.out.println("Error loading screen: " + fxmlFileName);
            e.printStackTrace();
        }
    }
}
```

#### 8.5.3 Simple Order Checking

```java
/**
 * Check if the provided ingredients match this order.
 * Simple implementation that checks ingredient names.
 */
public boolean checkOrder(List<Ingredient> providedIngredients) {
    // Get the required ingredients for this order
    List<String> requiredNames = new ArrayList<>();
    for (Ingredient ing : requiredIngredients) {
        requiredNames.add(ing.getName());
    }
    
    // Get the names of provided ingredients
    List<String> providedNames = new ArrayList<>();
    for (Ingredient ing : providedIngredients) {
        providedNames.add(ing.getName());
    }
    
    // Sort both lists so order doesn't matter
    Collections.sort(requiredNames);
    Collections.sort(providedNames);
    
    // Check if they match
    return requiredNames.equals(providedNames);
}
```

### 8.6 CSS Styling Guide

#### 8.6.1 Basic Stylesheet

```css
/* styles.css */

/* Root styling */
.root {
    -fx-background-color: #FFF8E7;
    -fx-font-family: "Arial";
    -fx-font-size: 14px;
}

/* Button styling */
.button {
    -fx-background-color: #FA8072;
    -fx-text-fill: white;
    -fx-font-size: 14px;
    -fx-padding: 10px 20px;
    -fx-cursor: hand;
}

.button:hover {
    -fx-background-color: #E76F61;
}

.button:disabled {
    -fx-background-color: #CCCCCC;
    -fx-text-fill: #666666;
}

/* Ingredient button styling */
.ingredient-button {
    -fx-background-color: #2E8B57;
    -fx-text-fill: white;
    -fx-min-width: 80px;
    -fx-min-height: 60px;
}

.ingredient-button:hover {
    -fx-background-color: #267349;
}

/* Label styling */
.label {
    -fx-text-fill: #3E2723;
}

.currency-label {
    -fx-font-size: 18px;
    -fx-font-weight: bold;
    -fx-text-fill: #FFD700;
}

.patience-label {
    -fx-font-size: 16px;
}

.patience-low {
    -fx-text-fill: #FF0000;
}

/* Panel styling */
.panel {
    -fx-padding: 10px;
    -fx-background-color: #FFFFFF;
    -fx-border-color: #CCCCCC;
    -fx-border-radius: 5px;
    -fx-background-radius: 5px;
}

/* Preparation mat styling */
.preparation-mat {
    -fx-background-color: #8B4513;
    -fx-padding: 20px;
    -fx-border-radius: 10px;
    -fx-background-radius: 10px;
}
```

### 8.7 Error Handling Guidelines

#### 8.7.1 User-Friendly Error Messages

```java
// Instead of technical errors, show friendly messages
public void handleRestock(Ingredient ingredient) {
    if (!player.canAfford(ingredient.getRestockCost())) {
        // GOOD - Friendly message
        showAlert("Not Enough Money", 
            "You need $" + ingredient.getRestockCost() + 
            " to restock " + ingredient.getName() + 
            ". You only have $" + player.getCurrency() + ".");
        
        // AVOID - Technical message
        // throw new InsufficientFundsException();
    }
}
```

#### 8.7.2 Graceful Degradation

```java
// If something fails, continue gracefully
public void loadCustomerImage(String imagePath) {
    try {
        Image image = new Image(getClass().getResourceAsStream(imagePath));
        customerImageView.setImage(image);
    } catch (Exception e) {
        // If image fails to load, just skip it
        System.out.println("Could not load customer image, using default");
        // Game continues without image
    }
}
```

### 8.8 Future Enhancement Ideas

These features are NOT required for the prototype but could be added later:

1. **Multiple Customers Queue**: Show multiple customers waiting in line
2. **Difficulty Levels**: Easy, Medium, Hard with different patience rates
3. **Achievement System**: Unlock achievements for milestones
4. **Sound Effects**: Add audio feedback for actions
5. **Save/Load Game**: Persist game state between sessions
6. **High Score Board**: Track best performances
7. **Customer Types**: Different customer personalities affecting patience
8. **Special Orders**: Bonus orders with higher rewards
9. **Upgrades**: Buy equipment to improve efficiency
10. **Daily Challenges**: Special objectives for bonus rewards

---

## Appendix A: Complete FXML Templates

### A.1 ordering_screen.fxml

```xml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>
<?import javafx.scene.image.*?>
<?import javafx.geometry.Insets?>

<BorderPane fx:id="rootPane" 
            xmlns:fx="http://javafx.com/fxml"
            fx:controller="com.sushiBar.controller.OrderingScreenController"
            prefWidth="800" prefHeight="600"
            styleClass="root">
    
    <padding>
        <Insets top="20" right="20" bottom="20" left="20"/>
    </padding>
    
    <top>
        <HBox alignment="CENTER_RIGHT" spacing="20">
            <Label fx:id="currencyLabel" text="$50" styleClass="currency-label"/>
        </HBox>
    </top>
    
    <center>
        <BorderPane fx:id="cashierScreenPane">
            <top>
                <FlowPane fx:id="orderBoxPanel" alignment="CENTER">
                    <padding>
                        <Insets top="20" bottom="20"/>
                    </padding>
                    <VBox alignment="CENTER" spacing="10" styleClass="panel">
                        <Label text="Customer Order:" style="-fx-font-weight: bold;"/>
                        <Label fx:id="orderLabel" text="Waiting for customer..."/>
                    </VBox>
                </FlowPane>
            </top>
            
            <center>
                <FlowPane fx:id="customerPanel" alignment="CENTER">
                    <VBox alignment="CENTER" spacing="15">
                        <ImageView fx:id="customerImageView" fitWidth="150" fitHeight="150"/>
                        <Label fx:id="customerNameLabel" text="Customer"/>
                        <Label fx:id="patienceLabel" text="Patience: 100%" styleClass="patience-label"/>
                    </VBox>
                </FlowPane>
            </center>
            
            <bottom>
                <BorderPane fx:id="cashierTablePanel">
                    <center>
                        <FlowPane fx:id="acceptPanel" alignment="CENTER">
                            <padding>
                                <Insets top="20"/>
                            </padding>
                            <HBox spacing="20">
                                <Button fx:id="acceptOrderButton" 
                                        text="Accept Order" 
                                        onAction="#handleAcceptOrder"/>
                                <Button fx:id="restockButton" 
                                        text="Restock Ingredients" 
                                        onAction="#handleGoToRestock"/>
                            </HBox>
                        </FlowPane>
                    </center>
                </BorderPane>
            </bottom>
        </BorderPane>
    </center>
</BorderPane>
```

### A.2 preparation_screen.fxml

```xml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>
<?import javafx.geometry.Insets?>

<BorderPane fx:id="gameScreen" 
            xmlns:fx="http://javafx.com/fxml"
            fx:controller="com.sushiBar.controller.PreparationScreenController"
            prefWidth="800" prefHeight="600"
            styleClass="root">
    
    <padding>
        <Insets top="10" right="10" bottom="10" left="10"/>
    </padding>
    
    <top>
        <BorderPane fx:id="orderDetailsPanel" styleClass="panel">
            <padding>
                <Insets top="10" right="10" bottom="10" left="10"/>
            </padding>
            
            <left>
                <FlowPane fx:id="patiencePanel" alignment="CENTER_LEFT">
                    <Label fx:id="patienceLabel" text="Patience: 100%" styleClass="patience-label"/>
                </FlowPane>
            </left>
            
            <center>
                <FlowPane fx:id="orderPanel" alignment="CENTER">
                    <Button fx:id="receiptButton" text="View Order" onAction="#handleViewReceipt"/>
                </FlowPane>
            </center>
            
            <right>
                <HBox spacing="20" alignment="CENTER_RIGHT">
                    <FlowPane fx:id="currencyPanel">
                        <Label fx:id="currencyLabel" text="$50" styleClass="currency-label"/>
                    </FlowPane>
                    <FlowPane fx:id="servePanel">
                        <Button fx:id="serveButton" text="Serve" disable="true" onAction="#handleServe"/>
                    </FlowPane>
                </HBox>
            </right>
        </BorderPane>
    </top>
    
    <center>
        <BorderPane fx:id="preparationPanel">
            <padding>
                <Insets top="20"/>
            </padding>
            
            <center>
                <GridPane fx:id="ingredientPanel" hgap="15" vgap="15" alignment="CENTER">
                    <!-- Row 1 -->
                    <VBox GridPane.columnIndex="0" GridPane.rowIndex="0" alignment="CENTER" spacing="5">
                        <Button fx:id="riceButton" text="Rice" styleClass="ingredient-button" onAction="#handleIngredientClick"/>
                        <Label fx:id="riceStock" text="20"/>
                    </VBox>
                    <VBox GridPane.columnIndex="1" GridPane.rowIndex="0" alignment="CENTER" spacing="5">
                        <Button fx:id="salmonButton" text="Salmon" styleClass="ingredient-button" onAction="#handleIngredientClick"/>
                        <Label fx:id="salmonStock" text="15"/>
                    </VBox>
                    <VBox GridPane.columnIndex="2" GridPane.rowIndex="0" alignment="CENTER" spacing="5">
                        <Button fx:id="tunaButton" text="Tuna" styleClass="ingredient-button" onAction="#handleIngredientClick"/>
                        <Label fx:id="tunaStock" text="15"/>
                    </VBox>
                    <VBox GridPane.columnIndex="3" GridPane.rowIndex="0" alignment="CENTER" spacing="5">
                        <Button fx:id="shrimpButton" text="Shrimp" styleClass="ingredient-button" onAction="#handleIngredientClick"/>
                        <Label fx:id="shrimpStock" text="15"/>
                    </VBox>
                    <VBox GridPane.columnIndex="4" GridPane.rowIndex="0" alignment="CENTER" spacing="5">
                        <Button fx:id="crabButton" text="Crab" styleClass="ingredient-button" onAction="#handleIngredientClick"/>
                        <Label fx:id="crabStock" text="10"/>
                    </VBox>
                    
                    <!-- Row 2 -->
                    <VBox GridPane.columnIndex="0" GridPane.rowIndex="1" alignment="CENTER" spacing="5">
                        <Button fx:id="eelButton" text="Eel" styleClass="ingredient-button" onAction="#handleIngredientClick"/>
                        <Label fx:id="eelStock" text="10"/>
                    </VBox>
                    <VBox GridPane.columnIndex="1" GridPane.rowIndex="1" alignment="CENTER" spacing="5">
                        <Button fx:id="avocadoButton" text="Avocado" styleClass="ingredient-button" onAction="#handleIngredientClick"/>
                        <Label fx:id="avocadoStock" text="15"/>
                    </VBox>
                    <VBox GridPane.columnIndex="2" GridPane.rowIndex="1" alignment="CENTER" spacing="5">
                        <Button fx:id="cucumberButton" text="Cucumber" styleClass="ingredient-button" onAction="#handleIngredientClick"/>
                        <Label fx:id="cucumberStock" text="20"/>
                    </VBox>
                    <VBox GridPane.columnIndex="3" GridPane.rowIndex="1" alignment="CENTER" spacing="5">
                        <Button fx:id="carrotButton" text="Carrot" styleClass="ingredient-button" onAction="#handleIngredientClick"/>
                        <Label fx:id="carrotStock" text="20"/>
                    </VBox>
                    <VBox GridPane.columnIndex="4" GridPane.rowIndex="1" alignment="CENTER" spacing="5">
                        <Button fx:id="noriButton" text="Nori" styleClass="ingredient-button" onAction="#handleIngredientClick"/>
                        <Label fx:id="noriStock" text="20"/>
                    </VBox>
                </GridPane>
            </center>
            
            <bottom>
                <FlowPane fx:id="preparePanel" alignment="CENTER">
                    <padding>
                        <Insets top="30"/>
                    </padding>
                    <VBox spacing="15" alignment="CENTER">
                        <HBox styleClass="preparation-mat" alignment="CENTER" minWidth="400" minHeight="60">
                            <Label fx:id="preparationMatLabel" text="Selected ingredients will appear here..." style="-fx-text-fill: white;"/>
                        </HBox>
                        <HBox spacing="15" alignment="CENTER">
                            <Button fx:id="clearButton" text="Clear" onAction="#handleClearSelection"/>
                            <Button fx:id="prepareButton" text="Prepare" onAction="#handlePrepare"/>
                            <Button fx:id="restockButton" text="Restock" onAction="#handleGoToRestock"/>
                            <Button fx:id="backButton" text="Back" onAction="#handleBack"/>
                        </HBox>
                    </VBox>
                </FlowPane>
            </bottom>
        </BorderPane>
    </center>
</BorderPane>
```

### A.3 restocking_screen.fxml

```xml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>
<?import javafx.geometry.Insets?>

<BorderPane fx:id="rootPane" 
            xmlns:fx="http://javafx.com/fxml"
            fx:controller="com.sushiBar.controller.RestockingScreenController"
            prefWidth="800" prefHeight="600"
            styleClass="root">
    
    <padding>
        <Insets top="20" right="20" bottom="20" left="20"/>
    </padding>
    
    <top>
        <HBox alignment="CENTER" spacing="20">
            <Label text="Restocking Station" style="-fx-font-size: 24px; -fx-font-weight: bold;"/>
            <Region HBox.hgrow="ALWAYS"/>
            <Label fx:id="currencyLabel" text="Currency: $50" styleClass="currency-label"/>
        </HBox>
    </top>
    
    <center>
        <GridPane fx:id="restockScreenPane" hgap="20" vgap="20" alignment="CENTER">
            <padding>
                <Insets top="30"/>
            </padding>
            
            <!-- Row 1 -->
            <VBox GridPane.columnIndex="0" GridPane.rowIndex="0" spacing="5" alignment="CENTER" styleClass="panel" minWidth="120">
                <Label fx:id="ingredientLabel1" text="Rice" style="-fx-font-weight: bold;"/>
                <Label fx:id="stockLabel1" text="Stock: 20/20"/>
                <Button fx:id="restockButton1" text="Restock $2" onAction="#handleRestock"/>
            </VBox>
            <VBox GridPane.columnIndex="1" GridPane.rowIndex="0" spacing="5" alignment="CENTER" styleClass="panel" minWidth="120">
                <Label fx:id="ingredientLabel2" text="Salmon" style="-fx-font-weight: bold;"/>
                <Label fx:id="stockLabel2" text="Stock: 15/15"/>
                <Button fx:id="restockButton2" text="Restock $5" onAction="#handleRestock"/>
            </VBox>
            <VBox GridPane.columnIndex="2" GridPane.rowIndex="0" spacing="5" alignment="CENTER" styleClass="panel" minWidth="120">
                <Label fx:id="ingredientLabel3" text="Tuna" style="-fx-font-weight: bold;"/>
                <Label fx:id="stockLabel3" text="Stock: 15/15"/>
                <Button fx:id="restockButton3" text="Restock $6" onAction="#handleRestock"/>
            </VBox>
            <VBox GridPane.columnIndex="3" GridPane.rowIndex="0" spacing="5" alignment="CENTER" styleClass="panel" minWidth="120">
                <Label fx:id="ingredientLabel4" text="Shrimp" style="-fx-font-weight: bold;"/>
                <Label fx:id="stockLabel4" text="Stock: 15/15"/>
                <Button fx:id="restockButton4" text="Restock $4" onAction="#handleRestock"/>
            </VBox>
            <VBox GridPane.columnIndex="4" GridPane.rowIndex="0" spacing="5" alignment="CENTER" styleClass="panel" minWidth="120">
                <Label fx:id="ingredientLabel5" text="Crab" style="-fx-font-weight: bold;"/>
                <Label fx:id="stockLabel5" text="Stock: 10/10"/>
                <Button fx:id="restockButton5" text="Restock $5" onAction="#handleRestock"/>
            </VBox>
            
            <!-- Row 2 -->
            <VBox GridPane.columnIndex="0" GridPane.rowIndex="1" spacing="5" alignment="CENTER" styleClass="panel" minWidth="120">
                <Label fx:id="ingredientLabel6" text="Eel" style="-fx-font-weight: bold;"/>
                <Label fx:id="stockLabel6" text="Stock: 10/10"/>
                <Button fx:id="restockButton6" text="Restock $7" onAction="#handleRestock"/>
            </VBox>
            <VBox GridPane.columnIndex="1" GridPane.rowIndex="1" spacing="5" alignment="CENTER" styleClass="panel" minWidth="120">
                <Label fx:id="ingredientLabel7" text="Avocado" style="-fx-font-weight: bold;"/>
                <Label fx:id="stockLabel7" text="Stock: 15/15"/>
                <Button fx:id="restockButton7" text="Restock $3" onAction="#handleRestock"/>
            </VBox>
            <VBox GridPane.columnIndex="2" GridPane.rowIndex="1" spacing="5" alignment="CENTER" styleClass="panel" minWidth="120">
                <Label fx:id="ingredientLabel8" text="Cucumber" style="-fx-font-weight: bold;"/>
                <Label fx:id="stockLabel8" text="Stock: 20/20"/>
                <Button fx:id="restockButton8" text="Restock $2" onAction="#handleRestock"/>
            </VBox>
            <VBox GridPane.columnIndex="3" GridPane.rowIndex="1" spacing="5" alignment="CENTER" styleClass="panel" minWidth="120">
                <Label fx:id="ingredientLabel9" text="Carrot" style="-fx-font-weight: bold;"/>
                <Label fx:id="stockLabel9" text="Stock: 20/20"/>
                <Button fx:id="restockButton9" text="Restock $2" onAction="#handleRestock"/>
            </VBox>
            <VBox GridPane.columnIndex="4" GridPane.rowIndex="1" spacing="5" alignment="CENTER" styleClass="panel" minWidth="120">
                <Label fx:id="ingredientLabel10" text="Nori" style="-fx-font-weight: bold;"/>
                <Label fx:id="stockLabel10" text="Stock: 20/20"/>
                <Button fx:id="restockButton10" text="Restock $2" onAction="#handleRestock"/>
            </VBox>
        </GridPane>
    </center>
    
    <bottom>
        <FlowPane alignment="CENTER">
            <padding>
                <Insets top="20"/>
            </padding>
            <Button fx:id="backButton" text="Back" onAction="#handleBack" prefWidth="100"/>
        </FlowPane>
    </bottom>
</BorderPane>
```

---

## Appendix B: Quick Reference Card

### B.1 Sushi Recipes Quick Reference

| Sushi | Ingredients | Price |
|-------|-------------|-------|
| Salmon Nigiri | Rice + Salmon | $5 |
| Tuna Nigiri | Rice + Tuna | $6 |
| Shrimp Nigiri | Rice + Shrimp | $5 |
| California Roll | Rice + Crab + Avocado + Cucumber + Nori | $8 |
| Salmon Roll | Rice + Salmon + Nori | $7 |
| Tuna Roll | Rice + Tuna + Nori | $7 |
| Vegetable Roll | Rice + Avocado + Cucumber + Carrot + Nori | $6 |
| Dragon Roll | Rice + Eel + Avocado + Cucumber + Nori | $10 |
| Rainbow Roll | Rice + Salmon + Tuna + Shrimp + Avocado + Nori | $12 |

### B.2 Ingredient Costs Quick Reference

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

### B.3 Game Constants

| Constant | Value |
|----------|-------|
| Starting Currency | $50 |
| Default Max Patience | 100 |
| Patience Decrease Rate | 1 per second |
| Window Width | 800px |
| Window Height | 600px |

---

## Appendix C: Glossary

| Term | Definition |
|------|------------|
| **FXML** | JavaFX Markup Language - XML-based language for defining UI layouts |
| **Controller** | Java class that handles UI events and logic for an FXML view |
| **Scene** | Container for all content in a JavaFX window |
| **Stage** | Top-level JavaFX container (the window itself) |
| **Node** | Base class for all JavaFX scene graph elements |
| **BorderPane** | Layout that arranges children in top, bottom, left, right, and center regions |
| **GridPane** | Layout that arranges children in a grid of rows and columns |
| **FlowPane** | Layout that arranges children in a flow that wraps at boundaries |
| **Timeline** | JavaFX animation class for time-based events |
| **Nigiri** | Type of sushi with rice topped with fish |
| **Maki/Roll** | Type of sushi rolled with nori (seaweed) |
| **Nori** | Dried seaweed sheets used in sushi |

---

*Document Version: 1.0*
*Last Updated: 2024*
*Target Implementation: JavaFX 17 with Maven*