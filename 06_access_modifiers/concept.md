# Access Modifiers
![Access Modifiers](../assets/images/Access%20Modifiers.png)
## What are Access Modifiers?

Access Modifiers are keywords used to control the accessibility (visibility) of classes, variables, methods, and constructors.

They determine where a member can be accessed from.

Java provides four access modifiers:

1. private
2. default
3. protected
4. public

---

## Why Do We Need Access Modifiers?

Not every variable or method should be accessible from everywhere.

Example:

In a Bank Account,

```java
balance
password
pin
```

should not be directly accessible by every class.

Access Modifiers help provide security and data hiding.

---

# 1. Private Access Modifier

The most restrictive access modifier.

Members declared as private can only be accessed within the same class.

Example:

```java
class Student {

    private String name;

}
```

Valid:

```java
class Student {

    private String name;

    void display() {
        System.out.println(name);
    }

}
```

Invalid:

```java
Student s1 = new Student();
System.out.println(s1.name);
```

Reason:

Private members cannot be accessed outside the class.

---

## Uses of Private

* Data Hiding
* Encapsulation
* Sensitive Information

Examples:

* Password
* PIN
* Salary
* Bank Balance

---

# 2. Default Access Modifier

If no access modifier is specified, Java uses default access.

Example:

```java
class Student {

    String name;

}
```

Default members are accessible:

* Inside the same class
* Inside the same package

Not accessible outside the package.

---

# 3. Protected Access Modifier

Protected members can be accessed:

* Within the same class
* Within the same package
* Through inheritance outside the package

Example:

```java
class Vehicle {

    protected String brand;

}
```

Child classes can access protected members.

---

# 4. Public Access Modifier

The least restrictive access modifier.

Public members can be accessed from anywhere in the project.

Example:

```java
public class Student {

    public String name;

}
```

Accessible:

* Same Class
* Same Package
* Different Package
* Subclass

---

## Access Modifier Visibility Table

![CMP of Access Modifiers](../assets/images/cmp_Access%20Modifiers.png)
This table is one of the most frequently asked interview concepts.

---

## Access Modifiers on Classes

Only two modifiers are allowed for top-level classes:

```java
public
default
```

Valid:

```java
public class Student {

}
```

Valid:

```java
class Student {

}
```

Invalid:

```java
private class Student {

}
```

Invalid:

```java
protected class Student {

}
```

Top-level classes cannot be private or protected.

---

## Access Modifiers and Encapsulation

Example:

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

This is the most common use of access modifiers in Java.

Private variables are accessed through public methods.

---

## Difference Between Public and Private

| Public                        | Private                      |
| ----------------------------- | ---------------------------- |
| Accessible everywhere         | Accessible only inside class |
| Less secure                   | More secure                  |
| Used for common functionality | Used for sensitive data      |

---

## Key Points

* private is the most restrictive.
* public is the least restrictive.
* default works within the same package.
* protected is mainly used in inheritance.
* Access Modifiers provide security and data hiding.
