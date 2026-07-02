# 🌳 Composite Design Pattern (Java)

## Overview

The **Composite Design Pattern** is a **Structural Design Pattern** that allows you to treat **individual objects (Leaf)** and **groups of objects (Composite)** in the same way.

It is mainly used to represent **tree-like hierarchical structures**, where both single objects and collections of objects share a common interface.

---

## Problem

Consider a file system.

A folder can contain:

* Files
* Other folders

Without the Composite Pattern, the client needs separate logic for files and folders using multiple `if-else` statements or `instanceof` checks, making the code difficult to maintain.

---

## Solution

The Composite Pattern introduces a common interface called **Component**.

Both **Leaf (File)** and **Composite (Folder)** implement this interface, allowing the client to interact with them uniformly.

---

## Structure

```text
               Component
                   ▲
         --------------------
         |                  |
      File (Leaf)     Folder (Composite)
                           |
                    -----------------
                    |       |       |
                  File    File    Folder
```

---

## Components

### 1. Component

Defines the common interface for both Leaf and Composite objects.

```java
interface FileSystem {
    void showDetails();
}
```

---

### 2. Leaf

Represents an individual object that cannot contain child elements.

Example:

* File
* Employee
* Product

---

### 3. Composite

Represents a group of objects and stores child components.

Example:

* Folder
* Department
* Menu

---

## Workflow

1. Create a common interface (`FileSystem`).
2. Implement the interface in `File` (Leaf).
3. Implement the interface in `Folder` (Composite).
4. `Folder` maintains a list of `FileSystem` objects.
5. The client calls the same method (`showDetails()`) for both files and folders.

---

## Advantages

* Treats individual objects and groups uniformly.
* Simplifies client code.
* Represents tree structures naturally.
* Follows the Open/Closed Principle.
* Easy to add new component types.

---

## Disadvantages

* Can make the design more generic than required.
* Restricting child types can be difficult.
* Debugging recursive structures may be slightly harder.

---

## Real-World Examples

* File System (Folders & Files)
* Organization Hierarchy
* Menu Systems
* HTML / XML DOM Tree
* Comment Threads
* Product Categories

---

## When to Use

Use the Composite Pattern when:

* Your application has a tree or hierarchical structure.
* Clients should treat single objects and groups in the same way.
* You want to eliminate multiple `if-else` or `instanceof` checks.

---

## Composite vs Decorator

| Composite                   | Decorator                          |
| --------------------------- | ---------------------------------- |
| Represents a tree hierarchy | Adds responsibilities to an object |
| Manages groups of objects   | Wraps a single object              |
| Focuses on structure        | Focuses on behavior                |
| Parent-child relationship   | Wrapper relationship               |

---

## Example Output

```text
Folder : Root

Folder : Documents
File : Resume.pdf
File : Photo.jpg

Folder : Office
File : Code.java
```

---

## Key Takeaways

* Structural Design Pattern
* Represents Tree Structures
* Uses a Common Interface
* Treats Leaf and Composite Objects Uniformly
* Simplifies Recursive Processing
* Reduces Conditional Logic (`if-else` / `instanceof`)

---

## Project Structure

```text
src/
├── FileSystem.java
├── File.java
├── Folder.java
└── Main.java
```

---

## Interview Points

* Composite is a **Structural Design Pattern**.
* Uses **recursion** to process hierarchical data.
* Treats **Leaf** and **Composite** objects uniformly.
* Commonly used in **File Systems**, **GUI Components**, and **Organization Charts**.
* Promotes **Composition** and follows the **Open/Closed Principle**.

---

## Author

**Abhimanyu Yadav**

If you found this project helpful, don't forget to ⭐ the repository.
