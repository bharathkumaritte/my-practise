package inheritance;

/*Requirements:
Create a parent class BankAccount.
Create child classes:
SavingsAccount
CurrentAccount
FixedDepositAccount
Declare a method calculateInterest(double amount) in the parent class.
Override the method in all child classes.
Use different interest rates for each account.
Create an array of parent class references and store different child objects.
Iterate through the array and calculate interest.
Interest rates:
Account Type
Interest Rate
Savings Account
4%
Current Account
2%
Fixed Deposit
7%

*/
public class BankAccount {

    int amount;

    public void calculateInterest(double amount) {
        System.out.println("Bank Account Interest");
    }

    public static void main(String[] args) {
        BankAccount[] b = {
            new SavingsAccount(200),
            new CurrentAccount(200),
            new FixedDepositAccount(200),
        };
        for (int i = 0; i < b.length; i++) {
            b[i].calculateInterest(b[i].amount);
        }
    }
}

class SavingsAccount extends BankAccount {

    public SavingsAccount(int amount) {
        this.amount = amount;
    }

    public void calculateInterest(double amount) {
        double interest = 4;
        System.out.println("  saving account intersert  " + amount * interest);
    }
}

class CurrentAccount extends BankAccount {

    public CurrentAccount(int amount) {
        this.amount = amount; // TODO Auto-generated constructor stub
    }

    public void calculateInterest(double amount) {
        double interest = 2;
        System.out.println("currrent account intersrt is " + amount * interest);
    }
}

class FixedDepositAccount extends BankAccount {

    public FixedDepositAccount(int amount) {
        this.amount = amount;
    }

    public void calculateInterest(double amount) {
        double interest = 7;
        System.out.println("fixeddeposit account intersrt is " + amount * interest);
    }
}
