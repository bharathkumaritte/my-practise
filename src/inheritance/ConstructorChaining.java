package inheritance;

class ParentClass {

    public ParentClass() {
        this(56);
        System.out.println("parnrt class df con 1");
    }

    public ParentClass(int age) {
        this.m1();
        System.out.println("parent param con 2" + age);
    }

    public void m1() {
        System.out.println("paret para m1:3");
    }
}

public class ConstructorChaining extends ParentClass {

    public ConstructorChaining() {
        super();
        //this(34);
        System.out.println("i am def con ofchild 4 ");
    }

    public ConstructorChaining(int age) {
        this.m1();
        System.out.println("child para con ;5" + age);
    }

    public void m1() {
        System.out.println("i an child of m1 6");
    }

    public static void main(String[] args) {
        ConstructorChaining tc = new ConstructorChaining();
    }
}
