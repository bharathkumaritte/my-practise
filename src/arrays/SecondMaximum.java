package arrays;

public class SecondMaximum {

    public static void main(String[] args) {
        int a[] = { 1, 3, 4, 12, 9, 5, 6, 7, 8 };
        int min = a[0];
        int min2 = a[1];
        for (int i = 1; i < a.length; i++) {
            if (a[i] < min) {
                min2 = min; //if we don't take this statement  in constant increasing array the test case will fail
                min = a[i];
            } else if (a[i] > min && a[i] < min2) {
                min2 = a[i];
            }
        }
        System.out.println(min + " " + min2);
    }
}
