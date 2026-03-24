# Builder Pattern

## Intent
Separate the **construction** of a complex object from its **representation**, so the same construction process can create different representations. Produces objects step-by-step using a fluent interface.

## The Problem It Solves
Some objects have many optional fields. Using a constructor becomes painful:

```java
// Telescoping constructor anti-pattern — which null means what?
new HttpRequest("GET", "https://api.example.com/users", null, null, 30, true, false);

// JavaBeans pattern — object is in inconsistent state during construction
HttpRequest req = new HttpRequest();
req.setMethod("GET");
req.setUrl("...");
// What if someone uses req before setUrl() is called?
```

With Builder:
```java
HttpRequest req = new HttpRequest.Builder("GET", "https://api.example.com/users")
    .header("Authorization", "Bearer token123")
    .header("Accept", "application/json")
    .timeout(30)
    .followRedirects(true)
    .build(); // validates and creates the immutable object
```

## UML Diagram

```
  ┌──────────────────────────────────────┐
  │            HttpRequest               │  ← Product (immutable)
  │  - method: String                    │
  │  - url: String                       │
  │  - headers: Map<String,String>       │
  │  - body: String                      │
  │  - timeoutSeconds: int               │
  │  - followRedirects: boolean          │
  │                                      │
  │  + inner class Builder               │◄─── client uses this
  │    - method: String                  │
  │    - url: String                     │
  │    + header(k,v): Builder           │
  │    + body(s): Builder               │
  │    + timeout(n): Builder            │
  │    + build(): HttpRequest           │ ← validates + constructs
  └──────────────────────────────────────┘
```

## Key Rules
1. **Product is immutable**: set once via the builder, never changed after
2. **Builder validates**: `build()` throws if required fields are missing or invalid
3. **Fluent interface**: each setter returns `this` (the Builder) for chaining
4. **Required vs optional**: required params go in Builder's constructor; optional ones are methods

## Real-World Java Examples
- `StringBuilder` — the classic Java builder
- `HttpClient.newBuilder().connectTimeout(...).build()` — Java 11+
- `Stream.Builder` — building streams
- `Locale.Builder` in Java
- Lombok's `@Builder` annotation generates all this automatically
