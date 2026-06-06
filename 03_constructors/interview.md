# Constructors Interview Questions

## 1. What is a constructor?

A constructor is a special member of a class used to initialize objects. It is automatically called when an object is created.

---

## 2. Why are constructors used?

Constructors are used to initialize object data at the time of object creation.

---

## 3. What is the difference between a constructor and a method?

Constructor:

* Same name as class
* No return type
* Called automatically

Method:

* Can have any name
* Has a return type or void
* Called explicitly

---

## 4. What are the types of constructors in Java?

1. Default Constructor
2. No-Argument Constructor
3. Parameterized Constructor

Constructor Overloading is also supported.

---

## 5. What is a default constructor?

A default constructor is automatically provided by Java if the programmer does not create any constructor.

---

## 6. What is a parameterized constructor?

A constructor that accepts arguments during object creation.

Example:

```java
Student s1 = new Student("John", 20);
```

---

## 7. Can constructors be overloaded?

Yes.

Multiple constructors with different parameter lists can exist in the same class.

---

## 8. Can constructors return values?

No.

Constructors cannot have return types.

---

## 9. When is a constructor executed?

Immediately after object creation.

Example:

```java
Student s1 = new Student();
```

---

## 10. Can a class have multiple constructors?

Yes.

This is known as constructor overloading.
