# Restaurant Menu Builder

## What is this?

This project shows how to use the **Builder** design pattern to create restaurant menus step by step. It uses the **Fluent Builder** style and **progressive interfaces**, so the order of the steps is controlled by the compiler.

## Why Builder?

A menu has many parts (starter, main course, dessert, drink) and many options (vegan, gluten free, supplement). The Builder pattern helps us build objects step by step, avoid long constructors with many parameters, keep the code clean and easy to read, and make invalid states impossible to create.

## Progressive interfaces

Each step of the builder returns a different interface. This interface only shows the methods that are valid at that moment. For example, after adding the starter you cannot add the dessert yet, because the `StarterStep` interface does not have a `withDessert` method. This means the compiler stops you from doing things in the wrong order. You do not need runtime checks for that.

## Project structure

src/main/java/patronBuilder/Dish.java (a dish with its properties), src/main/java/patronBuilder/Menu.java (the final menu), src/main/java/patronBuilder/MenuBuilder.java (the Builder with progressive interfaces), src/main/java/patronBuilder/Main.java (demo with example menus).

## How to use

Menu executive = MenuBuilder.builder().withStarter("Amanida Mediterrània").isVegan().isGlutenFree().withMainCourse("Filet de Vedella").withSupplement("Guarnició extra").withDessert("Mousse de xocolata").withDrink("Vi Negre").build();

## Rules

The design guarantees these rules: you cannot add a dessert before the main course, you cannot add a dessert and a coffee at the same time, you can only add one dessert or one coffee, the supplement is only available for the main course, the drink is optional, and a menu without a main course cannot be built. All these rules are enforced by the types, not by runtime checks.

## Tests

Run the tests with `mvn test`. The tests check the main menu types: executive, kids and half menu.

## Design principles

This project follows SOLID principles: Single Responsibility (each class has one job), Open/Closed (new steps can be added without changing the client), Interface Segregation (each interface is small and specific), and Dependency Inversion (the client depends on interfaces, not on the concrete `Impl` class).