class Student {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name; 
        this.age = age;   
    }

    void displayInfo() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
    }
}

public class Main {
    public static void main(String[] args) {
        Student student1 = new Student("Bhai", 20);
        student1.displayInfo();
    }
}