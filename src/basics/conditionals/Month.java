package basics.conditionals;

import java.util.Scanner;

/*Accept a number from 1 to 12.
Using switch-case, print the corresponding month.
Example:
Input: 7
Output: July
If the number is outside 1–12, print:
Invalid Month
*/
public class Month {

    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        switch (m) {
            case 1 -> System.out.println("jan");
            case 2 -> System.out.println("feb");
            case 3 -> System.out.println("mar");
            case 4 -> System.out.println("apr");
            case 5 -> System.out.println("may");
            case 6 -> System.out.println("jun");
            case 7 -> System.out.println("jul");
            case 8 -> System.out.println("aug");
            case 9 -> System.out.println("sep");
            case 10 -> System.out.println("oct");
            case 11 -> System.out.println("nov");
            case 12 -> System.out.println("des");
            default -> System.out.println("inavalid");
        }
    }
}
