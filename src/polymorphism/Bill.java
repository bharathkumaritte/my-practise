package polymorphism;

/*Implement the following methods:
calculateBill(int units)
Charge ₹8 per unit.
Display the total bill.
calculateBill(int units, double serviceCharge)
Calculate the bill amount.
Add the service charge.
Display the final bill.
calculateBill(int units, double serviceCharge, double tax)
Calculate the bill amount.
Add the service charge.
Apply the given tax percentage.
Display the final amount to be paid.
*/
public class Bill {

    public void calbill(int units) {
        System.out.println("number of units is" + units);
        System.out.println("total bill 8perunit" + units * 8);
    }

    public void calbill(int units, double serchar) {
        System.out.println("total with serivice tax" + (units * 8 + serchar));
    }

    public void calbill(int units, double serchar, double tax) {
        System.out.println(" total amonut to pay after with tax" + (units * 8 + serchar + tax));
    }
}
