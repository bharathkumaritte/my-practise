package polymorphism;

public class BillDemo {

    public static void main(String[] args) {
        Bill b = new Bill();
        b.calbill(45);
        b.calbill(45, 4.56);
        b.calbill(45, 4.5, 6.78);
    }
}
