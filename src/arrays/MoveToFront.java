package arrays;

public class MoveToFront {

    public static void main(String[] args) {
        int a[] = { 2, 0, 9, 7, 0, 5 };
        int j = a.length - 1;
        for (int i = a.length - 1; i >= 0; i--) {
            if (a[i] != 0) {
                a[j] = a[i];
                j--;
            }
        }

        while (j >= 0) {
            a[j] = 0;
            j--;
        }

        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
