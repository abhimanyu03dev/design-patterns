# Facade Design Pattern

**Pronunciation:** `fuh-SAAD` (फसाड)

---

## 📝 1. Definition
The **Facade Design Pattern** is a structural design pattern that provides a simplified, high-level interface to a larger, more complex body of code, such as a class library, a framework, or a complex subsystem.

In simple terms, it acts as a "shield" or a "front wall" that hides all the messy, complicated internal workings of a system and exposes only one clean, easy-to-use method to the client.

---

## 🚨 2. Problem Statement
Imagine you are developing an E-Commerce application. When a user clicks the **"Place Order"** button, the system needs to perform multiple complex operations:

1. **Inventory Management:** Check if the item is in stock and decrease the count.
2. **Payment Processing:** Securely connect to a bank API and deduct the money.
3. **Logistics/Shipping:** Contact a third-party courier service to book a shipment and get a tracking ID.
4. **Notification Service:** Trigger SMS and Email confirmations to the user.

### Without the Facade Pattern:
Your client-side code (like the Frontend Controller or Mobile App API) has to manually create objects for all these subsystems and call them in a specific order:

```java
// MESSY CLIENT CODE WITHOUT FACADE
InventorySystem inventory = new InventorySystem();
PaymentGateway payment = new PaymentGateway();
ShippingService shipping = new ShippingService();
NotificationService notification = new NotificationService();

if(inventory.checkStock("LAPTOP-123")) {
    if(payment.processPayment(1499.99)) {
        inventory.updateStock("LAPTOP-123");
        shipping.arrangeShipping("LAPTOP-123");
        notification.sendOrderEmail();
    }
}