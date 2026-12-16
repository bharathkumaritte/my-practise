package methods;

import java.util.Scanner;

public class Restaurant {

    public void resDetails() {
        System.out.println(" resuat name is bharath foods");
        System.out.println(" location is near kphb");
    }

    public int Foodbill(int quan, int prise) {
        return quan * prise;
    }

    public double gst(int amount) {
        return amount * 0.1;
    }

    public Boolean Open(Boolean check) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the time of visiting in 24 format");
        int time = sc.nextInt();
        if (9 < time && time < 17) {
            System.out.println("restuart is is open");
            return true;
        } else {
            System.out.println(" not open");
            return false;
        }
    }

    public static void main(String[] args) {
        Restaurant a = new Restaurant();
        a.Open(true);
        System.out.println(a.Foodbill(2, 780));
    }
}
