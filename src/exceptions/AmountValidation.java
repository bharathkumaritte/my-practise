package exceptions;

public class AmountValidation {

    static int bal = 1000;

    public static void Withdraw(int amt) throws InvalidAmountException {
        if (bal < amt) {
            throw new InvalidAmountException("bal is low \n check your balance  ");
        }
        bal = bal - amt;
        System.out.println("success \nbal:" + bal);
    }

    public static void main(String[] args) {
        try {
            Withdraw(2000);
        } catch (InvalidAmountException e) {
            System.out.println(e.getMessage());
        }
    }
}
