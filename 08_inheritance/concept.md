# Inheritance
![Inheritance](.././assets/images/inheritance.png)
## What is Inheritance?

Inheritance is the process by which one class acquires the properties and behaviors of another class.

Inheritance promotes code reusability and establishes an IS-A relationship between classes.

---

## Why Do We Need Inheritance?

Without inheritance:

```java
class Car {

    String brand;
    void start() {}

}

class Bike {

    String brand;
    void start() {}

}
```

The same code gets repeated.

Inheritance allows us to write common code once and reuse it.

---

## Terminology

### Parent Class

The class whose properties are inherited.

Also called:

* Super Class
* Base Class
* Parent Class

Example:

```java id="a1w2e3"
class Vehicle {

}
```

---

### Child Class

The class that inherits from another class.

Also called:

* Sub Class
* Derived Class
* Child Class

Example:

```java id="b2x3y4"
class Car extends Vehicle {

}
```

---

## Syntax

```java id="c3z4a5"
class Parent {

}

class Child extends Parent {

}
```

Keyword Used:

```java id="d4v5b6"
extends
```

---

## Example

```java id="e5n6m7"
class Vehicle {

    void start() {
        System.out.println("Vehicle Started");
    }

}

class Car extends Vehicle {

}
```

Usage:

```java id="f6p7q8"
Car c1 = new Car();

c1.start();
```

Output:

```text id="g7r8s9"
Vehicle Started
```

---

## Advantages of Inheritance

* Code Reusability
* Reduced Code Duplication
* Better Maintainability
* Easy Extension of Existing Code
* Supports Method Overriding

---

# Types of Inheritance

## 1. Single Inheritance

One child inherits from one parent.

![Single](.././assets/images/single.png)

Example:

```java id="i9v0w1"
class Animal {

}

class Dog extends Animal {

}
```

---

## 2. Multilevel Inheritance

A class inherits from a child class.

![Multilevel](.././assets/images/multilevel.png)

Example:

```java id="k1z2a3"
class Animal {

}

class Dog extends Animal {

}

class Puppy extends Dog {

}
```

---

## 3. Hierarchical Inheritance

Multiple child classes inherit from one parent.

![Hierarchical](.././assets/images/hierarchical.png)

Example:

```java id="m3d4e5"
class Animal {

}

class Dog extends Animal {

}

class Cat extends Animal {

}
```

---

## Multiple Inheritance

Java does not support multiple inheritance through classes.

Invalid:

```java id="n4f5g6"
class C extends A, B {

}
```

Reason:

To avoid ambiguity problems.

Java supports multiple inheritance through interfaces.

---

## Method Inheritance

Child classes inherit methods from parent classes.

Example:

```java id="o5h6i7"
class Animal {

    void eat() {
        System.out.println("Eating");
    }

}

class Dog extends Animal {

}
```

Usage:

```java id="p6j7k8"
Dog d = new Dog();

d.eat();
```

---

## Variable Inheritance

Child classes inherit variables from parent classes.

Example:

```java id="q7l8m9"
class Animal {

    String name = "Animal";

}

class Dog extends Animal {

}
```

---

## Constructor and Inheritance

Constructors are not inherited.

Example:

```java id="r8n9o0"
class Animal {

    Animal() {
        System.out.println("Animal Constructor");
    }

}
```

The constructor is executed when a child object is created, but it is not inherited.

---

## super Keyword

Used to refer to parent class members.

Example:

```java id="s9p0q1"
class Animal {

    String name = "Animal";

}

class Dog extends Animal {

    void display() {
        System.out.println(super.name);
    }

}
```

---

## IS-A Relationship

Inheritance represents an IS-A relationship.

Examples:

```text id="t0r1s2"
Dog IS-A Animal

Car IS-A Vehicle

Student IS-A Person
```

If an IS-A relationship exists, inheritance can be used.

---

## Difference Between Inheritance and Composition

Inheritance:

```text id="u1t2u3"
IS-A Relationship
```

Composition:

```text id="v2v3w4"
HAS-A Relationship
```

Examples:

```text id="w3x4y5"
Car IS-A Vehicle

Car HAS-A Engine
```

---

## Key Points

* Inheritance provides code reusability.
* extends keyword is used.
* Child classes inherit variables and methods.
* Constructors are not inherited.
* Java supports:

  * Single Inheritance
  * Multilevel Inheritance
  * Hierarchical Inheritance
* Java does not support Multiple Inheritance using classes.
