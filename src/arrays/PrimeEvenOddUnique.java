package arrays;

public class PrimeEvenOddUnique {

    public static void main(String[] args) {
        int ar[] = { 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        //FINDING even NUMBER
        //		for(int i=0;i<ar.length;i++) {
        //			if(ar[i]%2==0) {
        //				System.out.println("even"+ar[i]);
        //			}
        //			else {
        //				System.out.println("odd"+ar[i]);
        //			}
        //		}
        //finding prime number
        //int count=0;
        for (int i = 0; i < ar.length; i++) {
            int count = 0;
            for (int j = 1; j <= ar[i]; j++) {
                if (ar[i] % j == 0) {
                    count++;
                }
            }
            if (count == 2) {
                System.out.println("prime" + ar[i]);
            }
        }
    } //
}
