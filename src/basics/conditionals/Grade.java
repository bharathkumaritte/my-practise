package basics.conditionals;

import java.util.Scanner;

public class Grade {

    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter grade");
        char grade = sc.next().charAt(0);
        switch (grade) {
            case 'A', 'a' -> System.out.println(" excellent");
            case 'B', 'b' -> System.out.println(" good");
            case 'C', 'c' -> System.out.println(" normal");
            case 'D', 'd' -> System.out.println(" need improvement");
            case 'E', 'e' -> System.out.println(" wawste");
            case 'F', 'f' -> System.out.println(" go home");
            default -> System.out.println("in valid gradde");
        }
    }
}
