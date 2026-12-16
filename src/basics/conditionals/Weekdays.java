package basics.conditionals;

/*days finder */
import java.util.Scanner;

public class Weekdays {

    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter week num");
        int d = sc.nextInt();
        switch (d) {
            case 1:
                System.out.println(" days is monDAY"); //()not needed in case
                break;
            case 2:
                System.out.println(" days is tuesday");
                break;
            case 3:
                System.out.println(" days is wedday");
                break;
            case 4:
                System.out.println(" days is thrusday");
                break;
            case 5:
                System.out.println(" days is friday");
                break;
            case 6:
                System.out.println(" days is satsday");
                break;
            case 7:
                System.out.println(" days is sunday");
                break;
            default:
                System.out.println("invalid");
        }
    }
}
