package inheritance;

/*An online shopping application supports multiple payment methods. Each payment method processes payments differently.
Requirements:
Create a parent class Payment.
Create child classes:
UPIPayment
CreditCardPayment
NetBankingPayment
Define a method processPayment(double amount) in the parent class.
Override the method in all child classes.
Create a parent class reference and assign different child class objects.
Execute payment processing using runtime polymorphism.
*/
public class Payment {

    public void processPayment(int amount) {
        System.out.println("amount is:" + amount);
    }

    public static void main(String[] args) {
        UPI p = new UPI(2500);
        CreditCardPayment p2 = new CreditCardPayment(2500);
        NetBankingPayment p3 = new NetBankingPayment(2500);
    }
}
