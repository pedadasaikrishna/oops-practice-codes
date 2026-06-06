# Classes and Objects
![classes & Objects](../assets/images/class&obj.png)
## Class

A class is a user-defined blueprint or template used to create objects.

A class defines:

* Attributes (Data Members)
* Methods (Member Functions)

A class does not occupy memory until an object is created.

### Syntax

```java
class Student {
    String name;
    int age;
}
```

In the above example:

* Student is a class.
* name and age are attributes.

---

## Object

An object is an instance of a class.

Objects are used to access the data and methods defined inside a class.

### Syntax

```java
Student s1 = new Student();
```

Here:

* Student is the class.
* s1 is the reference variable.
* new Student() creates an object.

---

## Memory Allocation

When an object is created:

```java
Student s1 = new Student();
```

* Memory is allocated for the object.
* Instance variables get default values.
* The reference variable stores the address of the object.

---

## Multiple Objects

One class can create multiple objects.

Example:

```java
Student s1 = new Student();
Student s2 = new Student();
Student s3 = new Student();
```

Each object maintains its own separate state.

---

## Real-World Example

Class:
Car

Objects:

* BMW
* Audi
* Tesla

The class defines the structure, while objects represent actual entities.

---

## Difference Between Class and Object

| Class                  | Object             |
| ---------------------- | ------------------ |
| Blueprint              | Instance           |
| Logical entity         | Physical entity    |
| No memory allocated    | Memory allocated   |
| Used to create objects | Created from class |

---
