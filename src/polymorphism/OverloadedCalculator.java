package polymorphism;

public class OverloadedCalculator {

    int a;
    int b;

    public OverloadedCalculator() {
        System.out.println("cal open");
    }

    public OverloadedCalculator(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public void addi(int a, int b) {
        System.out.println("addition is" + (a + b));
    }

    public void addi(int a, double b) {
        System.out.println(a + b);
    }

    public static void main(String[] args) {}
}
