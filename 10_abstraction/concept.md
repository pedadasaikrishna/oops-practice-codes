# Abstraction
![abstraction](.././assets/images/abstraction%20.png)
## What is Abstraction?

Abstraction is the process of hiding implementation details and showing only essential functionality to the user.

The user knows what an object does but does not need to know how it does it.

Abstraction focuses on:

```text
What to do
not
How to do
```

---

## Real World Examples

### ATM Machine

You can:

* Withdraw Money
* Deposit Money
* Check Balance

You do not know:

* Database Operations
* Server Communication
* Security Verification Logic

Only essential functionality is visible.

---

### Car

You can:

* Start Engine
* Apply Brakes
* Accelerate

You do not know the internal implementation of the engine.

---

## Why Do We Need Abstraction?

Without abstraction:

Users would have to understand every internal implementation detail.

Problems:

* Increased complexity
* Difficult maintenance
* Less security

Abstraction hides unnecessary details and simplifies usage.

---

## How is Abstraction Achieved in Java?

Java provides two ways:

1. Abstract Class
2. Interface

---

# Abstract Class

A class declared using the abstract keyword.

Example:

```java
abstract class Animal {

}
```

An abstract class cannot be instantiated.

Invalid:

```java
Animal a = new Animal();
```

---

## Abstract Method

A method declared without implementation.

Example:

```java
abstract class Animal {

    abstract void sound();

}
```

Abstract methods contain:

```java
Method Declaration
```

but no

```java
Method Body
```

---

## Concrete Method

A normal method containing implementation.

Example:

```java
abstract class Animal {

    void eat() {
        System.out.println("Eating");
    }

}
```

Abstract classes can contain:

* Abstract Methods
* Concrete Methods

---

## Implementing Abstract Methods

Example:

```java
abstract class Animal {

    abstract void sound();

}

class Dog extends Animal {

    void sound() {
        System.out.println("Bark");
    }

}
```

Child classes must provide implementation.

---

## Rules of Abstract Classes

### Rule 1

An abstract class can have abstract and non-abstract methods.

---

### Rule 2

An abstract class cannot be instantiated.

---

### Rule 3

If a class contains an abstract method, the class must be abstract.

Example:

```java
abstract class Animal {

    abstract void sound();

}
```

---

### Rule 4

A child class must implement all abstract methods.

Otherwise the child class must also be abstract.

---

## Abstract Class Example

```java
abstract class Shape {

    abstract void area();

}
```

Child Class:

```java
class Circle extends Shape {

    void area() {
        System.out.println("Area of Circle");
    }

}
```

---

## Abstraction Through Interface

Interfaces provide 100% abstraction conceptually.

Example:

```java
interface Vehicle {

    void start();

}
```

Implementation:

```java
class Car implements Vehicle {

    public void start() {
        System.out.println("Car Started");
    }

}
```

---

## Difference Between Abstraction and Encapsulation

| Abstraction                                    | Encapsulation                    |
| ---------------------------------------------- | -------------------------------- |
| Hides implementation details                   | Hides data                       |
| Focuses on what                                | Focuses on how data is protected |
| Achieved using Abstract Classes and Interfaces | Achieved using Access Modifiers  |

---

## Difference Between Abstract Class and Interface

| Abstract Class                         | Interface                       |
| -------------------------------------- | ------------------------------- |
| Can have abstract and concrete methods | Methods are abstract by default |
| Supports partial abstraction           | Supports complete abstraction   |
| Uses extends                           | Uses implements                 |
| Can have constructors                  | Cannot have constructors        |

---

## Advantages of Abstraction

* Reduces Complexity
* Improves Security
* Improves Maintainability
* Increases Flexibility
* Promotes Reusability

---

## Key Points

* Abstraction hides implementation details.
* Achieved using Abstract Classes and Interfaces.
* Abstract classes cannot be instantiated.
* Abstract methods do not contain a body.
* Child classes must implement abstract methods.
* Abstraction focuses on what an object does.
