# Java Calculator (State Machine)

A Java Swing application implementing a standard calculator using the **State Design Pattern**. The logic is structured as a Finite State Machine (FSM) to strictly control the order of operations and handle inputs based on the current context.

## Technical Overview

The application is implemented in a single file (`Calculator.java`) containing the main Context class and inner classes representing specific states.

### Architecture
* **Pattern**: State Design Pattern / Finite State Machine.
* **Context**: The `Calculator` class (extends `JFrame`) holds the current value (`BigDecimal`), the selected operator, and the reference to the current `State`.
* **State Abstraction**: An abstract `State` class defines the contract for handling user events:
    * `appendDigit(int digit)`
    * `assignOperation(String op)`
    * `assignResult()`
    * `assignDot()`
    * `clear()`

### Implemented States
The logic flow is divided into the following concrete classes:
1.  **StateStart**: Initial state, waiting for the first digit.
2.  **StateFirstNumber**: Accumulates digits for the first operand.
3.  **StateOperation**: An operator has been selected; waiting for the next operand or operator change.
4.  **StateSecondNumber**: Accumulates digits for the second operand.
5.  **StateResult**: Displays the result of the calculation. Allows chaining further operations.
6.  **StateError**: Handles exceptions (e.g., Division by Zero). Locks input until `C` (Clear) is pressed.

### Technologies
* **Language**: Java
* **GUI Framework**: Swing
* **Math Logic**: `java.math.BigDecimal` for precision.

## Setup and Execution

### Requirements
* Java Development Kit (JDK) 8 or higher.

### How to Run
1.  Clone the repository.
2.  Open the project in an IDE (IntelliJ IDEA, Eclipse) or use the terminal.
3.  Ensure the `src` folder is marked as the **Sources Root** (if using an IDE).
4.  Compile and run `Calculator.java`.

**Using Terminal:**
```bash
cd src
javac Calculator.java
java Calculator
```

## Application Screenshot

![Calculator Screenshot](screenshot.png)

## Author and Context

* **Author:** Filip Żurek
* **Institution:** AGH University of Krakow
* **Faculty:** Faculty of Computer Science, Electronics and Telecommunications
* **Field of Study:** Electronics and Telecommunications
* **Course:** Introduction to Java Programming

## License

This software is distributed under the MIT License. Refer to the [LICENSE](LICENSE) file for the full text.

---
*AGH University of Krakow - Introduction to Java Programming Project 2025*