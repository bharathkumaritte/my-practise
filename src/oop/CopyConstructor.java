package oop;

public class CopyConstructor {

    int pid;
    String name;
    double price;

    public CopyConstructor() {
        //default const
        this(102, "mob", 1000);
        System.out.println("default const");
    }

    public CopyConstructor(int pid, String name, double price) {
        this.pid = pid;
        this.name = name;
        this.price = price;
    }

    public void display() {
        System.out.println(pid + name + price);
    }

    public CopyConstructor(CopyConstructor p) {
        this.pid = p.pid;
        this.name = p.name;
        this.price = p.price;
    }

    public static void main(String[] args) {
        CopyConstructor cs = new CopyConstructor();
        cs.display();
        CopyConstructor cs2 = new CopyConstructor(cs);
        cs2.display();
    }
}
