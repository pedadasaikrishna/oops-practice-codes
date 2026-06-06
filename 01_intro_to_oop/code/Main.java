// the below code is very easy to understand.
class Student{
    String name;
    int age;
    String rollNo;
}
// now create a main class and then create and obj and assign values to the attributes and print them.
public class Main{
    public static void main(String [] args){
        Student s1 = new Student();
        s1.name = "Path4DSA";
        s1.age = 20;
        s1.rollNo = "1237";
        System.out.println( "Name of the student: " +  s1.name);
        System.out.println( "Age of the student: " +  s1.age);
        System.out.println( "Roll No of the student: " +  s1.rollNo);
    }
}