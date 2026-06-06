# Introduction to Object-Oriented Programming (OOP)
![Types of OOPS](https://media.geeksforgeeks.org/wp-content/uploads/20250722184505270450/Types-of-OOPS-2.gif)
## What is OOP?

Object-Oriented Programming (OOP) is a programming paradigm that organizes software design around objects rather than functions and logic.

An object represents a real-world entity and contains both data and behavior.

Examples:

- Student
- Car
- Bank Account
- Employee
- Mobile Phone

OOP helps developers build software that is modular, reusable, maintainable, and scalable.

---

## Why OOP?

Procedural programming becomes difficult to manage as software grows larger.

Problems:

- Code duplication
- Difficult maintenance
- Low reusability
- Poor scalability

OOP solves these issues by organizing code into objects and classes.

Benefits:

- Reusability
- Modularity
- Maintainability
- Scalability
- Security through data hiding

---

## What is a Class?

A class is a blueprint or template used to create objects.

It defines:

- Properties (Data)
- Behaviors (Methods)

Example:

Student

Properties:
- name
- rollNumber
- age

Behaviors:
- study()
- attendClass()
- writeExam()

A class does not occupy memory until an object is created.

---

## What is an Object?

An object is an instance of a class.

Objects occupy memory and can access the properties and methods defined inside the class.

Example:

Class:
Student

Objects:
student1
student2
student3

Each object contains its own copy of data.

---

## Real-World Analogy

Class:
Car Blueprint

Objects:
BMW
Audi
Tesla

The blueprint defines the structure.

The actual cars are objects created from that blueprint.

---

## Features of OOP

### 1. Encapsulation

Wrapping data and methods together into a single unit.

Example:
Class Student contains variables and methods.

---

### 2. Inheritance

Acquiring properties and behaviors from an existing class.

Example:

Vehicle
    ↓
Car

Car inherits features from Vehicle.

---

### 3. Polymorphism

One interface, multiple forms.

Example:

Animal animal;

animal = new Dog();
animal = new Cat();

Same reference behaves differently.

---

### 4. Abstraction

Hiding implementation details and showing only essential information.

Example:

ATM Machine

User interacts with buttons and screen without knowing internal implementation.

---

## OOP vs Procedural Programming

| Procedural Programming | Object-Oriented Programming |
|------------------------|----------------------------|
| Function-based | Object-based |
| Less secure | More secure |
| Difficult to maintain | Easy to maintain |
| Less reusable | Highly reusable |
| Suitable for small applications | Suitable for large applications |

---

## Advantages of OOP

- Code Reusability
- Better Code Organization
- Easier Maintenance
- Improved Security
- Faster Development
- Scalability
- Real-World Modeling

---

## Disadvantages of OOP

- Requires more planning
- Slightly higher memory usage
- Learning curve for beginners
