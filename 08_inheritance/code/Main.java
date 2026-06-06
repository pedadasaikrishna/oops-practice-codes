class Animal {

    protected String name;

    Animal(String name) {
        this.name = name;
        System.out.println("Animal Constructor Called");
    }

    void eat() {
        System.out.println(name + " is eating.");
    }

    void sleep() {
        System.out.println(name + " is sleeping.");
    }
}

class Dog extends Animal {

    Dog(String name) {
        super(name);
        System.out.println("Dog Constructor Called");
    }
}

class Cat extends Animal {

    Cat(String name) {
        super(name);
        System.out.println("Cat Constructor Called");
    }
}

class Cow extends Animal {

    Cow(String name) {
        super(name);
        System.out.println("Cow Constructor Called");
    }
}

public class Main {

    public static void main(String[] args) {

        Dog dog = new Dog("Tommy");
        Cat cat = new Cat("Kitty");
        Cow cow = new Cow("Gauri");

        System.out.println("\n===== Dog =====");
        dog.eat();
        dog.sleep();

        System.out.println("\n===== Cat =====");
        cat.eat();
        cat.sleep();

        System.out.println("\n===== Cow =====");
        cow.eat();
        cow.sleep();
    }
}


// Output:

// Animal Constructor Called
// Dog Constructor Called
// Animal Constructor Called
// Cat Constructor Called
// Animal Constructor Called
// Cow Constructor Called

// ===== Dog =====
// Tommy is eating.
// Tommy is sleeping.

// ===== Cat =====
// Kitty is eating.
// Kitty is sleeping.

// ===== Cow =====
// Gauri is eating.
// Gauri is sleeping.