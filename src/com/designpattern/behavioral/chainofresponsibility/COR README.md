# ⛓️ Chain of Responsibility Design Pattern

## 📌 Design Pattern Category
**Behavioral Design Pattern**

---

## 📖 Definition

Chain of Responsibility Pattern allows a request to pass through a chain of handlers.

Each handler decides:
- Process the request
- OR pass it to the next handler in the chain

It helps to decouple the sender of a request from its receivers.

---

## 🤔 Problem

Suppose we have a Customer Support System.

Different issues should be handled by different levels:

- Normal Issue → Support Executive
- Technical Issue → Engineer
- Critical Issue → Manager

Without Chain of Responsibility:

```java
if(issue.equals("NORMAL")){
    executive.handle();
}
else if(issue.equals("TECHNICAL")){
    engineer.handle();
}
else if(issue.equals("CRITICAL")){
    manager.handle();
}
```

Problems:

❌ Too many if-else conditions  
❌ Hard to maintain  
❌ Difficult to add new handlers

---

# 💡 Solution

Create a chain of handlers.

Flow:

```
Request
   |
   v
Support Executive
   |
   v
Technical Engineer
   |
   v
Manager
```

The request moves through the chain until the correct handler processes it.

---

# 🧑‍💻 Java Implementation

## 1️⃣ Handler Interface

```java
public interface Handler {

    void setNext(Handler handler);

    void handle(String issue);
}
```

---

## 2️⃣ Abstract Handler

```java
public abstract class SupportHandler 
        implements Handler {

    protected Handler nextHandler;


    @Override
    public void setNext(
            Handler handler) {

        this.nextHandler = handler;
    }
}
```

---

## 3️⃣ Concrete Handler - Executive

```java
public class Executive 
        extends SupportHandler {


    @Override
    public void handle(String issue) {

        if(issue.equals("NORMAL")) {

            System.out.println(
              "Executive handled issue"
            );

        } else if(nextHandler != null){

            nextHandler.handle(issue);
        }
    }
}
```

---

## 4️⃣ Concrete Handler - Manager

```java
public class Manager 
        extends SupportHandler {


    @Override
    public void handle(String issue){

        if(issue.equals("CRITICAL")){

            System.out.println(
              "Manager handled issue"
            );

        } else if(nextHandler != null){

            nextHandler.handle(issue);
        }
    }
}
```

---

## 5️⃣ Client Code

```java
public class Main {

    public static void main(String[] args) {


        Handler executive =
              new Executive();

        Handler manager =
              new Manager();


        executive.setNext(manager);


        executive.handle(
             "CRITICAL"
        );
    }
}
```

---

# Output

```
Manager handled issue
```

---

# 🌍 Real World Examples

### 1. Spring Security Filter Chain

```
HTTP Request

      |
      v

Authentication Filter

      |
      v

Authorization Filter

      |
      v

Controller
```

Each filter can process the request or forward it.

---

### 2. Servlet Filters

Examples:

- Logging Filter
- Authentication Filter
- Validation Filter

---

### 3. Exception Handling

Multiple handlers decide who will process the exception.

---

# 🚀 Advantages

✅ Removes complex if-else conditions

✅ Loose coupling between sender and receiver

✅ Easy to add new handlers

✅ Follows Open/Closed Principle

✅ Improves code maintainability

---

# ⚠️ Disadvantages

❌ Request may go unhandled if chain is not configured properly

❌ Debugging flow can become difficult in large chains

---

# 🎯 When To Use?

Use Chain of Responsibility when:

✔ Multiple objects can handle a request

✔ Handler should be decided dynamically

✔ You want to avoid long conditional statements

✔ You need pipeline-based processing

---

# 🧠 Interview Answer

Chain of Responsibility Pattern allows a request to travel through a chain of handlers.

Each handler either handles the request or passes it to the next handler.

It promotes loose coupling and makes the system flexible.

---

# Common Examples

- Spring Security Filter Chain
- Middleware
- Logging Frameworks
- Approval Workflow Systems
- Customer Support Systems

---

## 🚀 Keep Learning Design Patterns