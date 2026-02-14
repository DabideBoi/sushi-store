# 🍣 Sushi Bar Simulator

A JavaFX-based sushi restaurant simulation game where you manage a sushi bar, take customer orders, prepare sushi, and manage your ingredient inventory.

## 📖 Description

Sushi Bar Simulator is an interactive game that puts you in the role of a sushi chef running your own restaurant. Navigate through three distinct game phases:

1. **Ordering Phase** - Take orders from customers who arrive at your sushi bar
2. **Preparation Phase** - Craft sushi by selecting the correct ingredients in the right order
3. **Restocking Phase** - Manage your inventory by purchasing ingredients for the next day

Balance your budget, satisfy customers, and keep your sushi bar running for as long as possible!

## ✨ Features

- **Three Game Phases**: Seamlessly transition between ordering, preparation, and restocking
- **Multiple Sushi Types**: Prepare various sushi including Salmon Nigiri, Tuna Nigiri, Shrimp Nigiri, Tamago Nigiri, California Roll, and Tuna Roll
- **Customer Management**: Handle multiple customers with different orders and patience levels
- **Inventory System**: Track and manage 8 different ingredients (Rice, Nori, Salmon, Tuna, Shrimp, Egg, Cucumber, Avocado)
- **Budget Management**: Earn money from sales and spend wisely on restocking
- **Visual Feedback**: Real-time UI updates showing game state, customer status, and preparation progress
- **Day/Night Cycle**: Progress through days as you manage your restaurant

## 🔧 Prerequisites

- **JDK 17** or higher
- **Maven 3.6+**
- JavaFX (automatically managed by Maven)

## 🚀 How to Run

1. Clone the repository:
   ```bash
   git clone git@github.com:DabideBoi/sushi-store.git
   cd sushi-store
   ```

2. Build and run with Maven:
   ```bash
   mvn javafx:run
   ```

   Or compile first and then run:
   ```bash
   mvn clean compile
   mvn javafx:run
   ```

## 📁 Project Structure

```
sushi-store/
├── pom.xml                          # Maven configuration
├── docs/
│   ├── implementation_guide.md      # Detailed implementation documentation
│   └── technical_specification.md   # Technical specifications
├── src/main/java/
│   ├── module-info.java             # Java module descriptor
│   └── com/sushigame/
│       ├── Main.java                # Application entry point
│       ├── controller/
│       │   ├── OrderingController.java
│       │   ├── PreparationController.java
│       │   └── RestockingController.java
│       ├── model/
│       │   ├── Customer.java
│       │   ├── Game.java
│       │   ├── GameState.java
│       │   ├── Ingredient.java
│       │   └── SushiType.java
│       └── util/
│           └── GameConstants.java
└── src/main/resources/com/sushigame/
    ├── ordering.fxml                # Ordering phase UI
    ├── preparation.fxml             # Preparation phase UI
    ├── restocking.fxml              # Restocking phase UI
    ├── styles.css                   # Application styles
    └── images/                      # Game images
```

## 🎮 How to Play

### Ordering Phase
- Customers will arrive at your sushi bar
- Click on a customer to take their order
- Each customer has a patience timer - serve them before they leave!
- Click "Done Taking Orders" when ready to prepare

### Preparation Phase
- Select ingredients in the correct order to prepare each sushi
- Follow the recipe requirements for each sushi type
- Complete all orders to maximize your earnings
- Click "Done Preparing" when finished

### Restocking Phase
- Review your current inventory levels
- Purchase ingredients for the next day
- Manage your budget wisely
- Click "Open Shop" to start a new day

## 📚 Documentation

For detailed implementation information, see the [Implementation Guide](docs/implementation_guide.md).

## 🛠️ Built With

- **Java 17** - Programming language
- **JavaFX 17** - UI framework
- **Maven** - Build and dependency management
- **FXML** - UI layout definition

## 📄 License

This project is for educational purposes.

---

Made with ❤️ and 🍣
