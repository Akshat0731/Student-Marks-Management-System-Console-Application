# tudent-Marks-Management-System-Console-Application
# Student Result Management System (Java)

A simple console-based Java application that accepts student details and marks for five subjects, calculates overall performance metrics, and generates a formatted report card.

## Features
- **Student Details:** Accepts student name and enrollment/roll number.
- **Marks Calculation:** Computes total marks out of 500 and overall percentage across 5 subjects.
- **Performance Analysis:** Automatically identifies the highest and lowest subject marks.
- **Grading & Status:** Assigns letter grades (`A+`, `A`, `B`, `C`, `D`, `F`) and determines `Pass`/`Fail` status based on percentage.
- **Continuous Entry:** Uses a `do-while` loop to process multiple students in a single session.

## Grading Criteria

| Percentage Range | Grade | Status |
| :--- | :--- | :--- |
| **90% and above** | A+ | Pass |
| **80% – 89.9%** | A | Pass |
| **70% – 79.9%** | B | Pass |
| **60% – 69.9%** | C | Pass |
| **30% – 59.9%** | D | Pass |
| **Below 30%** | F | Fail |

## Prerequisites
- Java Development Kit (**JDK 8** or higher) installed on your system.

## How to Run

1. **Save the file** as `App.java`.
2. **Open your terminal/command prompt** and navigate to the folder containing `App.java`.
3. **Compile the program:**
   ```bash
   javac App.java


