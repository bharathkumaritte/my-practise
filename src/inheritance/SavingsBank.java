package inheritance;

public class SavingsBank extends Bank {

    int accno = 12345;

    public void display() {
        System.out.println("child display method");
    }

    public static void main(String[] args) {
        SavingsBank s = new SavingsBank();
        Bank b = new Bank();
    }
}
