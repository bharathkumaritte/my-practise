package basics.conditionals;

import java.util.Scanner;

/*Display the following menu:
1. Pizza
2. Burger
3. Sandwich
4. Biryani
5. Coffee
Take the user's choice.
Using switch-case, display:
Item name
Price
Example:
Burger
Price = ₹120
If the choice is invalid, print:
*/

public class FoodMenu {

    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);
        System.out.println(
            "1. Pizza\r\n" + "2. Burger\r\n" + "3. Sandwich\r\n" + "4. Biryani\r\n" + "5. Coffee"
        );
        int c = sc.nextInt();
        switch (c) {
            case 1 -> System.out.println("pizza and prise is 120");
            case 2 -> System.out.println("burger prise is 150");
            case 3 -> System.out.println("sandisg prise 123");
            case 4 -> System.out.println("biriyani prise is 134");
            case 5 -> System.out.println("coofee is 24");
            default -> System.out.println("invalid");
        }
    }
}
