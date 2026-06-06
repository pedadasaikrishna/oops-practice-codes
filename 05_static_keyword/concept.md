# Static Keyword

## What is the static Keyword?

The `static` keyword belongs to the class rather than an object.

A static member is shared among all objects of the class.

---

## Why Do We Need static?

Consider the following example:

```java
class Student {

    String name;
    String college = "ABC College";

}
```

If 100 Student objects are created, then each object gets its own copy of `college`.

This wastes memory because the college name is the same for all students.

Instead:

```java
class Student {

    String name;
    static String college = "ABC College";

}
```

Now only one copy of `college` exists and is shared by all objects.

---

## Static Variable

A variable declared with the `static` keyword is called a static variable or class variable.

```java
class Student {

    static String college = "ABC College";

}
```

Characteristics:

* Belongs to the class.
* Shared among all objects.
* Memory allocated only once.
* Created when the class is loaded.

---

## Accessing Static Variables

Using Class Name:

```java
Student.college
```

Using Object:

```java
s1.college
```

Recommended:

```java
Student.college
```

---

## Static Method

A method declared with the `static` keyword is called a static method.

```java
class Demo {

    static void display() {
        System.out.println("Static Method");
    }

}
```

Call:

```java
Demo.display();
```

No object is required.

---

## Why Use Static Methods?

Because the method belongs to the class itself.

Example:

```java
class Calculator {

    static int add(int a, int b) {
        return a + b;
    }

}
```

Call:

```java
Calculator.add(10, 20);
```

---

## Rules of Static Methods

Static methods can access:

```java
static variables
static methods
```

Static methods cannot directly access:

```java
instance variables
instance methods
```

Example:

```java
class Student {

    String name;
    static String college;

    static void show() {
        System.out.println(college);
    }

}
```

Valid.

---

Example:

```java
class Student {

    String name;

    static void show() {
        System.out.println(name);
    }

}
```

Invalid.

Reason:

Static methods belong to the class, while instance variables belong to objects.

---

## Static Block

A block declared using the `static` keyword.

```java
class Demo {

    static {
        System.out.println("Static Block Executed");
    }

}
```

Purpose:

Used for static initialization.

this static block of code will be exicuted 1st by the jvm

---

## Execution Order

```java
Static Block
Main Method
```

Example:

```java
class Demo {

    static {
        System.out.println("Static Block");
    }

    public static void main(String[] args) {
        System.out.println("Main Method");
    }

}
```

Output:

```text
Static Block
Main Method
```

---

## Static Nested Class

A class declared static inside another class.

```java
class Outer {

    static class Inner {

    }

}
```

Used rarely in fresher interviews but good to know.

---

## Difference Between Static and Non-Static Members

| Static                  | Non-Static                    |
| ----------------------- | ----------------------------- |
| Belongs to class        | Belongs to object             |
| Shared among objects    | Separate copy for each object |
| Access using class name | Access using object           |
| Created once            | Created for every object      |

---

## Advantages of Static Members

* Saves memory
* Easy access without object creation
* Shared data among all objects
* Useful for utility methods
