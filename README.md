# Retail Inventory System

This is a Java Maven project implementing a retail inventory system using Hibernate with JPA annotations for CRUD operations.

## Features

- Product entity with id, name, description, price, quantity
- CRUD operations: Create, Read, Update, Delete products
- Hibernate ID generation (AUTO strategy)
- H2 in-memory database

## Setup

1. Ensure Java 17+ and Maven are installed.
2. Clone the repository.
3. Run `mvn clean compile` to build the project.
4. Run `mvn exec:java -Dexec.mainClass="com.example.InventoryManager"` to execute the demo.

## Project Structure

- `src/main/java/com/example/Product.java` - Product entity
- `src/main/java/com/example/InventoryManager.java` - Main class with CRUD operations
- `src/main/resources/META-INF/persistence.xml` - Hibernate configuration
- `pom.xml` - Maven configuration

## CRUD Operations

The `InventoryManager` class demonstrates:
- Adding products
- Retrieving products by ID
- Updating price/quantity
- Deleting products
- Listing all products