
# 🧪 Smart University Lab Resource Management System

A Java-based system that simulates how university lab sessions are created, how students request resources, and how system-wide rules are enforced — built using three core **Design Patterns**.

---

## 📐 Design Patterns Used

| Pattern | Class | Purpose |
|---|---|---|
| **Singleton** | `SystemConfiguration` | One shared config for the entire system |
| **Factory Method** | `LabFactory` + subclasses | Create lab sessions without modifying existing code |
| **Builder** | `ResourceRequest.Builder` | Build student requests step by step |

---

## 🗂️ Project Structure

```
labresourcemanagement/
│
├── SystemConfiguration.java      # Singleton — shared config
├── LabSessions.java               # Abstract base for all lab types
├── AiLab.java                     # Concrete lab session
├── RoboticsLab.java               # Concrete lab session
├── CybersecurityLab.java          # Concrete lab session
├── ResourceRequest.java           # Product + Builder inner class
├── NewMain.java                   # Entry point
│
└── Factory/
    ├── LabFactory.java            # Abstract factory
    ├── AiFactory.java             # Creates AiLab
    ├── RoboticsFactory.java       # Creates RoboticsLab
    └── CybersecurityFactory.java  # Creates CybersecurityLab
```

---

## ⚙️ How It Works

### 1. Singleton — `SystemConfiguration`
One global config object shared across the entire system.
Any component can read or update the lab capacity:

```java
SystemConfiguration config = SystemConfiguration.getInstance();
config.setLabCapacity(15);
```

### 2. Factory Method — `LabFactory`
Each lab type has its own factory. No `if/switch` needed — just pick the right factory:

```java
LabFactory factory = new AiFactory();
LabSessions lab = factory.CreateSession("AI-200");
lab.SessionCreate();
// Output: Ai Lab Session AI-200 max capacity= 15
```

> Adding a new lab type? Just create a new class — no existing code is modified. ✅

### 3. Builder — `ResourceRequest`
Students submit resource requests step by step. Required fields are enforced in the constructor:

```java
ResourceRequest request = new ResourceRequest.Builder("123", "Book")
    .setStdName("Raghad")
    .setPeriod(12)
    .setMessage("for Raghad")
    .BuilderResourceRequest();
// Output: Student Id: 123 Name: Raghad Just request a Book for 12 H Message: for Raghad .
```

---

## 🖥️ Sample Output

```
Ai Lab Session AI-200 max capacity= 15
Student Id: 123 Name: Raghad Just request a Book for 12 H Message: for Raghad .
```

---

## 🔧 How to Run

1. Open the project in **NetBeans** (or any Java IDE)
2. Make sure the package is `labresourcemanagement`
3. Run `NewMain.java`

---


## 🛠️ Tech Stack

- **Language**: Java
- **IDE**: NetBeans
- **Patterns**: Singleton, Factory Method, Builder

---

## 📚 Course

**Design Patterns Lab — Assignment Project 1**  
Smart University Lab Resource Management System
