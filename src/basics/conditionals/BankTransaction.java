package basics.conditionals;

import java.util.Scanner;

/*. Internet Banking Transaction
A customer wants to transfer money.
Read:
Account Balance
Transfer Amount
Account Status (true/false)
Requirements:
If the account is active, check whether the balance is sufficient.
If sufficient, display:

Transaction Successful

Otherwise, display:

Insufficient Balance

If the account is inactive, display:

Account Blocked
 */
public class BankTransaction {

    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter account statuss");
        boolean status = sc.nextBoolean();
        if (status == true) {
            System.out.println("enter balanve ");
            int balence = sc.nextInt();
            System.out.println("enter transfer");
            int tranfer = sc.nextInt();
            if (balence > tranfer) {
                balence = balence - tranfer;
                System.out.println("transtion sucess and remaining balence is " + balence);
            } else {
                System.out.println("not successfull and insuffients balence");
            }
        } else {
            System.out.println("account is not activwe");
        }
    }
}
