package arrays;

public class TransposeJagged {

    public static void main(String[] args) {
        int arr[][] = {
            { 1, 2, 3, 4, 3, 4 },
            { 1, 5, 3, 2, 6 },
            { 3, 4, 5, 6 },
        };
        int max = 0;
        int[][] arr2;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length > max) {
                max = arr[i].length;
            }
        }
        arr2 = new int[max][arr.length];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr2[j][i] = arr[i][j];
            }
        }

        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                System.out.print(arr2[i][j]);
            }
            System.out.println();
        }
    }
}
