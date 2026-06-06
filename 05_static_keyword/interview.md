# Static Keyword Interview Questions

## 1. What is the static keyword?

The `static` keyword belongs to the class rather than an object.

A static member is shared among all objects of the class.

---

## 2. What is a static variable?

A variable declared using the static keyword.

It is shared among all objects of the class.

---

## 3. Why are static variables used?

To save memory when a value is common for all objects.

---

## 4. What is a static method?

A method that belongs to the class and can be called without creating an object.

Example:

```java
Math.max(10, 20);
```

---

## 5. Can a static method access instance variables?

No.

A static method cannot directly access instance variables.

---

## 6. How do you call a static method?

Using the class name.

```java
ClassName.methodName();
```

---

## 7. Why is the main method static?

Because the JVM must call it without creating an object.

---

## 8. What is a static block?

A block used for static initialization.

It executes when the class is loaded.

---

## 9. What is the execution order between a static block and the main method?

First:

```text
Static Block
```

Then:

```text
Main Method
```

---

## 10. What is the difference between static and non-static variables?

Static Variable:

* Shared among all objects.
* One copy exists.

Non-Static Variable:

* Separate copy for every object.
