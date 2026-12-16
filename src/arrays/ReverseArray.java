package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] b = { 1, 2, 3, 4, 5, 6, 0, 1, 3, 4, 3, 3, 5 };
        int big = b[0];

        //REVERSE ORDER CODE
        /*
		 * for(int i=b.length-1;i>=0;i--) {
			System.out.println(b[i]);
		}
		*/

        // SUM OF ARRAAY ELEMNTS
        //		for(int i=0;i<b.length;i++) {
        //			 sum= sum+b[i];
        //		}
        //		System.out.println("total sum "+sum);

        //Highest elements in array
        //		for(int i=0;i<b.length;i++) {
        //			if(big<b[i]) {
        //				big=b[i];
        //			}
        //			}
        //			System.out.println("bigeest elemts "+big);

        //SMALLEST ELEMNT
        //		for(int i:b) {
        //			if(i<big) {
        //				big=i;
        //			}
        //		}
        //		System.out.println(big);

        // array in accending order
        //		Arrays.sort(b);//it will sort the array
        //		for(int i:b) {
        //			System.out.print(i);
        //		}

        //DESENDING ORDER
        //		Arrays.sort(b);
        //		for(int i=b.length-1;i>=0;i--) {
        //			System.out.print(" "+b[i]);
        //			}
        // DUPLICATE ELEMENTS                  starting ->  (i)------------------->|
        for (int i = 0; i < b.length; i++) {
            //                        1,2,3,4,5,6,0,1,3,4,5,
            for (int j = i + 1; j < b.length; j++) {
                //                   (j)---------------->|
                if (b[i] == b[j]) {
                    System.out.print(b[i] + " ");
                }
            }
        }
    }
}
