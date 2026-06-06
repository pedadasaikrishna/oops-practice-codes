# Encapsulation Interview Questions

## 1. What is Encapsulation?

Encapsulation is the process of binding data and methods into a single unit.

---

## 2. How is Encapsulation achieved in Java?

Using:

* private variables
* public getter methods
* public setter methods

---

## 3. Why is Encapsulation important?

It provides:

* Data Security
* Data Hiding
* Controlled Access
* Better Maintainability

---

## 4. What is Data Hiding?

Data Hiding is the process of restricting direct access to data using access modifiers.

---

## 5. What is the difference between Encapsulation and Data Hiding?

Encapsulation:
Wrapping data and methods together.

Data Hiding:
Restricting direct access to data.

---

## 6. What is a Getter Method?

A method used to retrieve the value of a private variable.

Example:

```java
public String getName() {
    return name;
}
```

---

## 7. What is a Setter Method?

A method used to update the value of a private variable.

Example:

```java
public void setName(String name) {
    this.name = name;
}
```

---

## 8. Which access modifier is mostly used in Encapsulation?

private

---

## 9. Can Encapsulation be achieved without Getter and Setter methods?

No.

For fresher-level Java, encapsulation is generally implemented using private variables and public getter/setter methods.

---

## 10. Give a real-world example of Encapsulation.

ATM Machine

Users can perform operations through buttons and menus but cannot directly access internal banking data.
