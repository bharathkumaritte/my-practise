package oop;

public class Employee {

    int empId;
    String empName;
    String dept;
    double sal;

    public Employee() {
        System.out.println("default");
    }

    public Employee(int empid, String empname, String dept, double sal) {
        this.dept = dept;
        this.empId = empid;
        this.empName = empname;
        this.sal = sal;
    }

    public void display() {
        System.out.println(
            " id:" + empId + "\n" + "dept:" + dept + "\n" + "sal:" + sal + "\n" + "name" + empName
        );
    }

    public static void main(String[] args) {
        Employee e1 = new Employee(101, "kuamr", "mangem", 25000);
        e1.display();
        System.out.println();
        Employee e2 = new Employee(102, "dasmr", "it", 75000);
        e2.display();
        System.out.println();
        Employee e3 = new Employee(103, "kgyumr", "law", 50000);
        e3.display();
    }
}
