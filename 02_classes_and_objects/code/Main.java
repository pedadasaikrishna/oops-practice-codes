class Employee{
    String empId;
    String empName;
    double salary;
}

public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        e1.empId = "p4d1";
        e1.empName = "Pawan Kalyan";
        e1.salary = 90000.0;

        Employee e2 = new Employee();
        e2.empId = "p4d2";
        e2.empName = "Bhai";
        e2.salary = 60000.0;

        Employee e3 = new Employee();
        e3.empId = "p4d3";
        e3.empName = "Prabhas";
        e3.salary = 55000.0;

        System.out.println("Employee 1:");
        System.out.println("ID: " + e1.empId);
        System.out.println("Name: " + e1.empName);
        System.out.println("Salary: " + e1.salary);

        System.out.println("\nEmployee 2:");
        System.out.println("ID: " + e2.empId);
        System.out.println("Name: " + e2.empName);
        System.out.println("Salary: " + e2.salary);

        System.out.println("\nEmployee 3:");
        System.out.println("ID: " + e3.empId);
        System.out.println("Name: " + e3.empName);
        System.out.println("Salary: " + e3.salary);
    }
}
