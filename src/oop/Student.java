package oop;

/*Create a class named Student.
Requirements:
Create a static block that prints:
Student Management System Started
Create an instance block that prints:
Student Object Created
Declare the following instance variables:
id
name
course
In the main() method:
Create two student objects.
Assign values using the object reference.
Print the details of both Student.
*/
public class Student {

    int sid;
    String sname;
    String scourse;

    static {
        System.out.println("Student Management System Started");
    }

    {
        System.out.println("Student Object Created");
    }

    public static void main(String[] args) {
        Student sc = new Student();
        Student sc2 = new Student();
        sc.sid = 01;
        sc.sname = "kuar";
        sc.scourse = "cse";
        System.out.println(
            "student id" + sc.sid + "\n student name" + sc.sname + "\n syudent course:" + sc.scourse
        );
        //Student sc2=new Student();
        sc2.sid = 21;
        sc2.sname = "zssdadkuar";
        sc2.scourse = " dsa  and cse";
        System.out.println(
            "student id " +
                sc2.sid +
                "\n student name" +
                sc2.sname +
                "\n syudent course:" +
                sc2.scourse
        );
    }
}
