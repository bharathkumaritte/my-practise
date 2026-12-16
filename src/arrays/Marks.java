package arrays;

public class Marks {

    public static void main(String[] args) {
        int[][] marks = {
            { 10, 20, 34 },
            { 30, 40, 45 },
            { 50, 60, 65 },
        };
        for (int i = 0; i < marks.length; i++) {
            int total = 0;
            for (int j = 0; j < marks[i].length; j++) {
                total = total + marks[i][j];
            }
            System.out.println("students " + (i + 1) + " total marks " + total);
        }
    }
}
