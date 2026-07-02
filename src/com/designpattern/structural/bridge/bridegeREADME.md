# 🌉 Bridge Design Pattern (Java)

## Overview

The **Bridge Design Pattern** is a **Structural Design Pattern** that separates an abstraction from its implementation so that both can evolve independently.

Instead of creating multiple subclasses for every possible combination, the Bridge pattern uses **composition** to connect the abstraction with its implementation.

---

## Problem

Suppose we have different types of **Remotes** and different **TV Brands**.

Without the Bridge Pattern:

* SonyBasicRemote
* SonyAdvancedRemote
* SamsungBasicRemote
* SamsungAdvancedRemote
* LGBasicRemote
* LGAdvancedRemote

As more remote types or TV brands are added, the number of classes grows rapidly, leading to **class explosion**.

---

## Solution

The Bridge Pattern separates the two independent hierarchies:

* **Abstraction** → Remote
* **Implementation** → Device

The Remote contains a reference to a Device instead of extending it.

This allows any remote to work with any TV brand.

---

## Structure

```
                Remote
                   │
        ┌──────────┴──────────┐
        │                     │
   BasicRemote          AdvancedRemote
                   │
                   ▼
               Device
          ┌───────────────┐
          │               │
       SonyTV        SamsungTV
```

---

## Components

### 1. Implementor

Defines the interface for implementation classes.

```java
interface Device {
    void turnOn();
    void turnOff();
}
```

---

### 2. Concrete Implementor

Provides the actual implementation.

* SonyTV
* SamsungTV

---

### 3. Abstraction

Maintains a reference to the Device.

```java
abstract class Remote {
    protected Device device;
}
```

---

### 4. Refined Abstraction

Extends the abstraction and adds specific behavior.

* BasicRemote
* AdvancedRemote

---

## Advantages

* Reduces class explosion.
* Promotes composition over inheritance.
* Follows the Open/Closed Principle.
* Abstraction and implementation can evolve independently.
* Easy to extend and maintain.

---

## Disadvantages

* Increases the number of classes.
* Slightly more complex than simple inheritance.
* May be unnecessary for small applications.

---

## Real-World Examples

* TV Remote ↔ TV Brand
* Notification ↔ Email/SMS/Push Channel
* Payment ↔ Payment Gateway
* Shape ↔ Color
* Report ↔ Export Format (PDF, Excel)

---

## When to Use

Use the Bridge Pattern when:

* Two dimensions of a system can change independently.
* You want to avoid creating many subclasses.
* You prefer composition over inheritance.
* You need better flexibility and scalability.

---

## Bridge vs Adapter

| Bridge                                    | Adapter                                     |
| ----------------------------------------- | ------------------------------------------- |
| Separates abstraction from implementation | Makes incompatible interfaces work together |
| Designed before implementation            | Applied after implementation                |
| Prevents class explosion                  | Reuses existing classes                     |
| Uses composition                          | Wraps existing objects                      |

---

## Output

```
Sony TV ON
Samsung TV OFF
```

---

## Key Takeaways

* Structural Design Pattern
* Uses Composition instead of Inheritance
* Separates Abstraction from Implementation
* Prevents Class Explosion
* Makes the system flexible and easy to extend

---

## Author

**Abhimanyu Yadav**

If you found this project helpful, don't forget to ⭐ the repository.
****