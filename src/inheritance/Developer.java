package inheritance;

public class Developer extends Employee {

    public void writingcode() {
        System.out.println("stat codeimg");
    }

    public static void main(String[] args) {
        Employee emp = new Employee();
        Developer dev = new Developer();
        dev.id = 102;
        dev.name = "bharath";
        dev.sal = 25687;
        dev.empDetails();
        dev.writingcode();
        emp.id = 101;
        emp.name = "kaydi";
        emp.sal = 2337772;
        emp.empDetails();
        //	emp.writingcode();
        System.out.println(emp.getClass());
    }
}
