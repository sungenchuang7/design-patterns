# Singleton Pattern

## Intent
Ensure a class has **only one instance** and provide a global access point to it.

## The Problem It Solves
Some things should genuinely exist only once:
- A configuration manager (one set of settings per app)
- A logger (one log stream)
- A database connection pool (don't create multiple pools)
- A thread pool
- A cache

Without Singleton, every `new Logger()` call creates a brand-new object — your logs scatter, your config resets, your DB connections explode.

## UML Diagram

```
┌─────────────────────────────────┐
│           Singleton             │
├─────────────────────────────────┤
│ - instance: Singleton  {static} │
│ - [private fields]              │
├─────────────────────────────────┤
│ - Singleton()  ← private!       │
│ + getInstance(): Singleton      │
│                         {static}│
│ + [other methods]               │
└─────────────────────────────────┘
         ▲ clients call getInstance()
         │ never call new Singleton()
```

## Three Implementations in This Repo

| File                       | Approach                                | Thread-Safe? | Lazy? | Recommended?         |
| -------------------------- | --------------------------------------- | ------------ | ----- | -------------------- |
| `EagerSingleton.java`      | Static field initialized at class load  | ✅ Yes        | ❌ No  | OK for cheap objects |
| `ThreadSafeSingleton.java` | Double-checked locking + `volatile`     | ✅ Yes        | ✅ Yes | Yes, for most cases  |
| `EnumSingleton.java`       | Java `enum` — JVM guarantees uniqueness | ✅ Yes        | ❌ No  | **Best in Java**     |

## Key Rules
1. **Private constructor** — prevents `new Singleton()` from outside
2. **Static instance field** — holds the single instance
3. **Static factory method** (`getInstance()`) — the only way to get the instance

## Common Pitfalls
- ❌ **Not volatile in double-checked locking**: CPU instruction reordering can break it
- ❌ **Reflection attacks**: `Constructor.setAccessible(true)` can bypass private — enum prevents this
- ❌ **Serialization**: Deserializing creates a new instance — override `readResolve()` if needed
- ❌ **Overusing it**: Singleton is global state. Too many singletons = hard-to-test code

## Real-World Java Examples
- `java.lang.Runtime.getRuntime()` — the JVM runtime
- `java.awt.Desktop.getDesktop()` — OS desktop integration
- Spring's `ApplicationContext` (effectively a singleton per context)
- Connection pools (HikariCP, c3p0)
