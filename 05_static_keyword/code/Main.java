class Student{
    String name;
    int rollNo;
    static String CollegeName = "Vishnu Institute of Technology";

    static void displayStudentInfo(Student s){
        System.out.println("Name: " + s.name);
        System.out.println("Roll No: " + s.rollNo);
        System.out.println("College Name: " + CollegeName);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Sai";
        s1.rollNo = 101;

        Student s2 = new Student();
        s2.name = "Bob";
        s2.rollNo = 102;
        // now we can call the static method using the class name and pass the student object as an argument
        Student.displayStudentInfo(s1);
        System.out.println();
        Student.displayStudentInfo(s2);
    }
}