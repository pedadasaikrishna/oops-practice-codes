# Interfaces

## What is an Interface?

An Interface is a blueprint of a class that contains abstract methods and constants.

It is used to achieve abstraction and multiple inheritance in Java.

An interface specifies what a class should do, but not how it should do it.

---

## Why Do We Need Interfaces?

Suppose different classes perform the same action in different ways.

Example:

* Car starts differently.
* Bike starts differently.
* Bus starts differently.

All can have a common method:

```java
start()
```

Interfaces provide a common contract for all classes.

---

## Syntax

```java
interface Vehicle {

    void start();

}
```

Implementing Interface:

```java
class Car implements Vehicle {

    public void start() {
        System.out.println("Car Started");
    }

}
```

---

## Important Rules

### Rule 1

Interface methods are public and abstract by default.

```java
interface Demo {

    void show();

}
```

Compiler treats it as:

```java
interface Demo {

    public abstract void show();

}
```

---

### Rule 2

Interface variables are public static final by default.

```java
interface Demo {

    int X = 10;

}
```

Compiler treats it as:

```java
public static final int X = 10;
```

---

### Rule 3

Objects cannot be created for interfaces.

Invalid:

```java
Vehicle v = new Vehicle();
```

Reason:

Interfaces are incomplete.

---

### Rule 4

A class must implement all interface methods.

Example:

```java
interface Vehicle {

    void start();

}

class Car implements Vehicle {

    public void start() {
        System.out.println("Car Started");
    }

}
```

---

## Interface Reference

Valid:

```java
Vehicle v = new Car();
```

This is one of the most important interview concepts.

Interface reference can hold the object of an implementing class.

---

## Multiple Inheritance Using Interfaces

Java does not support multiple inheritance through classes.

Invalid:

```java
class C extends A, B {

}
```

Java supports multiple inheritance through interfaces.

Example:

```java
interface A {

    void show();

}

interface B {

    void display();

}

class Demo implements A, B {

    public void show() {

    }

    public void display() {

    }

}
```

---

## Interface Inheritance

An interface can inherit another interface.

```java
interface A {

    void show();

}

interface B extends A {

    void display();

}
```

---

## Marker Interface

An interface with no methods.

Example:

```java
interface Demo {

}
```

Used to provide information to the JVM or compiler.

Examples:

```java
Serializable
Cloneable
```

---

## Functional Interface

An interface containing exactly one abstract method.

Example:

```java
interface Calculator {

    int add(int a, int b);

}
```

Commonly used with Lambda Expressions.

---

## Default Method

Java 8 introduced default methods.

```java
interface Demo {

    default void show() {
        System.out.println("Default Method");
    }

}
```

Allows method implementation inside interfaces.

---

## Static Method in Interface

```java
interface Demo {

    static void display() {
        System.out.println("Static Method");
    }

}
```

Call:

```java
Demo.display();
```

---

## Difference Between Abstract Class and Interface

| Interface                         | Abstract Class                         |
| --------------------------------- | -------------------------------------- |
| Supports multiple inheritance     | Does not support multiple inheritance  |
| Methods are abstract by default   | Can have abstract and concrete methods |
| Variables are public static final | Can have normal variables              |
| No constructors                   | Can have constructors                  |

---

## Advantages of Interfaces

* Achieves abstraction
* Supports multiple inheritance
* Improves flexibility
* Promotes loose coupling
* Defines common contracts

---

## Real World Example

Interface:

```java
Payment
```

Methods:

```java
pay()
```

Classes:

```java
PhonePe
GooglePay
Paytm
```

Each class implements payment differently.

---

## Key Points

* Interface is a blueprint of a class.
* Interfaces achieve abstraction.
* Interfaces support multiple inheritance.
* Objects cannot be created for interfaces.
* Classes implement interfaces.
* Interface methods are public abstract by default.

---
