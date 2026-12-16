# Object-Oriented Student Management System

## A. Project Overview
This project is a Java console application that implements a simple **Student Management System** using Object-Oriented Programming (OOP) concepts. It models students and courses, calculates average GPA and credit totals, and processes arrays of `Student` objects.

The program applies core Java fundamentals learned in class: primitive and reference data types, `if` conditions, `for` and enhanced `for` loops, one-dimensional arrays, `null` checks, constructors with `this`, `private` fields with getters/setters, `static` methods, and overridden `toString()` methods.

## B. Class Descriptions

### `Student`
- **Private Fields:** `name`, `id`, `major`, `gpa`, `credits`.
- **Constructor:** `Student(String name, String id, String major)` initializes the fields using `this` and sets `gpa = 0.0` and `credits = 0`.
- **Methods:**
  - Public getters and setters for all fields (`getName`/`setName`, `getId`/`setId`, `getMajor`/`setMajor`, `getGpa`/`setGpa`, `getCredits`/`setCredits`) with input validation.
  - `addCredits(int c)` adds non-negative credits to `credits`.
  - `updateGPA(double newGPA)` sets a valid GPA value between `0.0` and `4.0`.
  - `isHonors()` returns `true` if `gpa >= 3.5`, otherwise `false`.
  - `toString()` returns a readable string representation of a `Student` object instead of the default reference hash.

### `Course`
- **Private Fields & Composition:** `courseName`, `instructor`, and `Student[] students`. `Course` contains an array of `Student` objects, showing composition/aggregation where a course manages a group of student references.
- **Constructor:** `Course(String courseName, String instructor, int size)` sets the course name and instructor and creates a `Student` array of the given `size`.
- **Methods:**
  - `addStudent(Student s, int index)` checks array index bounds and stores a `Student` reference at the given position.
  - `courseAverageGPA()` loops through `students`, skips `null` elements, and calculates the average GPA of enrolled students.
  - `highestCreditStudent()` checks non-null students in the array and returns the one with the largest number of `credits`.
  - `toString()` prints a summary of the course, number of enrolled students, and average GPA.

### `Main`
The driver class containing `main` and three `static` array-processing methods (`getTopStudent`, `countHonors`, `totalCredits`) that operate on an array of `Student` objects, create objects with `new`, update GPA and credits, and test `Course` methods.

## C. Instructions to Compile and Run

Open a terminal in the `src` directory and run:

```bash
javac *.java
java Main
```

## D. Screenshots

![Program Output](output.png)

## E. Reflection
Through this assignment, I practiced turning real-world entities (`Student` and `Course`) into Java classes with fields, constructors, methods, and arrays of objects. I also learned how `this` works when parameter names match field names, why `static` methods belong to the class rather than an instance, and how to avoid `NullPointerException` by checking for `null` elements inside an array.

One of the main challenges for me was getting familiar with GitHub for the first time—organizing files and folders properly, managing commits, and running/compiling Java code accurately while learning a new language. Using `private` fields with public getters and setters helps protect object state from invalid data (such as negative credits or out-of-range GPA) and keeps validation logic inside the class. Structuring the program with separate classes and `toString()` methods makes the code easier to read, test, and maintain.
