# Interfaces Interview Questions

## 1. What is an Interface?

An Interface is a blueprint of a class that contains abstract methods and constants.

---

## 2. Why are Interfaces used?

Interfaces are used to achieve:

* Abstraction
* Multiple Inheritance
* Loose Coupling

---

## 3. Can we create an object of an Interface?

No.

Interfaces are incomplete and cannot be instantiated.

---

## 4. What is the difference between extends and implements?

extends:
Used for class inheritance.

implements:
Used when a class implements an interface.

---

## 5. Are interface methods abstract?

Yes.

Interface methods are public abstract by default.

---

## 6. Are interface variables final?

Yes.

Interface variables are:

```java
public static final
```

by default.

---

## 7. Can an interface contain method implementations?

Yes.

Using:

* default methods
* static methods

(Java 8 onwards)

---

## 8. Can a class implement multiple interfaces?

Yes.

Example:

```java
class Demo implements A, B {

}
```

---

## 9. Can an interface extend another interface?

Yes.

Example:

```java
interface B extends A {

}
```

---

## 10. Which feature of Java allows multiple inheritance?

Interfaces.
