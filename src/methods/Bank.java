package methods;

public class Bank {

    double bal = 1000;

    //double amt;
    public double checkbal() {
        System.out.println("balance is ");
        return bal;
    }

    public void addmoney(double amt) {
        bal = bal + amt;
        System.out.println("sucess");
    }

    public double withdraw(double amt) {
        bal = bal - amt;
        return bal;
    }

    public void welcome() {
        System.out.println("welcometo bank");
    }

    public static void main(String[] args) {
        Bank bk = new Bank();
        bk.welcome();
        System.out.println(bk.withdraw(200));
        //System.out.println(	bk.addmoney(30));
    }
}
