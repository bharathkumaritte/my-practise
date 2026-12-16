package polymorphism;

public class CalculatorDemo {

    public static void main(String[] args) {
        OverloadedCalculator c = new OverloadedCalculator(56, 45);
        c.addi(20, 40);
        c.addi(2, 0);
    }
}
