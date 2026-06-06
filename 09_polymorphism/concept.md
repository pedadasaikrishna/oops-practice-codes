# Polymorphism
![Polymorphism](.././assets/images/poly.png)
## What is Polymorphism?

The word Polymorphism is derived from greek:

```text
Poly  = Many
Morph = Forms
```

Polymorphism means "One Thing, Many Forms".

In Java, polymorphism allows the same method or reference to behave differently in different situations.

---

## Why Do We Need Polymorphism?

Suppose different animals make different sounds.

```text
Dog -> Bark
Cat -> Meow
Cow -> Moo
```

Instead of creating separate method names:

```java
dogSound()
catSound()
cowSound()
```

We can use a common method:

```java
sound()
```

and allow different implementations.

This is Polymorphism.

---

# Types of Polymorphism
![types](.././assets/images/poly2.png)
Java supports two types of polymorphism:

1. Compile-Time Polymorphism
2. Run-Time Polymorphism

---

# 1. Compile-Time Polymorphism

Also known as:

```text
Method Overloading
Static Polymorphism
Early Binding
```

It occurs when multiple methods have the same name but different parameters.

---

## Method Overloading

Example:

```java
class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

}
```

Same method name:

```java
add()
```

Different parameter lists.

The compiler decides which method to call.

Hence:

```text
Compile-Time Polymorphism
```

---

## Rules for Method Overloading

Valid:

```java
show(int a)

show(String name)

show(int a, int b)
```

Invalid:

Changing only return type.

```java
int show()

double show()
```

---

# 2. Run-Time Polymorphism

Also known as:

```text
Method Overriding
Dynamic Polymorphism
Late Binding
```

It occurs when a child class provides its own implementation of a parent class method.

---

## Method Overriding

Example:

```java
class Animal {

    void sound() {
        System.out.println("Animal Sound");
    }

}

class Dog extends Animal {

    void sound() {
        System.out.println("Bark");
    }

}
```

The child class overrides the parent method.

---

## Dynamic Method Dispatch

Example:

```java
Animal a = new Dog();

a.sound();
```

Output:

```text
Bark
```

Although the reference type is:

```java
Animal
```

the method of:

```java
Dog
```

is executed.

Decision happens at runtime.

Hence:

```text
Run-Time Polymorphism
```

---

## Method Overloading vs Method Overriding

| Method Overloading       | Method Overriding      |
| ------------------------ | ---------------------- |
| Same class               | Parent and Child class |
| Compile-Time             | Run-Time               |
| Different parameters     | Same parameters        |
| Inheritance not required | Inheritance required   |
| Faster                   | Slightly slower        |

---

## Rules for Method Overriding

### Rule 1

Method name must be same.

---

### Rule 2

Parameters must be same.

---

### Rule 3

Inheritance must exist.

---

### Rule 4

Return type should be same or compatible.

---

### Rule 5

Access modifier should not be more restrictive.

---

## Can Static Methods be Overridden?

No.

Static methods are not overridden.

They are hidden.

---

## Can Constructors be Overridden?

No.

Constructors are not inherited.

Therefore they cannot be overridden.

---

## Can Private Methods be Overridden?

No.

Private methods are not visible to child classes.

---

## Real World Example

Parent:

```java
Payment
```

Method:

```java
pay()
```

Children:

```java
PhonePe
GooglePay
Paytm
```

Each provides its own implementation of:

```java
pay()
```

This is Run-Time Polymorphism.

---

## Advantages of Polymorphism

* Flexibility
* Reusability
* Extensibility
* Cleaner Code
* Loose Coupling

---

## Key Points

* Polymorphism means One Thing, Many Forms.
* Two Types:

  * Compile-Time Polymorphism
  * Run-Time Polymorphism
* Method Overloading → Compile-Time Polymorphism.
* Method Overriding → Run-Time Polymorphism.
* Dynamic Method Dispatch is the core of Run-Time Polymorphism.
