package methods;

public class UsingMethods {

    public void displayEmplyedetails() {
        System.out.println("employee is bharath");
        System.out.println("employee  address is kurnool");
        System.out.println("employye salary is 12345");
    }

    public void dispaly(int empid, String empname) {
        System.out.println("id is:" + empid);
        System.out.println(" name is " + empname);
    }

    public int Anaualsalary(int salry) {
        return salry * 12;
    }

    public String Perform(String prm) {
        return " not good";
    }

    public static void main(String[] args) {
        UsingMethods usg = new UsingMethods();

        System.out.println(" anual salary " + usg.Anaualsalary(2500));
        usg.dispaly(125, "bharath");
        usg.displayEmplyedetails();
        System.out.println(usg.Perform(""));
    }
}
