# Strategy Design Pattern

## Overview

The **Strategy Design Pattern** is a **Behavioral Design Pattern** that defines a family of algorithms, encapsulates each algorithm into a separate class, and allows them to be selected at runtime.

Instead of using long `if-else` or `switch` statements, the Strategy Pattern delegates the behavior to interchangeable strategy classes.

---

# Category

**Behavioral Design Pattern**

---

# Problem

Consider an e-commerce application that supports multiple payment methods.

```text
Credit Card
UPI
Wallet
Net Banking
```

Without the Strategy Pattern, the code often looks like this:

```java
if (paymentType.equals("UPI")) {
    // UPI Logic
} else if (paymentType.equals("CARD")) {
    // Card Logic
} else if (paymentType.equals("WALLET")) {
    // Wallet Logic
}
```

As new payment methods are added, the class becomes difficult to maintain and violates the **Open/Closed Principle**.

---

# Solution

The Strategy Pattern extracts each algorithm into its own class.

The client selects the required strategy at runtime.

```text
                 PaymentStrategy
                       │
        ┌──────────────┼──────────────┐
        │              │              │
     UPI Payment   Card Payment   Wallet Payment
```

This makes the system flexible, extensible, and easier to maintain.

---

# Structure

```text
            Client
               │
               ▼
        PaymentContext
               │
               ▼
       PaymentStrategy
        ▲      ▲      ▲
        │      │      │
      UPI    Card   Wallet
```

---

# Components

### Strategy

Defines the common interface for all algorithms.

```java
public interface PaymentStrategy {
    void pay(double amount);
}
```

---

### Concrete Strategy

Implements a specific algorithm.

Examples:

* UpiPayment
* CardPayment
* WalletPayment

---

### Context

Maintains a reference to the selected strategy and delegates the work.

```java
PaymentContext context =
        new PaymentContext(new UpiPayment());

context.makePayment(5000);
```

---

# Advantages

* Eliminates long `if-else` statements.
* Follows the **Open/Closed Principle**.
* Supports runtime behavior changes.
* Promotes loose coupling.
* Improves code readability and maintainability.
* Easy to add new algorithms without modifying existing code.

---

# Disadvantages

* Increases the number of classes.
* Slightly more complex for very small applications.
* Clients must know which strategy to choose.

---

# Real-World Examples

* Payment Gateway Integration
* Notification Systems (Email, SMS, WhatsApp)
* Discount Calculation
* Shipping Cost Calculation
* Authentication (JWT, OAuth, LDAP)
* Tax Calculation

---

# Spring Boot Use Cases

The Strategy Pattern is commonly used in Spring Boot for:

* Payment Services
* Notification Services
* Authentication Providers
* File Processing
* Report Generation
* Business Rule Selection

---

# Difference Between Strategy and Factory

| Strategy Pattern                | Factory Pattern            |
| ------------------------------- | -------------------------- |
| Selects an algorithm at runtime | Creates objects            |
| Focuses on behavior             | Focuses on object creation |
| Behavioral Pattern              | Creational Pattern         |
| Algorithms are interchangeable  | Objects are instantiated   |

---

# Benefits

* Runtime flexibility
* Better scalability
* Easy extension
* Reusable algorithms
* Cleaner and more maintainable code

---

# Interview Questions

1. What is the Strategy Design Pattern?
2. Why do we use the Strategy Pattern?
3. How does the Strategy Pattern eliminate long `if-else` statements?
4. How does it follow the Open/Closed Principle?
5. What is the role of the Context class?
6. What is the difference between Strategy and Factory Pattern?
7. Where is the Strategy Pattern used in Spring Boot?

---

# Key Takeaway

> **Strategy Pattern allows you to encapsulate different algorithms into separate classes and switch between them at runtime without modifying the client code.**

**One-Line Summary:**

**"Encapsulate algorithms, make them interchangeable, and choose the required behavior at runtime."**
