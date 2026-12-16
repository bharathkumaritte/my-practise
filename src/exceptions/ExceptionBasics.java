package exceptions;

import java.util.Scanner;

public class ExceptionBasics {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter first number");
        int fnum = sc.nextInt();
        System.out.println("enter 2nd number");
        int snum = sc.nextInt();
        try {
            int arr[] = new int[4];
            arr[3] = 89;
            int val = 90 / 10;
            int result = fnum / snum;
            System.out.println("result is " + result);
        } catch (ArithmeticException e) {
            System.out.println("enter demn as zero");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("array is out fobound");
        } catch (Exception e) {
            System.out.println("error;" + e.getMessage());
        } finally {
            System.out.println("tp closed connection");
        }
        System.out.println("remain 1000 lined --s of code");
    }
}
