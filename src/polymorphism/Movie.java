package polymorphism;

/*Implement the following methods:
bookTicket(int tickets)
Calculate the total amount for the given number of tickets.
Assume the price of one ticket is ₹200.
bookTicket(int tickets, boolean isPremium)
If isPremium is true, ticket price is ₹350 each.
Otherwise, ticket price is ₹200 each.
bookTicket(int tickets, boolean isPremium, double discount)
Calculate the total amount.
Apply the given discount percentage.
Display the final payable amount.
Write a main() method to call all three overloaded methods.
*/
public class Movie {

    int price;

    //public void booktic() {
    //	System.out.println(" total amount for movie tickets  booking");
    //}
    public void booktic(int ticket) {
        System.out.println("total number of tickets is" + ticket);
        System.out.println("total for this" + ticket * 200);
    }

    public void booktic(int ticket, boolean prem) {
        if (prem == true) {
            price = 350;
        } else {
            price = 200;
        }
    }

    public void booktic(int ticket, boolean prem, double dis) {
        double total = ticket * price * dis;
        System.out.println("total amount is" + total);
    }

    public void display() {
        System.out.println();
    }
}
