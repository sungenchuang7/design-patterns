# Factory Method Pattern

## Intent
Define an **interface for creating an object**, but let subclasses (or a factory class) decide which class to instantiate. The client code works with the interface, not the concrete class.

## The Problem It Solves
Imagine you're building a notification system. You need to send messages via Email, SMS, or Push notification. Without Factory:

```java
// Bad: client code is tightly coupled to concrete classes
if (type.equals("email")) {
    new EmailNotification().send(msg);
} else if (type.equals("sms")) {
    new SMSNotification().send(msg);
}
// Adding Slack requires changing this code everywhere it appears!
```

With Factory:
```java
// Good: client code only knows about the Notification interface
Notification n = NotificationFactory.create("email");
n.send(msg);
// Adding Slack = add one new class. Zero changes to client code.
```

## UML Diagram

```
        «interface»
        Notification
        ────────────
        + send(message: String)
        + getType(): String
             △
             │ implements
    ┌────────┼────────┐
    │        │        │
EmailNotification  SMSNotification  PushNotification
                         
                         
         NotificationFactory
         ─────────────────────
         + create(type: String): Notification   ← the "factory method"
```

## Key Principle
**Open/Closed Principle**: Your factory is open for extension (add new notification types) but closed for modification (don't change existing factory logic — just add a new class and register it).

## Variations
1. **Static factory method** (used here): a static method returns the right subtype
2. **Factory Method (GoF)**: subclasses override a `createProduct()` method
3. **Registry-based factory**: a map of type → constructor, fully extensible

## Real-World Java Examples
- `Calendar.getInstance()` — returns the right Calendar subclass for your locale
- `NumberFormat.getInstance()` — returns locale-appropriate number formatter
- `Connection` from `DriverManager.getConnection()` — returns the right DB driver
- `List.of()`, `Map.of()` — factory methods returning unmodifiable collections
