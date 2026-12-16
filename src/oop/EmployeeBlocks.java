package oop;

/*Create a class named Employee.
Requirements:
Create a static variable:

companyName = "ABC Technologies";

Create a static block that prints:

Company Information Loaded

Create an instance block that prints:

Employee Object Created

Declare instance variables:
empId
empName
salary
In the main() method:
Create three employee objects.
Assign values using the object reference.
Print the company name and employee details.
*/
public class EmployeeBlocks {

    int empId;
    String empName;
    int salary;
    static String companyName = "ABC Technologies";

    static {
        System.out.println("Company Information Loaded");
    }

    {
        System.out.println("Employee Object Created");
    }

    public static void main(String[] args) {
        EmployeeBlocks e1 = new EmployeeBlocks();
        EmployeeBlocks e2 = new EmployeeBlocks();
        EmployeeBlocks e3 = new EmployeeBlocks();
        e1.empId = 01;
        e1.empName = "kussfdmar";
        e1.salary = 2345236;
        e2.empId = 01;
        e2.empName = "kusadfmar";
        e2.salary = 231456;
        e3.empId = 01;
        e3.empName = "kumsadar";
        e3.salary = 2356456;
        System.out.println(companyName + " | " + e1.empId + " | " + e1.empName + " | " + e1.salary);
        System.out.println(companyName + " | " + e2.empId + " | " + e2.empName + " | " + e2.salary);
        System.out.println(companyName + " | " + e3.empId + " | " + e3.empName + " | " + e3.salary);
    }
}
