# Level 2 – Intermediate Java Applications

## 1. Overview

This folder contains three intermediate-level Java applications developed as part of my Java Development Internship at **Cognifyz Technologies**.

These projects helped me gain practical experience in file handling, password validation, string processing, graphical user interface development, event handling, and Java Swing.

## 2. Technologies Used

- **Java:** Core programming language used to develop all three applications.
- **Java I/O:** Reading from and writing to files.
- **Java Scanner:** Accepting input from users.
- **Java Swing:** Developing graphical user interfaces.
- **AWT:** Managing layouts, fonts, and graphical components.
- **Event Handling:** Handling user interactions with GUI components.

## 3. Tasks Completed

### Task 1: File Encryption and Decryption

**Description:**

Developed a Java application that performs basic file encryption and decryption using a character-shifting technique. The application reads content from an input file, applies a shift key to each character, and writes the processed content into an output file.

**Features:**
- Provides options to encrypt or decrypt a file.
- Accepts the input file path from the user.
- Accepts the output file path from the user.
- Takes a shift key as input.
- Encrypts file content by shifting character values.
- Decrypts file content by reversing the shift.
- Uses file reading and writing operations.
- Handles file-related input/output exceptions.

**Implementation Details:**

The application uses:
- `BufferedReader` to read input file content.
- `BufferedWriter` to write processed content.
- `FileReader` and `FileWriter` for file operations.
- A custom `processFile()` method to perform encryption and decryption.

**Encryption Logic:**

Each character's value is shifted by the specified key.

- Encryption: Character value + Shift key
- Decryption: Character value - Shift key

**Concepts Used:**
- File handling.
- BufferedReader and BufferedWriter.
- Exception handling.
- Methods.
- Character processing.
- User input handling.

**Source File:** `FileEncryptDecrypt.java`

**Output Screenshots:**

#### Encryption Output
<img width="975" height="256" alt="image" src="https://github.com/user-attachments/assets/92cd6781-4ba9-478f-9f2a-3382f634c6a5" />
<img width="975" height="353" alt="image" src="https://github.com/user-attachments/assets/8bdfb56f-982a-42a3-9aa4-628774e72ed0" />

#### Decryption Output
<img width="975" height="251" alt="image" src="https://github.com/user-attachments/assets/bd9413b1-c5f5-4e1a-8fb9-94305faf62be" />
<img width="975" height="332" alt="image" src="https://github.com/user-attachments/assets/319ab3de-162e-41f3-b3a0-54c215ed6298" />

**Note:** This is a basic educational character-shifting technique, not secure modern encryption.

---

### Task 2: Password Strength Checker

**Description:**

Developed a Java application that analyzes a user-provided password based on different criteria and classifies its strength as Strong, Medium, or Weak.

**Features:**
- Accepts a password from the user.
- Checks whether the password contains at least 8 characters.
- Checks for uppercase letters.
- Checks for lowercase letters.
- Checks for numeric digits.
- Checks for special characters.
- Calculates a password strength score.
- Displays individual validation results.
- Classifies the password as Strong, Medium, or Weak.

**Implementation Details:**

The application uses:
- `Scanner` to accept password input.
- `toCharArray()` to examine individual characters.
- `Character.isUpperCase()` to identify uppercase letters.
- `Character.isLowerCase()` to identify lowercase letters.
- `Character.isDigit()` to identify numbers.
- Boolean variables to track password requirements.

**Password Strength Evaluation:**

| Criteria | Score |
|---|---:|
| Minimum length of 8 characters | 1 |
| Contains uppercase letter | 1 |
| Contains lowercase letter | 1 |
| Contains a number | 1 |
| Contains a special character | 1 |

**Strength Classification:**
- **Strong:** All 5 criteria are satisfied.
- **Medium:** 3 or 4 criteria are satisfied.
- **Weak:** Fewer than 3 criteria are satisfied.

**Concepts Used:**
- String manipulation.
- Character class methods.
- Boolean variables.
- Loops.
- Conditional statements.
- User input handling.

**Source File:** `PasswordStrengthChecker.java`

**Output Screenshots:**

#### Strong Password
<img width="370" height="133" alt="image" src="https://github.com/user-attachments/assets/7c7fe1d2-ed75-43a2-bb0f-f6afaa328cca" />

#### Medium Password
<img width="371" height="125" alt="image" src="https://github.com/user-attachments/assets/56e1edc5-5f6e-4af6-aeb1-9af7f09308fd" />

#### Weak Password
<img width="975" height="333" alt="image" src="https://github.com/user-attachments/assets/ae127979-12d5-4ed3-a9d1-c0c7ac57561e" />

---

### Task 3: Tic Tac Toe Game Using Java Swing

**Description:**

Developed a graphical two-player Tic Tac Toe game using Java Swing. The application provides a 3 × 3 game board where two players take turns placing X and O symbols to achieve a winning combination.

**Features:**
- Graphical user interface using Java Swing.
- 3 × 3 interactive game board.
- Two-player gameplay.
- Alternating turns between Player X and Player O.
- Automatic winner detection.
- Checks horizontal, vertical, and diagonal winning combinations.
- Detects draw conditions.
- Displays the current player's turn.
- Displays a message when a player wins or the game ends in a draw.
- Restart Game button to start a new game.

**Implementation Details:**

The application uses:
- `JFrame` to create the main game window.
- `JButton` to create the nine game cells.
- `JLabel` to display the current player's turn.
- `JPanel` to organize the game board.
- `GridLayout` to arrange the buttons in a 3 × 3 grid.
- `ActionListener` to handle button clicks.
- `JOptionPane` to display winner and draw messages.

**Winning Conditions:**

A player wins by placing three matching symbols in any of the following directions:
- Horizontal rows.
- Vertical columns.
- Diagonal combinations.

**Concepts Used:**
- Java Swing.
- AWT components and layouts.
- Event handling.
- ActionListener.
- Arrays.
- Conditional statements.
- Methods.
- Object-oriented programming.

**Source File:** `TicTacToeSwing.java`

**Output Screenshots:**

#### Game Interface
<img width="400" height="460" alt="image" src="https://github.com/user-attachments/assets/55547b57-559e-4f55-b9aa-9cb557b7d3e3" />

#### Winning Result
<img width="447" height="457" alt="image" src="https://github.com/user-attachments/assets/17682838-baca-4740-8a33-994f0efa7f9a" />

---

## 4. Project Folder Structure

```text
Level-2-Intermediate/
│
├── Task-1-File-Encrypt-Decrypt/
│   ├── FileEncryptDecrypt.java
│
├── Task-2-Password-Strength-Checker/
│   ├── PasswordStrengthChecker.java
│
├── Task-3-Tic-Tac-Toe/
│   ├── TicTacToeSwing.java
│
└── README.md
```

## 5. How to Run the Programs

### Prerequisites
- Java Development Kit (JDK) installed.
- A Java-compatible IDE or terminal.

### Task 1: File Encryption and Decryption

Compile:

```bash
javac FileEncryptDecrypt.java
```

Run:

```bash
java FileEncryptDecrypt
```

Provide the input file path, output file path, operation, and shift key when prompted.

### Task 2: Password Strength Checker

Compile:

```bash
javac PasswordStrengthChecker.java
```

Run:

```bash
java PasswordStrengthChecker
```

Enter a password when prompted to view its strength analysis.

### Task 3: Tic Tac Toe Game

Compile:

```bash
javac TicTacToeSwing.java
```

Run:

```bash
java TicTacToeSwing
```

The graphical game window will open. Players can interact with the game board using the mouse.

## 6. Learning Outcomes

Through these tasks, I gained practical experience in:

- Reading and writing files in Java.
- Understanding basic character-shifting techniques.
- Handling input/output exceptions.
- Analyzing strings and individual characters.
- Implementing password validation rules.
- Developing graphical applications using Java Swing.
- Handling button-click events.
- Implementing game logic and winning conditions.
- Applying object-oriented programming concepts.

## 7. Conclusion

Completing these three intermediate-level tasks helped me improve my Java programming skills and understand how Java concepts can be applied to practical applications.

These projects provided hands-on experience in file handling, password analysis, graphical user interface development, and event-driven programming.

**Internship Organization:** Cognifyz Technologies

**Internship Domain:** Java Development
