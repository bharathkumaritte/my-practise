package methods;

public class EmployeeDemo {

    public static void main(String[] args) {
        Employee e1 = new Employee(123, "bali");
        Employee e2 = new Employee(123, "bali");
        Employee e3 = new Employee(123, "bali");
        Employee e4 = new Employee(123, "bali");
        Employee emp[] = { e1, e2, e3, e4 }; //employee type data

        for (Employee b : emp) {
            System.out.println(b);
        }
    }
}
