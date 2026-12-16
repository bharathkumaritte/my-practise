package arrays;

public class TwoDArray {

    public static void main(String[] args) {
        //int[][] arr=new int[3][2];
        int[][] arr = {
            { 10, 20 },
            { 30, 40 },
            { 50, 60 },
        };
        //		arr[0][0]=10;
        //		arr[0][1]=20;
        //		arr[1][0]=30;
        //		arr[1][1]=60;
        //		arr[2][0]=34;
        //		arr[2][1]=23;
        //System.out.println("elements is "+arr[1][1]);// indiviaduall ele access
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                System.out.print(" " + arr[i][j]);
            }
            System.out.println();
        }
    }
}
