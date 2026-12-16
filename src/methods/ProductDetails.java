package methods;

import java.util.Scanner;

public class ProductDetails {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(
            "enter the id, name, quality, discount , availble, price, code,company code, despriction"
        );
        int product_id = sc.nextInt();
        String Name = sc.next();
        int Quanlity = sc.nextInt();
        int discount = sc.nextInt();
        boolean availble = sc.nextBoolean();
        int price = sc.nextInt();
        String code = sc.next();
        String ccode = sc.next();
        String desc = sc.nextLine();
        System.out.println(
            " details of product is \n id:" +
                product_id +
                " \n name: " +
                Name +
                " \n number:" +
                Quanlity +
                "  \n discount:" +
                discount +
                "\n  availble:" +
                availble +
                "\n price " +
                price
        );
        double tprice = (price - discount) * Quanlity;
        System.out.println(
            " total ammont " + tprice + "\ncode:" + code + "\n ccode" + ccode + "\n desc " + desc
        );
    }
}
