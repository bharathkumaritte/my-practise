package basics.conditionals;

import java.util.Scanner;

//swaping numbers//
public class Swap {

    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number a");
        int a = sc.nextInt();
        System.out.println("enter number b");
        int b = sc.nextInt();
        int c = a;
        a = b;
        b = c;
        System.out.println("swappednumber a" + a);
        System.out.println("swappednumber   b" + b);
    }
}
