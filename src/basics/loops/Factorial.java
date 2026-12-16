package basics.loops;

import java.util.Scanner;

public class Factorial {

    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int fac = 1;
        for (int i = 1; i <= a; i++) {
            fac = fac * i;
        }
        System.out.println(fac);
    }
}
