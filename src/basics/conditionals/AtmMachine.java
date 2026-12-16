package basics.conditionals;

import java.util.Scanner;

/**Write a Java program that displays the following menu:
===== ATM MENU =====
1. Check Balance
2. Deposit Money
3. Withdraw Money
4. Mini Statement
5. Exit
Take the user's choice using Scanner.
*/

public class AtmMachine {

    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);
        int account = 20000;
        //int deposit= account+deposit;
        System.out.println(
            "1. Check Balance\r\n" +
                "2. Deposit Money\r\n" +
                "3. Withdraw Money\r\n" +
                "4. Mini Statement\r\n" +
                "5. Exit"
        );
        int menu = sc.nextInt();
        switch (menu) {
            case 1:
                System.out.println("check balence is" + account);
                break;
            case 2:
                System.out.println("deposit money");
                System.out.println("enter deposit");
                int deposit = sc.nextInt();
                deposit = account + deposit;
                System.out.println("balance" + deposit);
                break;
            case 3:
                System.out.println(" withdraw money\n" + " enter withdraw");
                int widraw = sc.nextInt();
                widraw = account - widraw;
                System.out.println("remaning " + widraw); //here instead of +widraw we can use "(account-widraw)"
                break;
            case 4:
                System.out.println("mini");
                break;
            case 5:
                System.out.println("exit  and thankyou for visit");
            default:
                System.out.println("invalid ");
        }
    }
}
