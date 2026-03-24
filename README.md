# Design Patterns in Java — A Complete Learning Guide

> "Each pattern describes a problem which occurs over and over again in our environment, and then describes the core of the solution to that problem."
> — Christopher Alexander (concept later applied to software by the "Gang of Four")

---

## Your Questions, Answered First

### Are design patterns just for single-process, class-based programs?

No. The original 23 patterns from the *Gang of Four* book (1994) were described in an OOP context, but **the underlying problem-solving ideas are universal**. Think of patterns as named solutions to recurring problems — the "shape" of the solution matters, not the specific language or runtime environment.

### Can you use design patterns in multi-threaded or multi-process programs?

Absolutely — and some patterns are *specifically designed* for concurrency:

- **Singleton** requires careful locking in multi-threaded programs (we'll show double-checked locking and the enum trick)
- **Proxy** is used to implement thread-safe access to a resource
- **Command** is the backbone of work queues and thread pools (`ExecutorService` in Java uses it)
- **Observer** underpins event-driven architectures across threads and processes
- **Strategy** lets you swap algorithms (e.g., different thread-pool strategies) at runtime

Multi-process programs can also use patterns like **Facade** to hide the complexity of IPC (inter-process communication), or **Adapter** to bridge different messaging protocols.

### Are design patterns only for OOP?

Mostly born from OOP, but **many patterns have functional equivalents**:

| OOP Pattern     | Functional Equivalent                      |
| --------------- | ------------------------------------------ |
| Strategy        | Higher-order functions / passing lambdas   |
| Command         | First-class functions stored in a list     |
| Template Method | Higher-order functions with callbacks      |
| Iterator        | Lazy sequences / stream pipelines          |
| Observer        | Reactive streams (RxJava, Project Reactor) |

In Java 8+, you'll often implement Strategy with a single lambda instead of a class. The *concept* is the same — you're still doing the pattern.

### Multiple programs talking to each other — is that "system design"?

Yes — when you zoom out to **multiple services or processes**, you enter the territory of:

- **Architectural patterns**: Microservices, Event-Driven Architecture, CQRS, Event Sourcing
- **Integration patterns**: Enterprise Integration Patterns (EIP) — Message Queue, Saga, Circuit Breaker
- **System design**: Load balancing, sharding, caching strategies, CAP theorem trade-offs

These are higher-level than Gang of Four patterns, but many concepts overlap:
- **Facade** → API Gateway
- **Observer** → Pub/Sub messaging (Kafka, RabbitMQ)
- **Proxy** → Sidecar proxy (Envoy, Istio)
- **Chain of Responsibility** → Middleware pipelines

Design patterns and system design exist on a continuum. Knowing the lower level makes the higher level click faster.

### Should I learn design patterns in the age of AI?

**Yes — more than ever.** Here's why:

1. **Vocabulary**: Patterns give you a shared language. "Use a Facade here" communicates instantly to any engineer. AI can't help you communicate to humans.
2. **Evaluate AI code**: AI generates pattern-based code constantly. If you don't recognize good patterns, you can't tell when AI gives you spaghetti code instead.
3. **Architecture is yours to own**: AI writes functions; you design systems. Patterns are architectural thinking.
4. **Interviews**: System design and coding interviews heavily test pattern knowledge.
5. **Debugging**: When you can name what *should* be there, you can spot what's *wrong*.

Think of design patterns as *grammar* for software design. AI can write sentences — but you need grammar to write well-structured paragraphs.

---

## The Three Categories (Gang of Four)

```
┌──────────────────────────────────────────────────────────────────────┐
│                        DESIGN PATTERNS                               │
├──────────────────┬───────────────────────┬───────────────────────────┤
│   CREATIONAL     │     STRUCTURAL        │      BEHAVIORAL           │
│                  │                       │                           │
│  HOW objects     │  HOW objects are      │  HOW objects              │
│  are CREATED     │  COMPOSED together    │  COMMUNICATE              │
├──────────────────┼───────────────────────┼───────────────────────────┤
│ • Singleton      │ • Adapter             │ • Observer                │
│ • Factory Method │ • Facade              │ • Strategy                │
│ • Abstract       │ • Decorator           │ • Command                 │
│   Factory        │ • Proxy               │ • Template Method         │
│ • Builder        │ • Composite           │ • Chain of Responsibility │
│ • Prototype      │ • Bridge              │ • Iterator                │
│                  │ • Flyweight           │ • State                   │
│                  │                       │ • Visitor                 │
│                  │                       │ • Mediator                │
│                  │                       │ • Memento                 │
└──────────────────┴───────────────────────┴───────────────────────────┘
```

---

## Patterns Covered in This Repo (The Must-Know 15)

| #   | Pattern                                                          | Category   | Real-World Analogy                                                        |
| --- | ---------------------------------------------------------------- | ---------- | ------------------------------------------------------------------------- |
| 1   | [Singleton](src/creational/singleton/)                           | Creational | The President of a country — only one at a time                           |
| 2   | [Factory Method](src/creational/factory/)                        | Creational | A vending machine — you choose what you want, it decides how to make it   |
| 3   | [Builder](src/creational/builder/)                               | Creational | Ordering a custom sandwich — add what you want, step by step              |
| 4   | [Abstract Factory](src/creational/abstractfactory/)              | Creational | An IKEA catalog — all furniture styles are consistent within a collection |
| 5   | [Prototype](src/creational/prototype/)                           | Creational | A photocopier — copy an existing document instead of recreating it        |
| 6   | [Adapter](src/structural/adapter/)                               | Structural | A power plug adapter — your US plug works in a European outlet            |
| 7   | [Facade](src/structural/facade/)                                 | Structural | A TV remote — one button controls amplifier, display, receivers           |
| 8   | [Decorator](src/structural/decorator/)                           | Structural | A coffee shop — add milk, sugar, vanilla to your base coffee              |
| 9   | [Proxy](src/structural/proxy/)                                   | Structural | A bodyguard — controls access to the person they protect                  |
| 10  | [Composite](src/structural/composite/)                           | Structural | A file system — folders contain files and other folders                   |
| 11  | [Observer](src/behavioral/observer/)                             | Behavioral | A newsletter — subscribers get notified when a new issue comes out        |
| 12  | [Strategy](src/behavioral/strategy/)                             | Behavioral | GPS navigation — switch between fastest route, shortest route, no-highway |
| 13  | [Command](src/behavioral/command/)                               | Behavioral | A TV remote with undo — each button is a stored action you can replay     |
| 14  | [Template Method](src/behavioral/templatemethod/)                | Behavioral | A recipe — fixed steps, but specific ingredients vary                     |
| 15  | [Chain of Responsibility](src/behavioral/chainofresponsibility/) | Behavioral | A customer service escalation chain — rep → supervisor → manager          |

---

## How to Run the Examples

### Prerequisites
- Java 17+ (check with `java -version`)
- `javac` on your PATH

### Compile and Run a Specific Demo

Because every source file declares a `package` (e.g. `package structural.adapter`),
Java requires you to compile and run **from the `src/` directory**, using the
fully-qualified class name.

```bash
# From the design-patterns root directory

# Example: run the Singleton demo
cd src
javac creational/singleton/*.java
java creational.singleton.Demo

# Example: run the Adapter demo
cd src
javac structural/adapter/*.java
java structural.adapter.Demo

# Example: run the Observer demo
cd src
javac behavioral/observer/*.java
java behavioral.observer.Demo
```

The general pattern is always:
```bash
cd src
javac <category>/<pattern>/*.java
java <category>.<pattern>.Demo
```

### Compile and Run All Demos

```bash
# From the design-patterns root directory
./run_all.sh                  # all 15 patterns
./run_all.sh creational       # one category
./run_all.sh adapter          # one specific pattern
```

---

## Quick-Reference: When to Use Which Pattern

```
Creating objects:
  ├─ Need exactly ONE instance?                         → Singleton
  ├─ Want to decouple creation from usage?              → Factory Method
  ├─ Need families of related objects?                  → Abstract Factory
  ├─ Complex object with many optional parts?           → Builder
  └─ Need copies of existing objects?                   → Prototype

Composing/connecting objects:
  ├─ Incompatible interfaces need to work together?     → Adapter
  ├─ Complex subsystem needs a simple interface?        → Facade
  ├─ Add behavior without changing the class?           → Decorator
  ├─ Control access to an object?                       → Proxy
  └─ Tree structures (part-whole hierarchies)?          → Composite

Objects communicating:
  ├─ React to events / state changes?                   → Observer
  ├─ Swap algorithms at runtime?                        → Strategy
  ├─ Encapsulate a request as an object (+ undo)?       → Command
  ├─ Fixed algorithm, vary some steps?                  → Template Method
  └─ Pass a request through a chain of handlers?        → Chain of Responsibility
```

---

## Learning Path Recommendation

```
Week 1 — Creational:   Singleton → Factory → Builder
Week 2 — Structural:   Adapter → Facade → Decorator
Week 3 — Behavioral:   Observer → Strategy → Command
Week 4 — Advanced:     Abstract Factory → Prototype → Proxy → Composite → Template Method → Chain of Responsibility
```

For each pattern, try to:
1. Read the `Demo.java` first — understand the use case
2. Read the implementation files
3. Draw the UML diagram from memory
4. Modify the demo to a different domain (e.g., change the notification example to a food ordering system)

---

*Source: Based on "Design Patterns: Elements of Reusable Object-Oriented Software" by Erich Gamma, Richard Helm, Ralph Johnson, John Vlissides (The "Gang of Four"), 1994.*
