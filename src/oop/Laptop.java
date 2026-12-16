package oop;

public class Laptop {

    String brand;
    String model;
    double price;

    public Laptop() {}

    public Laptop(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    public Laptop(Laptop l2) {
        this.brand = l2.brand;
        this.price = l2.price;
        this.model = l2.model;
        // TODO Auto-generated constructor stub
    }

    public void display() {
        System.out.println("brand:" + brand + "\n model" + model + "\n price" + price);
    }

    public static void main(String[] args) {
        Laptop l1 = new Laptop("dell", "s14", 25000);
        l1.display();
        System.out.println("laptop2");
        Laptop l2 = new Laptop(l1);
        l2.display();
    }
}
