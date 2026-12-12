# 🎮 FourDotsAI — Intelligent Connect Four Game

An interactive Connect Four game built using **Java 21, JavaFX, Object-Oriented Programming, and Artificial Intelligence**.

FourDotsAI brings the classic Connect Four experience to life with an intelligent AI opponent powered by the **Minimax algorithm**, multiple difficulty levels, and a modern graphical interface.

Challenge yourself against AI or play with a friend!

---

## ✨ Features

- 🎮 **Interactive Gameplay:** Classic Connect Four with a 6 × 7 game board.
- 🤖 **AI-Powered Opponent:** Intelligent decision-making using the Minimax algorithm.
- 🎯 **Multiple Difficulty Levels:** Beginner, Intermediate, Advanced, and Expert.
- 👥 **Two Game Modes:**
  - Human vs AI
  - Two Players
- 🧠 **Board Evaluation:** Evaluates possible game states to help AI select strategic moves.
- 🏆 **Win Detection:** Detects horizontal, vertical, and diagonal winning combinations.
- 🔄 **New Game:** Restart gameplay whenever you want.
- 🎨 **Modern JavaFX Interface:** Dark-themed UI with interactive game elements.
- 🧪 **Unit Testing:** JUnit 5 tests for game board functionality.

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Core programming language |
| JavaFX | Graphical User Interface |
| Maven | Dependency and build management |
| JUnit 5 | Unit testing |
| Minimax Algorithm | AI decision-making |
| OOP | Modular and maintainable architecture |
| Git & GitHub | Version control |

---

## 🧠 AI Algorithm

FourDotsAI uses the **Minimax algorithm** to make intelligent decisions.

The algorithm explores possible future game states and evaluates moves to select strategically strong actions.

### How it works

1. Generates possible moves on the game board.
2. Simulates potential future game states.
3. Evaluates board positions using a heuristic evaluation function.
4. Selects a move based on the best evaluated outcome.
5. Repeats the process during gameplay.

### Difficulty Levels

| Level | Description |
|---|---|
| Beginner | Entry-level AI opponent |
| Intermediate | More strategic move selection |
| Advanced | Deeper game-state evaluation |
| Expert | Highest available AI difficulty |

---

## 🏗️ Project Architecture

The project follows a modular package structure.

```text
FourDotsAI/
│
├── pom.xml
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── fourdots/
│   │               │
│   │               ├── ai/
│   │               │   ├── AIPlayer.java
│   │               │   ├── AIPlayerDemo.java
│   │               │   ├── BoardEvaluator.java
│   │               │   ├── BoardEvaluatorDemo.java
│   │               │   ├── Difficulty.java
│   │               │   ├── Minimax.java
│   │               │   └── MinimaxDemo.java
│   │               │
│   │               ├── model/
│   │               │   ├── GameBoard.java
│   │               │   └── GameBoardDemo.java
│   │               │
│   │               └── ui/
│   │                   ├── GameView.java
│   │                   └── Main.java
│   │
│   └── test/
│       └── java/
│           └── com/
│               └── fourdots/
│                   └── model/
│                       └── GameBoardTest.java
│
└── README.md
```

### Package Responsibilities

**1. AI Package (`com.fourdots.ai`)**
- `AIPlayer.java` – Controls AI move selection.
- `Minimax.java` – Implements the Minimax search algorithm.
- `BoardEvaluator.java` – Evaluates game board positions.
- `Difficulty.java` – Defines AI difficulty levels.

**2. Model Package (`com.fourdots.model`)**
- `GameBoard.java` – Manages the game board, player moves, and winning conditions.

**3. UI Package (`com.fourdots.ui`)**
- `GameView.java` – Handles the JavaFX graphical interface.
- `Main.java` – Application entry point.

---

## ⚙️ Installation & Setup

### Prerequisites

Make sure you have installed:

- Java Development Kit (JDK) 21
- Apache Maven 3.9+
- IntelliJ IDEA or another Java IDE

### 1. Clone the Repository

```bash
git clone https://github.com/Nairayadav/FourDotsAI.git
```

### 2. Navigate to the Project

```bash
cd FourDotsAI
```

### 3. Build the Project

```bash
mvn clean install
```

### 4. Run Tests

```bash
mvn clean test
```

### 5. Run the Application

Open the project in IntelliJ IDEA.

Navigate to:

```text
src/main/java/com/fourdots/ui/Main.java
```

Run the `Main` class to launch FourDotsAI.

---

## 🧪 Testing

JUnit 5 is used to test the core game board functionality.

Current test coverage includes:

- Board initialization.
- Valid move handling.
- Invalid move handling.
- Game board state management.
- Winning condition detection.
- Board reset functionality.

### Test Results

Latest successful Maven test execution:

| Metric | Result |
|---|---:|
| Tests executed | 6 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Build Status | ✅ SUCCESS |

Run tests anytime using:

```bash
mvn clean test
```

---

## 🎯 Learning Outcomes

This project demonstrates practical implementation of:

- Object-Oriented Programming in Java.
- AI and adversarial search algorithms.
- Game development fundamentals.
- Heuristic-based board evaluation.
- JavaFX GUI development.
- Maven project management.
- Unit testing with JUnit 5.
- Modular software architecture.

---

## 🚀 Future Enhancements

- Alpha-Beta Pruning for optimized AI search.
- AI performance analytics.
- Game history and score tracking.
- Sound effects and animations.
- Advanced AI strategies.
- Online multiplayer support.

---

## 👩‍💻 Developer

**Naira Yadav**

B.Tech Computer Science & Engineering | Cyber Security

- GitHub: [@Nairayadav](https://github.com/Nairayadav)
- LinkedIn: [Naira Yadav](https://linkedin.com/in/naira-yadav-0141802a8)

---

## ⭐ Support

If you find this project interesting, consider giving it a ⭐ on GitHub!

**Built with Java, AI, and a love for problem-solving.**
