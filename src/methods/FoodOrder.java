package methods;

import java.util.Scanner;

public class FoodOrder {

    // 1. Display menu
    public void displayMenu() {
        System.out.println("----- FOOD MENU -----");
        System.out.println("1. Piza  - Rs. 250");
        System.out.println("2. Burger - Rs. 150");
        System.out.println("3. Biryani  - Rs. 300");
        System.out.println("4. Sandwich    - Rs. 120");
        System.out.println("5. Fri Rice  - Rs. 200");
    }

    // 2. Calculate bill
    public double calculateBill(int quantity, double price) {
        double bill = quantity * price;
        return bill;
    }

    // 3. Calculate discount
    public double calculateDiscount(double bill) {
        double discount = 0;

        if (bill > 1000) {
            discount = bill * 0.10;
        }

        return discount;
    }

    // 4. Print bill---------------------------------
    public void printBill(String item, int quantity, double price, double bill, double discount) {
        System.out.println("\n----- FINAL BILL -----");
        System.out.println("Food Item: " + item);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: Rs. " + price);
        System.out.println("Total Bill: Rs. " + bill);
        System.out.println("Discount: Rs. " + discount);
        System.out.println("Final Amount: Rs. " + (bill - discount));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        FoodOrder obj = new FoodOrder();

        obj.displayMenu();

        System.out.println("Choose food item:");
        int choice = sc.nextInt();

        System.out.println("Enter quantity:");
        int quantity = sc.nextInt();

        String item = "";
        double price = 0;

        switch (choice) {
            case 1:
                item = "Pizza";
                price = 250;
                break;
            case 2:
                item = "Burger";
                price = 150;
                break;
            case 3:
                item = "Biryani";
                price = 300;
                break;
            case 4:
                item = "Sandwich";
                price = 120;
                break;
            case 5:
                item = "Fried Rice";
                price = 200;
                break;
            default:
                System.out.println("Invalid food choice");
                sc.close();
                return;
        }

        double bill = obj.calculateBill(quantity, price);

        double discount = obj.calculateDiscount(bill);

        obj.printBill(item, quantity, price, bill, discount);

        sc.close();
    }
}
