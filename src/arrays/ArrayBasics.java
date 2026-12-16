package arrays;

import java.util.Scanner;

public class ArrayBasics {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enternthe size");
        int size = sc.nextInt();
        int[] b = new int[size];
        for (int i = 0; i < b.length; i++) {
            System.out.println("enter elements" + i);
            b[i] = sc.nextInt();
        }
        for (int ele : b) {
            System.out.println("elements are " + ele);
        }
        //int[] b= {2,4,5,13,7};
    }
}
