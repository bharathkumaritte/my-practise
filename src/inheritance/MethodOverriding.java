package inheritance;

class BaseEmployee {

    int salary = 60000;

    public void getsalry(int salary) {
        salary = 4000;
        System.out.println("my parent calass local sal:" + salary);
        System.out.println("my parents gobal salary :" + this.salary);
        this.m1();
    }

    public void m1() {
        System.out.println("parnt sclass m1");
    }
}

public class MethodOverriding extends BaseEmployee {

    MethodOverriding() {
        this.salary = 30000;
    }

    public void getsalry(int salary) {
        salary = 4000;
        System.out.println("my parent calass local sal:" + salary);
        System.out.println("my parents gobal salary :" + this.salary);
        this.m1();
    }

    public void m1() {
        System.out.println("parnt sclass m1");
    }
}
