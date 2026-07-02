# ☕ Decorator Design Pattern

## Overview

The **Decorator Design Pattern** is a **Structural Design Pattern** that allows adding new responsibilities or behaviors to an object dynamically without modifying its existing code.

It follows the principle of **Composition over Inheritance**, making the system more flexible and maintainable.

---

## Problem Statement

Suppose you have a Coffee application.

Initially, you only have:

- Simple Coffee

Now customers want:

- Milk
- Sugar
- Cream

Without the Decorator Pattern, you would need to create multiple subclasses like:

```
SimpleCoffee
MilkCoffee
SugarCoffee
CreamCoffee
MilkSugarCoffee
MilkCreamCoffee
SugarCreamCoffee
MilkSugarCreamCoffee
```

As more features are added, the number of subclasses grows rapidly, leading to **Class Explosion**.

---

## Solution

Instead of creating multiple subclasses, wrap the original object with decorators.

```
SimpleCoffee
      │
      ▼
MilkDecorator
      │
      ▼
SugarDecorator
      │
      ▼
CreamDecorator
```

Each decorator adds a new feature while keeping the original object unchanged.

---

## Structure

```
                    Component
                        │
          ┌─────────────┴─────────────┐
          │                           │
ConcreteComponent               Decorator
                                      │
                      ┌───────────────┴───────────────┐
                      │                               │
              MilkDecorator                  SugarDecorator
```

---

## Components

### 1. Component

Defines the common interface.

Example:

```java
Coffee
```

---

### 2. Concrete Component

Provides the original functionality.

Example:

```java
SimpleCoffee
```

---

### 3. Decorator

Maintains a reference to a Component object.

Example:

```java
CoffeeDecorator
```

---

### 4. Concrete Decorators

Add additional responsibilities.

Examples:

- MilkDecorator
- SugarDecorator
- CreamDecorator

---

## UML Flow

```
Client

   │

   ▼

CreamDecorator

   │

SugarDecorator

   │

MilkDecorator

   │

SimpleCoffee
```

---

## Advantages

- Adds functionality dynamically.
- Does not modify existing code.
- Follows the Open/Closed Principle.
- Avoids subclass explosion.
- Flexible and reusable.
- Supports multiple feature combinations.

---

## Disadvantages

- Creates many small classes.
- Object structure becomes more complex.
- Debugging may become difficult when many decorators are chained.

---

## Real-World Examples

- Java I/O Streams
    - BufferedInputStream
    - DataInputStream
    - BufferedReader

- Java Collections
    - Collections.synchronizedList()

- Spring Framework

- Logging Frameworks

- GUI Components

---

## When to Use

Use the Decorator Pattern when:

- Functionality should be added dynamically.
- Existing code should remain unchanged.
- Multiple combinations of features are required.
- Inheritance would create too many subclasses.

---

## When Not to Use

Avoid using the Decorator Pattern when:

- Object behavior never changes.
- Only a single extension is required.
- Simplicity is preferred over flexibility.

---

## Key Points

- Structural Design Pattern
- Uses Composition over Inheritance
- Wraps existing objects
- Adds behavior dynamically
- Supports multiple decorators
- Follows Open/Closed Principle
- Highly flexible and reusable

---

## Difference Between Decorator and Facade

| Decorator | Facade |
|------------|---------|
| Adds new behavior to an object | Simplifies a complex subsystem |
| Wraps one object | Wraps multiple subsystem classes |
| Focuses on functionality | Focuses on simplification |
| Can chain multiple decorators | Usually provides one simplified interface |

---

## Interview Definition

> The Decorator Design Pattern is a Structural Design Pattern that dynamically adds new responsibilities or behaviors to an object without modifying its existing code. It uses composition to extend functionality and provides a flexible alternative to inheritance.

---

## Project Structure

```
decorator-design-pattern
│
├── Coffee.java
├── SimpleCoffee.java
├── CoffeeDecorator.java
├── MilkDecorator.java
├── SugarDecorator.java
├── CreamDecorator.java
└── Main.java
```

---

## Output

```
Description : Simple Coffee + Milk + Sugar + Cream

Price : 160.0
```

---

## Author

**Abhimanyu Yadav**

Java Backend Developer | Spring Boot | Microservices | Design Patterns