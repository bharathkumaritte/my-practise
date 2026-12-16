package basics.conditionals;

import java.util.Scanner;

/*ATM Cash Withdrawal
Read:
PIN
Correct PIN
Balance
Withdrawal Amount
Requirements:
Verify the PIN.
If the PIN is correct, check whether sufficient balance is available.
If successful, display:

Collect Your Cash

Otherwise, display appropriate messages.
*/
public class AtmWithdrawal {

    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);
        int pin = sc.nextInt();
        int balence = 10000;

        int cpin = 1000;
        if (pin == cpin) {
            System.out.println("corent pin and balence is " + balence);
        }
    }
}
