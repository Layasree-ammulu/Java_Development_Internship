# Level 1 – Basic Java Applications

## 1. Overview

This folder contains four basic Java programming tasks completed as part of my **Java Development Internship at Cognifyz Technologies**.

These tasks helped me understand Java fundamentals and gain practical experience in user input handling, string manipulation, random number generation, arrays, loops, conditional statements, and mathematical operations.

## 2. Technologies Used

- **Java:** Core programming language.
- **Scanner Class:** Accepting input from users.
- **Random Class:** Generating random values.
- **String and StringBuilder:** String manipulation and processing.
- **Arrays:** Storing multiple grades.
- **Conditional Statements and Loops:** Implementing program logic.

## 3. Tasks Completed

### Task 1: Palindrome Checker

**Description:**

Developed a Java application that checks whether a given word or phrase is a palindrome. The program removes spaces and punctuation, converts the input into lowercase, reverses the cleaned string, and compares it with the original cleaned string.

**Features:**
- Accepts a word or phrase from the user.
- Removes spaces and punctuation.
- Converts the input into lowercase.
- Reverses the cleaned string.
- Compares the original and reversed strings.
- Displays whether the input is a palindrome.

**Concepts Used:**
- String manipulation.
- String methods.
- For loops.
- Conditional statements.
- Scanner class.

**Source File:** `PalindromeChecker.java`

**Output Screenshot:**

![Palindrome Checker Output](Task-1-Palindrome-Checker/screenshots/palindrome-output.png)

---

### Task 2: Random Password Generator

**Description:**

Developed a Java application that generates random passwords based on the length and character types selected by the user.

**Features:**
- Accepts the desired password length.
- Allows users to include lowercase letters.
- Allows users to include uppercase letters.
- Allows users to include numbers.
- Allows users to include special characters.
- Generates a password using the selected character types.
- Displays a message if no character type is selected.

**Concepts Used:**
- Random class.
- StringBuilder.
- Scanner class.
- Conditional statements.
- For loops.
- Character selection.

**Source File:** `RandomPasswordGenerator.java`

**Output Screenshot:**

![Random Password Generator Output](Task-2-Random-Password-Generator/screenshots/password-generator-output.png)

---

### Task 3: Student Grade Calculator

**Description:**

Developed a Java application that accepts multiple grades from the user, calculates their total, and displays the average grade.

**Features:**
- Accepts the number of grades.
- Takes individual grade inputs from the user.
- Stores grades in an array.
- Calculates the sum of all entered grades.
- Computes the average grade.
- Displays the calculated average.

**Concepts Used:**
- Arrays.
- For loops.
- Arithmetic operations.
- Scanner class.
- Variables and data types.

**Source File:** `StudentGradeCalculator.java`

**Output Screenshot:**

![Student Grade Calculator Output](Task-3-Student-Grade-Calculator/screenshots/grade-calculator-output.png)

---

### Task 4: Temperature Converter

**Description:**

Developed a Java application that converts temperatures between Celsius and Fahrenheit based on the unit selected by the user.

**Features:**
- Accepts a temperature value.
- Allows users to select Celsius or Fahrenheit.
- Converts Celsius to Fahrenheit.
- Converts Fahrenheit to Celsius.
- Displays the converted temperature.
- Displays an error message for an invalid unit.

**Conversion Formulas:**

**Celsius to Fahrenheit:**

`F = (C × 9/5) + 32`

**Fahrenheit to Celsius:**

`C = (F − 32) × 5/9`

**Concepts Used:**
- Conditional statements.
- Arithmetic operations.
- Character handling.
- Scanner class.
- User input handling.

**Source File:** `TemperatureConverter.java`

**Output Screenshot:**

![Temperature Converter Output](Task-4-Temperature-Converter/screenshots/temperature-converter-output.png)

---

## 4. Project Folder Structure

```text
Level-1-Basic/
│
├── Task-1-Palindrome-Checker/
│   ├── PalindromeChecker.java
│   └── screenshots/
│       └── palindrome-output.png
│
├── Task-2-Random-Password-Generator/
│   ├── RandomPasswordGenerator.java
│   └── screenshots/
│       └── password-generator-output.png
│
├── Task-3-Student-Grade-Calculator/
│   ├── StudentGradeCalculator.java
│   └── screenshots/
│       └── grade-calculator-output.png
│
├── Task-4-Temperature-Converter/
│   ├── TemperatureConverter.java
│   └── screenshots/
│       └── temperature-converter-output.png
│
└── README.md
```

## 5. How to Run the Programs

### Prerequisites
- Java Development Kit (JDK) installed.
- Java-compatible IDE or terminal.

### Task 1: Palindrome Checker

**Compile:**
```bash
javac PalindromeChecker.java
```

**Run:**
```bash
java PalindromeChecker
```

### Task 2: Random Password Generator

**Compile:**
```bash
javac RandomPasswordGenerator.java
```

**Run:**
```bash
java RandomPasswordGenerator
```

### Task 3: Student Grade Calculator

**Compile:**
```bash
javac StudentGradeCalculator.java
```

**Run:**
```bash
java StudentGradeCalculator
```

### Task 4: Temperature Converter

**Compile:**
```bash
javac TemperatureConverter.java
```

**Run:**
```bash
java TemperatureConverter
```

Run each command from the directory containing the respective Java source file.

## 6. Learning Outcomes

Through these tasks, I gained practical experience in:

- Understanding Java programming fundamentals.
- Working with strings and StringBuilder.
- Using arrays to store and process data.
- Implementing loops and conditional statements.
- Accepting user input using the Scanner class.
- Generating random values using the Random class.
- Performing mathematical calculations.
- Developing console-based Java applications.

## 7. Conclusion

Completing these four basic Java programming tasks helped me strengthen my understanding of core Java concepts. These exercises improved my logical thinking, problem-solving abilities, and confidence in developing Java applications.

**Internship Organization:** Cognifyz Technologies

**Internship Domain:** Java Development