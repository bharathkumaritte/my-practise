package arrays;

import java.util.Random;
import java.util.Scanner;

public class CricketMatch {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        System.out.println("enter 1 for batting and 2 for bowling");
        int Inns = sc.nextInt();
        if (Inns == 1) {
            System.out.println("you have selected  batting");
            for (int i = 0; i < 6; i++) {
                System.out.println(" enter your number");
                int ps = sc.nextInt();
                Random rm = new Random();
                int cs = rm.nextInt(7); //0-6 score
                System.out.println("system number  is" + cs);
                if (ps != cs) {
                    sum = sum + ps;
                    System.out.println("score is" + sum);
                } else {
                    System.out.println("game over and your score is " + sum);
                    break;
                }
            }
        } else if (Inns == 2) {
            for (int i = 0; i < 6; i++) {
                System.out.println(" enter your number");
                int ps = sc.nextInt();
                Random rm = new Random();
                int cs = rm.nextInt(7); //0-6 score
                System.out.println("system number is" + cs);
                //System.out.println("score is"+su);
                if (ps != cs) {
                    sum = sum + cs;
                    System.out.println("score is " + sum);
                } else {
                    System.out.println("game over and system score is " + sum);
                    break;
                }
            }
        }
    }
}
