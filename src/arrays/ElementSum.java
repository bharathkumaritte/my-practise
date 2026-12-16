package arrays;

public class ElementSum {

    //change to movie booking
    public static void main(String[] arg) {
        int arr2[][];
        int arr[][] = {
            { 1, 0, 1, 0, 1 },
            { 1, 0, 1, 1, 1 }, //example for jagged array
            { 0, 0, 0, 0, 1 },
        };
        arr2 = new int[arr[0].length][arr.length];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                //arr2=new int[arr.l][i]
                //			if(arr[i][j]==1) {
                //				System.out.print("booked ");
                //			}
                //			else {
                //				System.out.print("vacent ");
                //			}
                arr2[j][i] = arr[i][j];
            }
            System.out.println();
            //		for(int k=0;k<arr2.length;i++) {
            //			for(int l=0;l<arr2[k].length;l++) {
            //				System.out.print(arr2[k][l]);
            //			}
            //
            //			System.out.println();
            //		}
        }
        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                System.out.print(arr2[i][j]);
            }
            System.out.println();
        }
    }
}
