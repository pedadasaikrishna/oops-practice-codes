# Polymorphism Interview Questions

## 1. What is Polymorphism?

Polymorphism means One Thing, Many Forms.

It allows a method or object reference to behave differently in different situations.

---

## 2. What are the types of Polymorphism in Java?

1. Compile-Time Polymorphism
2. Run-Time Polymorphism

---

## 3. What is Compile-Time Polymorphism?

Compile-Time Polymorphism is achieved through Method Overloading.

The compiler decides which method to call.

---

## 4. What is Run-Time Polymorphism?

Run-Time Polymorphism is achieved through Method Overriding.

The JVM decides which method to execute at runtime.

---

## 5. What is Method Overloading?

Having multiple methods with the same name but different parameter lists.

---

## 6. What is Method Overriding?

Providing a new implementation of a parent class method in a child class.

---

## 7. What is Dynamic Method Dispatch?

Dynamic Method Dispatch is the mechanism through which an overridden method is resolved at runtime.

Example:

```java
Animal a = new Dog();
a.sound();
```

---

## 8. Can Constructors be Overridden?

No.

Constructors are not inherited.

---

## 9. Can Static Methods be Overridden?

No.

Static methods are hidden, not overridden.

---

## 10. What is the difference between Overloading and Overriding?

Overloading:

* Compile-Time
* Same Class
* Different Parameters

Overriding:

* Run-Time
* Parent and Child Class
* Same Parameters

