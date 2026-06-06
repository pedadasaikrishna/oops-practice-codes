# Encapsulation
![Encapsulation](.././assets/images/encapsulation.png)
## What is Encapsulation?

Encapsulation is the process of binding data (variables) and methods (functions) into a single unit.

In Java, a class is an example of encapsulation because it contains both data and methods.

---

## Definition

Encapsulation is achieved by:

1. Declaring variables as private.
2. Providing public getter and setter methods to access and modify the data.

---

## Why Do We Need Encapsulation?

Without encapsulation:

```java
class Student {

    String name;
    int age;

}
```

Any class can directly modify the data.

```java
s1.age = -100;
```

This may lead to invalid data.

Encapsulation helps protect data from unauthorized access.

---

## Real World Example

ATM Machine

You can:

* Deposit Money
* Withdraw Money
* Check Balance

You cannot directly access or modify the bank's internal data.

The implementation details remain hidden.

This is encapsulation.

---

## Basic Example

```java
class Student {

    private String name;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

}
```

Access:

```java
Student s1 = new Student();

s1.setName("Bhai");

System.out.println(s1.getName());
```

---

## Private Variables

Private variables cannot be accessed directly outside the class.

Example:

```java
class Student {

    private String name;

}
```

Invalid:

```java
Student s1 = new Student();

s1.name = "John";
```

Compilation Error.

---

## Getter Method

Getter methods are used to retrieve data.

Example:

```java
public String getName() {
    return name;
}
```

Purpose:

Read the value of a private variable.

---

## Setter Method

Setter methods are used to modify data.

Example:

```java
public void setName(String name) {
    this.name = name;
}
```

Purpose:

Update the value of a private variable.

---

## Data Hiding

Encapsulation provides Data Hiding.

Example:

```java
private double balance;
```

Users cannot directly modify the balance.

Access must happen through methods.

---

## Controlled Access

Encapsulation allows validation before updating data.

Example:

```java
public void setAge(int age) {

    if(age > 0) {
        this.age = age;
    }

}
```

Invalid values can be prevented.

---

## Advantages of Encapsulation

* Data Security
* Data Hiding
* Better Control
* Easy Maintenance
* Increased Flexibility
* Improved Reusability

---

## Encapsulation vs Data Hiding

Encapsulation:
Wrapping data and methods together.

Data Hiding:
Restricting direct access to data.

Encapsulation helps achieve Data Hiding.

---

## Common Example

```java
class BankAccount {

    private double balance;

    public void deposit(double amount) {
        balance += amount;
    }

    public double getBalance() {
        return balance;
    }

}
```

Users cannot directly modify balance.

---

## Java Bean Class

A class is called a Java Bean if:

* All variables are private.
* Public getter methods exist.
* Public setter methods exist.

Example:

```java
class Student {

    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
```

---

## Key Points

* Encapsulation binds data and methods together.
* Private variables are commonly used.
* Getter methods retrieve data.
* Setter methods modify data.
* Encapsulation provides data security.
* Encapsulation improves maintainability.
