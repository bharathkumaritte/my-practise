package polymorphism;

import java.util.Scanner;

public class MovieDemo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Movie m = new Movie();
        m.booktic(2);
        m.booktic(2, true);
        m.booktic(2, true, 0.5);
    }
}
