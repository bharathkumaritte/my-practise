package basics.loops;

import java.util.Scanner;

//sumof nutatural num
public class NaturalNumberSum {

    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);
        int res = 0;
        int num = sc.nextInt();
        for (int i = 0; i <= num; i++) {
            res += i;
        }
        System.out.println(res);
    }
}
