package oop;

/*Create a class named Mobile.
Requirements:
Create a static variable:

brand = "Samsung";

Create a static block that prints:

Mobile Store Opened

Create an instance block that prints:

Mobile Object Created

Declare instance variables:
model
price
color
In the main() method:
Create two mobile objects.
Assign values using the object reference.
Print all mobile details.
*/
public class Mobile {

    static String brand = "samsung";
    String model;
    int price;
    String colour;

    static {
        System.out.println("Mobile Store Opened");
    }

    {
        System.out.println("Mobile Object Created");
    }

    public static void main(String[] args) {
        Mobile m = new Mobile();
        Mobile m2 = new Mobile();
        m.model = "s20";
        m.colour = "black";
        m.price = 250000;
        m2.model = "s21";
        m2.colour = "pink";
        m2.price = 500000;
        System.out.println("brand :" + brand);
        System.out.println(
            "mobile 1\n" + "model :" + m.model + "\n colour:" + m.colour + "\nprise" + m.price
        );
        System.out.println();
        System.out.println(
            "mobile 2\n" + "model :" + m2.model + "\n colour:" + m2.colour + "\nprise" + m2.price
        );
    }
}
