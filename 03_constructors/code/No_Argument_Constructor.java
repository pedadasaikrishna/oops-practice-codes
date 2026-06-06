class Student{
    String name;
    int age;
    String rollNo;

    // No-Argument Constructor
    Student(){
        name = "Bhai";
        age = 30;
        rollNo = "p4d1";
    }
}
public class No_Argument_Constructor {
    public static void main(String [] args){
        Student s1 = new Student();
        System.out.println( "Name of the student: " +  s1.name);
        System.out.println( "Age of the student: " +  s1.age);
        System.out.println( "Roll No of the student: " +  s1.rollNo);
    }
}
