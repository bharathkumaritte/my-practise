package arrays;

public class ColumnSum {

    public static void main(String[] args) {
        //int arr[][]=new int[3][4];
        int sum = 0;
        int[][] arr = {
            { 1, 2, 3, 4 },
            { 2, 3, 4, 5 },
            { 6, 7, 8, 9 },
        };
        for (int i = 0; i < arr.length; i++) {
            int b = 0;
            sum = sum + arr[i][b];
            System.out.println("sum of colomn " + (i + 1) + "is" + sum);
            b++;
        }
    }
}
