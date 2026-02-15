# Fruit Drink Vendor Application

A lightweight console application that allows a street vendor to sell blended fruit drinks and track inventory of ingredients.

## Requirements

- Java 11 or higher
- Maven 3.6 or higher (for building)

## Building the Application

### Using Maven

```bash
mvn clean compile
```

This will compile the source code and place the compiled classes in `target/classes`.

### Creating a JAR file

```bash
mvn clean package
```

This will create an executable JAR file in the `target` directory named `fruit-drink-vendor-1.0.0.jar`.

## Running the Application

**Note:** This is an interactive console application. It must be run in a terminal that supports user input.

### Option 1: Using the JAR file (Recommended)

After building the JAR:

```bash
java -jar target/fruit-drink-vendor-1.0.0.jar
```

### Option 2: Running directly from compiled classes

```bash
java -cp target/classes com.vendor.Main
```

### Option 3: Using Maven (may have issues with interactive input)

```bash
mvn exec:java -Dexec.mainClass="com.vendor.Main"
```

**Note:** The Maven exec plugin may not work well with interactive console applications. It's recommended to use the JAR file instead.

## Features

### Required Features (Implemented)

1. ✅ **Hard-coded starting inventory** - The vendor starts with a predefined inventory of ingredients
2. ✅ **List inventory** - View current inventory levels
3. ✅ **Sell drinks** - Process sales and automatically reduce inventory
4. ✅ **Inventory validation** - Deny sales when insufficient ingredients are available

### Optional Features (Implemented)

1. ✅ **Low stock warnings** - Warns when any ingredient is below the level required for 4 more drinks
2. ✅ **Mixed fruit drinks** - Support for drinks with multiple flavors (e.g., banana and strawberry)
3. ✅ **Multiple sizes** - Support for small (200ml), medium (300ml), and large (400ml) drinks
4. ✅ **Pricing and costs** - Cost calculation for ingredients and pricing for drinks to ensure profit
5. ✅ **Daily sales report** - Track sales over time and generate daily sales reports

## Application Structure

```
src/main/java/com/vendor/
├── Main.java                 # Main application entry point
├── Vendor.java              # Vendor business logic
└── model/
    ├── Flavor.java          # Enum for fruit flavors
    ├── Ingredient.java      # Represents an ingredient
    ├── Inventory.java       # Manages ingredient inventory
    ├── Recipe.java          # Recipe calculations
    ├── DrinkSize.java       # Enum for drink sizes
    ├── Drink.java           # Represents a drink order
    ├── Pricing.java         # Pricing and cost calculations
    └── Sale.java            # Represents a sale transaction
```

## Recipe Details

For every 100ml of blended fruit drink:
- 50ml of blended fruit
- 30ml of ice
- 20ml of condensed milk
- 8g of sugar

### Fruit Requirements (per 100ml of blended fruit):
- Strawberry: 100g of strawberries
- Banana: 120g of bananas
- Mango: 140g of mangoes

### Default Drink Size
- 300ml (Medium)

## Starting Inventory

- Strawberries: 5000g
- Bananas: 6000g
- Mangoes: 7000g
- Ice: 10000ml
- Condensed Milk: 5000ml
- Sugar: 2000g

## Usage

1. Run the application
2. Choose whether to enable optional features (warnings, mixed drinks, multiple sizes, pricing)
3. Use the menu to:
   - List current inventory
   - Sell single-flavor drinks
   - Sell mixed-flavor drinks (if enabled)
   - View daily sales report (if pricing enabled)
   - Exit the application

## Design Decisions

1. **Object-Oriented Design**: Clear separation of concerns with dedicated classes for each concept
2. **Enum Usage**: Used enums for flavors and sizes to ensure type safety
3. **Inventory Management**: Centralized inventory management with validation logic
4. **Optional Features**: Features can be enabled/disabled at startup for flexibility
5. **Extensibility**: Easy to add new flavors, sizes, or modify recipes
6. **Business Logic**: Pricing ensures profitability with configurable margins

## Author

Leonardo Alarcon
