# this Keyword Interview Questions

## 1. What is the this keyword?

The `this` keyword is a reference variable that refers to the current object of a class.

---

## 2. Why is the this keyword used?

It is mainly used to differentiate instance variables from local variables when both have the same name.

Example:

```java
class Student {

    String name;

    Student(String name) {
        this.name = name;
    }

}
```

---

## 3. Can this be used inside a constructor?

Yes.

It is commonly used inside constructors for object initialization.

---

## 4. Can this call another constructor?

Yes.

Using:

```java
this();
```

a constructor can call another constructor of the same class.

---

## 5. What is constructor chaining?

Calling one constructor from another constructor of the same class using `this()` is called constructor chaining.

---

## 6. What is the rule for using this()?

`this()` must always be the first statement inside a constructor.

---

## 7. Can this be used to call methods?

Yes.

Example:

```java
this.display();
```

---

## 8. Can this be passed as an argument?

Yes.

The current object can be passed as an argument using `this`.

---

## 9. Can this be returned from a method?

Yes.

Example:

```java
return this;
```

---

## 10.  What is stored inside this?

Answer:

The `this` keyword stores the reference of the current object.
