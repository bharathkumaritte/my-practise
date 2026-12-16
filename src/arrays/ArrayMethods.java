package arrays;

import java.util.Arrays;

public class ArrayMethods {

    public static void main(String[] args) {
        int arr[] = { 12, 34, 45, 1234, 23, 87 };
        System.out.println("order" + Arrays.toString(arr));
        Arrays.sort(arr);
        System.out.println("sorted" + Arrays.toString(arr));

        int a[] = { 10, 20, 3 };
        int b[] = { 10, 20, 3 };
        System.out.println(Arrays.equals(a, b));
        System.out.println(Arrays.compare(a, b));
        int index = Arrays.binarySearch(arr, 13); //sort first before  binary searach
        System.out.println("index " + index);
        int arr3[] = new int[5];
        System.out.println(Arrays.toString(arr3));
        Arrays.fill(arr3, 77);
        System.out.println(Arrays.toString(arr3));
        int arr4[] = { 2, 4, 5, 6, 7 };
        int[] cpy = Arrays.copyOf(arr4, 3);
        System.out.println("arr4 is :" + Arrays.toString(cpy));
        int[] ppy = Arrays.copyOf(arr3, 10);
        System.out.println(Arrays.toString(ppy));
        int[] py = Arrays.copyOfRange(arr, 2, 3);
        System.out.println(Arrays.toString(py));
        int[] ae = Arrays.copyOfRange(ppy, 0, 5);

        System.out.println(Arrays.toString(ae));
    }
}
