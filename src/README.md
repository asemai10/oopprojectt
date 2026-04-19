# 📚 Quiz Master Question Bank

**Student Name:** Akbaralieva Asemai - comfci25

**GitHub Repository:** https://github.com/asemai10

**Presentation Link:** https://drive.google.com/file/d/1Jz0jOP3qlRaJav1_ptYhUIHyiF1Qfqua/view?usp=sharing

---

## 📖 Project Description

**Quiz Master Question Bank** is a console-based Java application designed for educators, teachers, and exam creators to efficiently manage a collection of quiz questions. The application allows users to perform full CRUD (Create, Read, Update, Delete) operations on three different types of questions:

- **Multiple Choice** – Questions with multiple answer options
- **True/False** – Binary choice questions
- **Short Answer** – Text-based answer questions

All data is automatically saved to a file, ensuring persistence between different application sessions. The application features input validation, error handling, and data export capabilities.

---

## 🎯 Project Objectives

1. Demonstrate mastery of **Object-Oriented Programming (OOP)** principles:
    - Encapsulation (private fields + getters/setters)
    - Inheritance (parent class `Question` with child classes)
    - Polymorphism (method overriding: `display()`, `checkAnswer()`, `toFileString()`)

2. Implement a fully functional **CRUD application** with file-based storage

3. Create a **user-friendly command-line interface** with clear menus and validation

4. Provide **data persistence** between sessions using text files

5. Implement **input validation** to prevent incorrect data entry

6. Support **data export** to CSV format for external use

7. Demonstrate **clean code practices** and modular design

---

## 📋 Project Requirements (10 Key Requirements)

| # | Requirement | Status | Location in Code |
|---|-------------|--------|-------------------|
| 1 | **CRUD Operations** – Create, Read, Update, Delete questions | ✅ | `QuestionBank.java` (addQuestion, displayAllQuestions, updateQuestion, deleteQuestion) |
| 2 | **Command Line Interface** – User-friendly menus and prompts | ✅ | `ConsoleUI.java` (displayMenu, start methods) |
| 3 | **Input Validation** – Prevent invalid data entry (empty fields, wrong formats) | ✅ | `getNonEmptyInput()`, `getIntInput()`, setters with validation |
| 4 | **Data Persistence** – Save/load from file between sessions | ✅ | `saveToFile()`, `loadFromFile()` in `QuestionBank.java` |
| 5 | **Modular Design** – Logical code separation into classes | ✅ | 7 separate files: Main, Question, MultipleChoice, TrueFalse, ShortAnswer, QuestionBank, ConsoleUI |
| 6 | **Documentation** – Clear README with explanation | ✅ | This file |
| 7 | **Error Handling** – Graceful handling of exceptions | ✅ | Try-catch blocks, IllegalArgumentException |
| 8 | **Encapsulation** – Private fields with getters/setters | ✅ | All fields in `Question.java` are private |
| 9 | **Inheritance** – Parent and child classes | ✅ | `Question` ← `MultipleChoice`, `TrueFalse`, `ShortAnswer` |
| 10 | **Polymorphism** – Methods behaving differently per class | ✅ | `display()`, `checkAnswer()`, `toFileString()` overridden |

---

## Documentation
The program uses ArrayList to store questions.
Question class represents a question object.
MultipleChoiceQuestion extends Question and demonstrates inheritance.
QuestionManager handles all CRUD operations.
File handling is implemented using BufferedReader and BufferedWriter.

## Data Structures
- ArrayList is used to store questions

## Error Handling
The program uses try-catch blocks to handle invalid input and file errors.

## Test Cases

### Test 1: Add Question
Input:
1 → Add Question  
ID: 1  
Text: What is Java?

Output:
Question added successfully

### Test 2: View Questions
Output:
ID: 1 | What is Java?

### Test 3: Delete Question
Input:
4 → Delete  
ID: 1

Output:
Question deleted

## Files Used
- questions.txt (to store data)

## How to Run
1. Compile all files:
   javac *.java

2. Run the program:
   java Main



