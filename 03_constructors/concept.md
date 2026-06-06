# Constructors

## What is a Constructor?

A constructor is a special (method) member of a class that is automatically executed when an object is created.

Its primary purpose is to initialize object data.

---

## Characteristics of Constructors

* Constructor name must be the same as the class name.
* Constructors do not have a return type.
* Constructors are called automatically when an object is created.
* A constructor can be overloaded.
* Constructors are used for object initialization.

---

## Syntax

```java
class Student {

    Student() {
        System.out.println("Constructor Called");
    }

}
```

Object Creation:

```java
Student s1 = new Student();
```

Output:

```text
Constructor Called
```

---

## Why Do We Need Constructors?

Without constructors:

```java
Student s1 = new Student();

s1.name = "John";
s1.age = 20;
```

With constructors:

```java
Student s1 = new Student("John", 20);
```

Constructors make initialization easier and cleaner.

---

# Types of Constructors

## 1. Default Constructor

A constructor with no parameters.

```java
class Student {

    Student() {
        System.out.println("Default Constructor");
    }

}

Important point : even though the user not written the Constructor, jvm will initilize the Constructor by default 
```

---

## 2. No-Argument Constructor

A user-defined constructor that accepts no arguments.

```java
class Student {

    Student() {
        System.out.println("Student Created");
    }

}
```

Interview Note:

Many students confuse Default Constructor and No-Argument Constructor.

Default Constructor:
Automatically provided by Java if no constructor exists.

No-Argument Constructor:
Explicitly written by the programmer.

---

## 3. Parameterized Constructor

A constructor that accepts parameters.

```java
class Student {

    String name;

    Student(String n) {
        name = n;
    }

}
```

---

## 4. Constructor Overloading

Multiple constructors in the same class with different parameter lists.

```java
class Student {

    Student() {}

    Student(String name) {}

    Student(String name, int age) {}

}
```

This is called Constructor Overloading.

---

## Constructor Execution Flow

```java
Student s1 = new Student();
```

Steps:

1. Memory is allocated.
2. Constructor is invoked.
3. Object variables are initialized.
4. Reference is assigned.

---

## Rules of Constructors

Valid:

```java
Student() {}
```

Invalid:

```java
void Student() {}
```

Reason:

Constructors do not have return types.

---

## Difference Between Method and Constructor

| Constructor          | Method                  |
| -------------------- | ----------------------- |
| Same name as class   | Any valid name          |
| No return type       | Has return type or void |
| Called automatically | Called explicitly       |
| Initializes object   | Performs operations     |

---

## Advantages of Constructors

* Easy object initialization
* Cleaner code
* Reduces repetitive assignments
* Improves readability
* Supports constructor overloading
