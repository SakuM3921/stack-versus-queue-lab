# Stack Versus Queue Lab

An interactive, beginner-friendly **Java Swing** desktop application that lets you visualise and experiment with two fundamental data structures:

| Structure | Behaviour | Real-world analogy |
|-----------|-----------|-------------------|
| **Stack** | Last In, First Out (LIFO) | A stack of plates |
| **Queue** | First In, First Out (FIFO) | A queue at a ticket counter |

---

## Screenshots

> Run the application to see the dark-themed, colourful interface with both panels side by side.

---

## Requirements

| Dependency | Version |
|------------|---------|
| Java (JDK) | 8 or later |

No external libraries are required — only the standard Java SE library is used.

---

## How to Compile and Run (Windows PowerShell)

### 1 — Open a PowerShell window and navigate to the project folder

```powershell
cd "C:\Users\Administrator\Stack_Versus_Queue_Lab"
```

### 2 — Compile

```powershell
javac Main.java
```

A successful compile produces no output and creates `Main.class` in the same folder.

### 3 — Run

```powershell
java Main
```

The application window opens immediately.

---

## Features

### Stack Panel (left)
| Action | Button | What happens |
|--------|--------|-------------|
| Add an item | **Push ▲** | Item is placed on top of the stack |
| Remove an item | **Pop ▼** | Top item is removed and reported in the status bar |
| Remove all items | **Clear** | The entire stack is emptied |

- The **TOP** element is highlighted in red.
- The live item count and the current top element are shown above the list.
- Attempting to Pop from an empty stack shows a safe error message.

### Queue Panel (right)
| Action | Button | What happens |
|--------|--------|-------------|
| Add an item | **Enqueue ▶** | Item is placed at the rear of the queue |
| Remove an item | **Dequeue ◀** | Front item is removed and reported in the status bar |
| Remove all items | **Clear** | The entire queue is emptied |

- The **FRONT** element is highlighted in red, the **REAR** in orange.
- The live item count, front, and rear are shown above the list.
- Attempting to Dequeue from an empty queue shows a safe error message.

### Global Controls
| Button | Effect |
|--------|--------|
| **↺ Reset All** | Clears both the stack and the queue at once |

### Status Bar
Every operation prints a human-readable message at the bottom of the window, colour-coded:
- 🟢 Green — success
- 🟡 Yellow — warning (e.g. empty input)
- 🔴 Red — error (e.g. pop/dequeue on empty)

---

## Educational Section

The bottom of the window contains a quick-reference explanation:

**Stack (LIFO)**
> Push A → Push B → Push C.  Pop gives **C**, then **B**, then **A**.

**Queue (FIFO)**
> Enqueue A → Enqueue B → Enqueue C.  Dequeue gives **A**, then **B**, then **C**.

---

## Project Files

```
Stack_Versus_Queue_Lab/
├── Main.java      ← Full application source code (single file)
└── README.md      ← This file
```

---

## Java Classes Used

| Java Class / Interface | Role in this application |
|------------------------|--------------------------|
| `java.util.ArrayDeque` | Backing store for both the Stack (`Deque`) and Queue (`Queue`) |
| `javax.swing.*`        | All GUI components |
| `java.awt.*`           | Layouts, colours, and graphics |
| `java.awt.event.*`     | Button click and focus listeners |

---

## License

This project is provided for educational purposes. Feel free to use and modify it.
