package projects.accounts;

public class AccountCreation {

    private String username;
    private String location;
    private String accnum;
    private String pin;
    private double balance;

    public void Account(
        String username,
        String location,
        String accnum,
        String pin,
        double balance
    ) {
        this.setUsername(username);
        this.setAccnum(accnum);
        this.setBalance(balance);
        this.setLocation(location);
        this.pin = pin;
    }

    public static void main(String[] args) {}

    public String getAccnum() {
        return accnum;
    }

    public void setAccnum(String accnum) {
        this.accnum = accnum;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}

class UserRegistry {

    AccountCreation user[] = new AccountCreation[50];
    int count = 0;

    public void adduser(AccountCreation u) throws InvalidAccountNumberException {
        for (int i = 0; i < count; i++) {
            if (u.getAccnum() == user[i].getAccnum()) {
                throw new InvalidAccountNumberException(" the account number has been taken");
            }
        }
        user[count] = u;
        count++;
        System.out.println("user Added Successfully!\n");
        System.out.println("accc ID: " + u.getAccnum());
        System.out.println("user  Name: " + u.getUsername());
        System.out.println("location: " + u.getLocation());
        System.out.println("balance:" + u.getBalance());
    }
}
