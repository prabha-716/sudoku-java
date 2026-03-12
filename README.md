Sudoku Game (Java Swing)

A simple Sudoku game built using Java Swing and AWT.
The application displays a 9×9 Sudoku board with preset puzzle values and number buttons for user interaction.

This project demonstrates how to build a desktop GUI application in Java using JFrame, JPanel, JButton, and GridLayout.

Features

9×9 Sudoku grid

Preloaded puzzle

Clean GUI built with Java Swing

Interactive number buttons (1–9)

Visual separation of 3×3 Sudoku boxes

Object-oriented tile structure for board cells

Technologies Used

Java

Swing (javax.swing)

AWT (java.awt, java.awt.event)

Project Structure
Sudoku
│
├── Sudoku.java
└── README.md
Main Components

Tile Class

A custom class extending JButton used to represent each cell in the Sudoku board.

class Tile extends JButton{
    int r;
    int c;

    Tile(int r,int c){
        this.r = r;
        this.c = c;
    }
}

Each tile stores its:

row (r)

column (c)

This makes it easier to track board positions.

Sudoku Puzzle

The board is initialized using a predefined puzzle:

--74916-5
2---6-3-9
---7-1---
-586----4
--3----9-
--62--187
9-4-7--2-
67-83----
81--45---

- represents an empty cell.

The solved board is also stored for validation.

GUI Layout

The application uses BorderLayout:

---------------------------------
|           Title               |
---------------------------------
|                               |
|         Sudoku Board          |
|          (9 x 9)              |
|                               |
---------------------------------
|       Number Buttons          |
|       1 2 3 4 5 6 7 8 9       |
---------------------------------
Panels Used
Panel	Purpose
textPanel	Displays the title
boardPanel	Holds the Sudoku grid
buttonPanel	Number selection buttons
How to Run
1. Clone the Repository
git clone https://github.com/yourusername/sudoku-java.git
2. Compile
javac Sudoku.java
3. Run
java Sudoku
Screenshot

(Add a screenshot of the GUI here once you run the program)

README.md
assets/
   sudoku-ui.png

Example markdown:

![Sudoku UI](assets/sudoku-ui.png)
Future Improvements

Because Sudoku without logic is basically decorative suffering.

Possible upgrades:

Allow selecting a tile and placing numbers

Validate moves

Highlight incorrect numbers

Add a Sudoku solver

Add difficulty levels

Timer system

Restart / new puzzle button

Learning Goals

This project helps practice:

Java Swing GUI development

Event handling

Grid-based layouts

Object-oriented design

Game UI logic

Author

Prabha

Tiny bit of honest commentary: building GUIs in Java Swing in 2026 is like choosing to ride a horse to work when cars exist. But it’s still one of the best ways to understand how UI components, layouts, and events actually work under the hood. So… annoyingly good learning choice. 🧠
