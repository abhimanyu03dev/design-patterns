## 🏗️ What is a Structural Design Pattern?

**Structural Design Patterns** focus on how classes and objects can be composed or assembled to form larger, more flexible, and efficient structures. They ensure that if one part of a system changes, the entire structure doesn’t need to break.

* **Creational Patterns:** Focus on *how objects are created*.
* **Structural Patterns:** Focus on *how objects and classes are connected and managed together*.

---

## 🔌 What is the Adapter Design Pattern?

The **Adapter Pattern** is a structural design pattern that allows two incompatible interfaces to work together. It acts as a wrapper or a "bridge" between an existing class and a client class that expects a different interface.

### 💡 Real-World Analogy
Imagine you have a modern **Android Phone** that requires a **Type-C** charging cable, but you are at a friend's house where only an older **Micro-USB Charger** is available.
* **The Problem:** The phone cannot directly accept the Micro-USB cable.
* **The Solution:** You use a **Type-C to Micro-USB Adapter**. The phone receives power through its expected Type-C interface, while the adapter delegates the actual charging process to the Micro-USB cable underneath.

---

## 💻 Java Code Example

Here is a simple, production-grade Java implementation of the charger analogy that you can run in any standard Java IDE (IntelliJ, Eclipse, VS Code):

```java
// 1. Target Interface (What the client/phone expects)
interface TypeCInput {
    void chargeWithTypeC();
}

// 2. Adaptee (The incompatible existing service/charger)
class MicroUsbCharger {
    void chargeWithMicroUsb() {
        System.out.println("Charging successfully initiated via Micro-USB Charger!");
    }
}

// 3. The Adapter (The bridge connecting Target and Adaptee)
class ChargerAdapter implements TypeCInput {
    private MicroUsbCharger microUsbCharger;

    // The adapter accepts the incompatible object via constructor injection
    public ChargerAdapter(MicroUsbCharger charger) {
        this.microUsbCharger = charger;
    }

    @Override
    public void chargeWithTypeC() {
        System.out.println("Adapter: Converting Type-C requests into Micro-USB signals...");
        // Forwarding the request to the underlying incompatible object
        microUsbCharger.chargeWithMicroUsb();
    }
}

// 4. Client Code
public class Main {
    public static void main(String[] args) {
        // Step 1: Instantiate the legacy/existing object (Adaptee)
        MicroUsbCharger legacyCharger = new MicroUsbCharger();

        // Step 2: Wrap it inside the Adapter to match the Target interface
        TypeCInput standardAdapter = new ChargerAdapter(legacyCharger);

        // Step 3: Client seamlessly interacts with the Target interface
        System.out.println("--- Connecting Phone to the Adapter ---");
        standardAdapter.chargeWithTypeC();
    }
}