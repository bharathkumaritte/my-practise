package arrays;

public class Fibonacci {

    public static void main(String[] args) {
        //fibonachi seq
        //		int ar[]=new int[11];
        //		ar[0]=0;
        //		ar[1]=1;
        //		for(int i=2;i<=10;i++) {
        //			ar[i]=ar[i-1]+ar[i-2];}
        //			for(int j=0;j<ar.length;j++) {
        //		System.out.print(ar[j]+" ");}
        //

        //unique num
        int ar[] = { 1, 2, 3, 4, 3, 5, 6, 2, 7, 9, 9, 0 }; //2,3,9
        for (int i = 0; i < ar.length; i++) {
            int counter = 0;
            for (int j = 0; j < ar.length; j++) {
                if (i != j && ar[i] == ar[j]) {
                    counter++;
                }
            }
            if (counter > 0) {
                System.out.println(" non unique num are " + ar[i]);
            } else {
                System.out.println(" unique num are " + ar[i]);
            }
        }
    }
}
