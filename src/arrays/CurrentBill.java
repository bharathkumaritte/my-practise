package arrays;

import java.util.Scanner;

public class CurrentBill {

    public static void main(String[] args) {
        for (int i = 1; i < 6; i++) {
            Scanner sc = new Scanner(System.in);
            System.out.println("enter the units of customer" + i);
            int unit = sc.nextInt();
            int ppu;
            if (0 < unit && unit < 50) {
                ppu = 2;
                System.out.println("total  bill is " + unit * ppu);
            } else if (50 < unit && 75 > unit) {
                ppu = 4;
                System.out.println("total bill is " + unit * ppu);
            } else if (75 < unit && 100 > unit) {
                ppu = 7;
                System.out.println("total bill is " + unit * ppu);
            } else {
                ppu = 10;
                System.out.println("total bill is " + unit * ppu);
            }
        }
    }
}
