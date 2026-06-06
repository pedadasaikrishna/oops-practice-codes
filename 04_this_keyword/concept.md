# this Keyword

## What is the this Keyword?

The `this` keyword is a reference variable that refers to the current object.

It is used to access the current object's variables and methods.

---

## Why Do We Need the this Keyword?

Consider the following example:

```java
class Student {

    String name;

    Student(String name) {
        name = name;
    }

}
```

Problem:

Both variables have the same name.

Java gets confused between:

* Instance Variable
* Local Variable (Parameter)

As a result, the instance variable does not get updated.

To solve this problem, we use the `this` keyword.

```java
class Student {

    String name;

    Student(String name) {
        this.name = name;
    }

}
```

Here:

* `this.name` → Instance Variable
* `name` → Local Variable (Parameter)

---

## this Refers to Current Object

```java
class Student {

    String name;

    Student(String name) {
        this.name = name;
    }

}
```

When:

```java
Student s1 = new Student("Bhai");
```

`this` refers to `s1`.

---

## Uses of this Keyword

### 1. Refer Current Object Instance Variable

Most common use.

```java
class Employee {

    String name;

    Employee(String name) {
        this.name = name;
    }

}
```

---

### 2. Invoke Current Object Method

```java
class Student {

    void display() {
        System.out.println("Display Method");
    }

    void show() {
        this.display();
    }

}
```

The compiler automatically adds `this`.

```java
display();
```

is equivalent to

```java
this.display();
```

---

### 3. Invoke Current Class Constructor

Constructor Chaining.

```java
class Student {

    Student() {
        System.out.println("Default Constructor");
    }

    Student(String name) {
        this();
    }

}
```

Here:

```java
this();
```

calls another constructor of the same class.

---

## Constructor Chaining

```java
class Student {

    Student() {
        System.out.println("Constructor 1");
    }

    Student(String name) {
        this();
        System.out.println("Constructor 2");
    }

}
```

Output:

```text
Constructor 1
Constructor 2
```

Important Rule:

```java
this();
```

must be the first statement inside a constructor.

Valid:

```java
Student(String name) {
    this();
}
```

Invalid:

```java
Student(String name) {
    System.out.println(name);
    this();
}
```

---

## Passing Current Object as Argument

```java
class Student {

    void display(Student obj) {
        System.out.println("Method Called");
    }

    void show() {
        display(this);
    }

}
```

Here, the current object is passed as an argument.

---

## Returning Current Object

```java
class Student {

    Student getObject() {
        return this;
    }

}
```

The current object is returned.

---



## Difference Between this and Object Reference

```java
Student s1 = new Student();
```

Here:

```java
s1
```

is used outside the class.

Inside the class:

```java
this
```

is used to refer to the same object.

---

## Key Points

* `this` refers to the current object.
* Used to differentiate instance and local variables.
* Can call methods of the current object.
* Can call constructors of the current class.
* Can pass the current object as an argument.
* Can return the current object.
