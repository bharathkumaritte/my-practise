package arrays;

public class MoveZeros {

    public static void main(String[] args) {
        int j = 0;
        int a[] = { 2, 0, 8, 6, 0 };
        for (int i = 0; i < a.length; i++) {
            if (a[i] != 0) {
                int tenp = a[i];
                a[i] = a[j];
                a[j] = tenp;
                j++;
            }
        }
    }
}
