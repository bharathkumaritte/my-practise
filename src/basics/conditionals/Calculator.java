package basics.conditionals;

import java.util.Scanner;

/*Accept
First number
Second number
Operator (+, -, *, /, %)
Example:
Enter first number: 20
Enter second number: 5
Enter operator: *
Using switch-case, perform the selected operation.
If an invalid operator is entered, print:
Invalid Operator
*/
public class Calculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("select number according to Operator (1+, 2-, 3*, 4/, 5%)");
        int c = sc.nextInt();
        // char operator = '+'; // Storing the symbol as a character

        switch (c) {
            case 1 -> System.out.println("result is" + (a + b)); //(a + b);
            case 2 -> System.out.println("resultis " + (a - b)); //a - b;
            case 3 -> System.out.println("resultis " + a * b); //a * b;
            case 4 -> System.out.println("resultis " + a / b); //a / b;
            case 5 -> System.out.println("resultis " + (a % b));
            default -> System.out.println("invalid"); //a%b;
        }
    }
}
