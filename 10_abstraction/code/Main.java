abstract class Animal {

    // Abstract Method
    abstract void sound();

    // Concrete Method
    void eat() {
        System.out.println("Animal is eating.");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks: Woof Woof!");
    }
}

class Cat extends Animal {

    @Override
    void sound() {
        System.out.println("Cat meows: Meow Meow!");
    }
}

public class Main {

    public static void main(String[] args) {

        Dog dog = new Dog();
        Cat cat = new Cat();

        System.out.println("===== Dog =====");
        dog.sound();
        dog.eat();

        System.out.println();

        System.out.println("===== Cat =====");
        cat.sound();
        cat.eat();
    }
}

// Output:

// ===== Dog =====
// Dog barks: Woof Woof!
// Animal is eating.

// ===== Cat =====
// Cat meows: Meow Meow!
// Animal is eating.