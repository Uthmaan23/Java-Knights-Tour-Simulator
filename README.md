# Knight's Tour Simulator

An optimized, interactive Java Swing application that simulates and solves the classic **Knight's Tour** mathematical puzzle on an 8x8 chessboard. The project supports both **Open Tours** and **Closed Tours**, running the calculations on background threads to maintain a fluid, real-time UI animation.

---

## Features

* **Dual Simulation Modes:** * *Open Tour:* The knight visits all 64 squares exactly once.
    * *Closed Tour:* The knight visits all 64 squares and finishes exactly one L-jump away from the starting square, forming an infinite loop.
* **Real-Time Visualization:** Watch the knight actively navigate the board, including real-time visual tracking of algorithmic backtracking.
* **Dynamic Move Logging:** Shows the current successful path in standard chess notation (e.g., a1, b3) while dynamically wiping out dead-end paths during backtracks.
* **Interactive Control Panel:** Toggle between modes and restart the simulation instantly without needing to relaunch the application.

---

## Core Algorithms & Optimizations

Finding a Knight's Tour, especially a closed one, is an NP problem. This project implements advanced computer science paradigms to solve the puzzle in milliseconds:

1. **Depth-First Search (DFS) & Backtracking:** The program systematically explores paths recursively. If it hits a dead end, it reverses its steps, clears the board state, and attempts the next option.
2. **Warnsdorff's Heuristic:** To dramatically reduce calculation times, the valid next moves are dynamically sorted. The knight always prioritizes squares with the fewest onward options, forcing it to clear tricky corners and edges first.
3. **Algorithmic Pruning (Closed Tour Only):** A custom look-ahead function actively monitors the starting square. If all 8 squares surrounding Move 1 are visited before Move 64, the program recognizes that the tour can never be closed and triggers an immediate backtrack, saving millions of wasted computational cycles.

---

## Project Structure

The project is strictly modular, adhering to clean Object-Oriented Programming (OOP) designs:

* `main/Main.java` - The application entry point, handles GUI initialization and thread management.
* `ui/KnightsTourDisplay.java` - The Java Swing frontend, manages rendering, animations, and the dynamic move log.
* `logic/OpenTour.java` - Backend logic for open tours.
* `logic/ClosedTour.java` - Backend logic for closed tours.
* `DataStructures/Position.java` - Position data structure used for tracking chess coordinates.

---

## How to Run Locally

### Prerequisites
* **Java Development Kit (JDK) 8 or higher** installed on your system.
* An IDE (like IntelliJ IDEA, Eclipse) or a command-line terminal.

### Steps
1. Clone this repository:
   ```bash
   git clone [https://github.com/YOUR-USERNAME/YOUR-REPO-NAME.git](https://github.com/YOUR-USERNAME/YOUR-REPO-NAME.git)

2. Open the project folder in your IDE.
3. Navigate to

   ```bash
   src/main/Main.java.
   
4. Run the main method to launch the desktop application window