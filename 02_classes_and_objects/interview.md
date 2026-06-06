# Classes and Objects Interview Questions

## 1. What is a class?

A class is a user-defined blueprint or template used to create objects. It contains data members and methods that define the properties and behavior of objects.

---

## 2. What is an object?

An object is an instance of a class. It occupies memory and can access the variables and methods defined in the class.

Example:

```java
Student s1 = new Student();
```

---

## 3. What is the difference between a class and an object?

| Class                  | Object             |
| ---------------------- | ------------------ |
| Blueprint              | Instance           |
| Logical entity         | Physical entity    |
| No memory allocation   | Memory allocation  |
| Used to create objects | Created from class |

---

## 4. Can a class create multiple objects?

Yes.

A single class can create multiple objects, and each object can store different values.

Example:

```java
Student s1 = new Student();
Student s2 = new Student();
Student s3 = new Student();
```

---

## 5. What is stored inside a reference variable?

A reference variable stores the address (reference) of an object, not the actual object itself.

Example:

```java
Student s1 = new Student();
```

Here, `s1` stores the reference to the Student object created in memory.
