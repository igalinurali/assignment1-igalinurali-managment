# Assignment 1: Object-Oriented Student Management System

## A. Project Overview

This project is a small console application that models students and a course using core object-oriented programming principles in Java. It consists of three classes:

- **`Student`** – stores and manages a student's data (name, ID, major, GPA, credits).
- **`Course`** – holds an array of `Student` objects and computes statistics (average GPA, student with the most credits).
- **`Main`** – the driver program that creates objects, modifies them, prints results and processes an array of students with static methods (`getTopStudent`, `countHonors`, `totalCredits`).

**Integration of learned topics:**

| Topic | Where it is used |
|---|---|
| Data types, variables | `String`, `int`, `double`, `boolean` fields and local variables |
| Conditions | validation in setters, `isHonors()`, index checks in `addStudent` |
| Loops | `for` / for-each loops in `Course` and in the static methods of `Main` |
| Arrays | `Student[]` in `Course` and in `Main` |
| Classes & objects | `Student`, `Course` instances created in `Main` |
| Encapsulation / data hiding | all fields `private`, accessed only via getters/setters |
| Composition | `Course` *has* an array of `Student` objects |
| Error handling | `IllegalArgumentException` for invalid data, boolean results and messages for bad indexes |

## B. Class Descriptions

### Student

**Private fields:** `name`, `id`, `major`, `gpa`, `credits`.

**Constructor:** `Student(String name, String id, String major)` – sets name, ID and major (validated) and initializes `gpa = 0.0`, `credits = 0`.

**Methods:**
- Getters and setters for all fields. Setters validate data (non-empty strings, GPA in range 0.0–4.0, credits ≥ 0).
- `addCredits(int c)` – increases credits by `c` (must be positive).
- `updateGPA(double newGPA)` – sets a new valid GPA.
- `isHonors()` – returns `true` if GPA ≥ 3.5.
- `toString()` – returns a readable text representation of the student.

### Course

**Private fields:** `courseName`, `instructor`, `students[]`.

**Constructor:** `Course(String courseName, String instructor, int size)` – creates a course with an empty array of the given size.

**Methods:**
- `addStudent(Student s, int index)` – inserts a student; invalid index or `null` is rejected with a message.
- `courseAverageGPA()` – average GPA of enrolled students (0.0 if empty).
- `highestCreditStudent()` – returns the student with the most credits (`null` if empty).
- `toString()` – course summary (name, instructor, enrolled count, average GPA).

**Composition:** `Course` owns a `Student[]` array. A course is built out of students, so `Course` depends on `Student`, and `Student` knows nothing about `Course`.

### Main (static methods)

- `Student getTopStudent(Student[] arr)` – student with the highest GPA.
- `int countHonors(Student[] arr)` – number of honors students.
- `int totalCredits(Student[] arr)` – sum of credits of all students.

## C. Instructions to Compile and Run

```bash
cd src
javac *.java
java Main
```

Requires JDK 8 or newer.

## D. Screenshots

Program output:

![Program output](<img width="1805" height="852" alt="Снимок экрана 2026-12-16 214459" src="https://github.com/user-attachments/assets/7e0cb701-f712-4892-a744-9689cc936ba2" />
)

### Sample output (text)

```
=== All Students ===
Student{name='Aigerim Nurlanova', id='S1001', major='Computer Science', gpa=3.85, credits=90, honors=true}
Student{name='Daniyar Sadykov', id='S1002', major='Software Engineering', gpa=3.20, credits=75, honors=false}
Student{name='Madina Omarova', id='S1003', major='Data Science', gpa=3.60, credits=110, honors=true}
Student{name='Alikhan Tulegenov', id='S1004', major='Computer Science', gpa=2.90, credits=75, honors=false}
Student{name='Sofia Ivanova', id='S1005', major='Information Systems', gpa=3.50, credits=85, honors=true}

=== Course ===
Course{name='Object-Oriented Programming', instructor='Dr. Karimov', enrolled=5/5, avgGPA=3.41}
Highest-credit student: Student{name='Madina Omarova', id='S1003', major='Data Science', gpa=3.60, credits=110, honors=true}
Course average GPA: 3.41

=== Array Processing ===
Top student (GPA): Aigerim Nurlanova
Number of honors students: 3
Total credits earned: 435

=== Error Handling Demo ===
Error: index 10 is out of range (0-4).
Error: cannot add a null student.
Caught: GPA must be between 0.0 and 4.0, got: 5.0
Caught: Credits to add must be positive, got: -5
```

## E. Reflection

In this assignment I learned how to combine the basic Java building blocks (variables, conditions, loops and arrays) with object-oriented design. Writing the `Student` and `Course` classes showed me how a program becomes easier to understand when every class has one clear responsibility, and how composition lets one class build on another by holding an array of its objects.

The main challenges were handling invalid data and edge cases: an out-of-range index, `null` elements in a partly filled array, and an empty course when computing an average or a maximum. I solved them with validation in setters and with explicit checks in the methods. Encapsulation was very helpful here: because all fields are private and changed only through validated methods, a `Student` can never end up with a GPA of 5.0 or negative credits, and changes to the internal logic do not affect the rest of the program.
