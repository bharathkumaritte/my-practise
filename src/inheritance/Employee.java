package inheritance;

public class Employee {

    int id;
    String name;
    double sal;

    //	public Employee(int id, String name, double sal) {
    //		this.id=id;
    //		this.name=name;
    //		this.sal=sal;

    // TODO Auto-generated constructor stub

    public void empDetails() {
        System.out.println("nameis" + name);
        System.out.println("id is" + id);
        System.out.println("salary is" + sal);
    }
}
