package exceptions;

public class InventoryDemo {

    int prodid;
    String prodname;
    double price;
    int quantity;

    public InventoryDemo(int prodid, String prodname, double price, int quantity) {
        this.prodid = prodid;
        this.prodname = prodname;
        this.price = price;
        this.quantity = quantity;
    }

    public static void main(String[] args) {
        Inventory inv = new Inventory();
        try {
            inv.addProduct(new InventoryDemo(101, "Laptop", 45000, 10));
            inv.addProduct(new InventoryDemo(102, "Mouse", 500, 20));
            inv.addProduct(new InventoryDemo(103, "Keyboard", 1200, 15));
            inv.sellProduct(101, 3);
            inv.sellProduct(101, 10);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        inv.displatdetails();
    }
}

class Inventory {

    InventoryDemo item[] = new InventoryDemo[5];
    int count = 0;

    public void addProduct(InventoryDemo p) throws InvalidProductException {
        if (p.price <= 0) {
            throw new InvalidProductException("the price cant be less thanzero try again");
        }
        if (p.quantity < 0) {
            throw new InvalidProductException("the quantuty cant be less zero");
        }
        for (int i = 0; i < count; i++) {
            if (p.prodid == item[i].prodid) {
                throw new InvalidProductException(" duplite id not allowed");
            }
        }
        if (count == item.length) {
            throw new InvalidProductException(" items are fulled");
        }
        item[count] = p; // store in the next free slot
        count++; // one more product stored

        System.out.println("InventoryDemo Added Successfully!\n");
        System.out.println("InventoryDemo ID: " + p.prodid);
        System.out.println("InventoryDemo Name: " + p.prodname);
        System.out.println("Price: " + p.price);
        System.out.println("Quantity: " + p.quantity);
    }

    public void sellProduct(int prodid, int quantity)
        throws InsufficientStockException, ProductNotFoundException
    {
        for (int i = 0; i < count; i++) {
            if (item[i].prodid == prodid) {
                if (item[i].quantity < quantity) {
                    throw new InsufficientStockException(
                        "insuffient item quantity" +
                            "\nRequested Quantity: " +
                            quantity +
                            "\n" +
                            "Available Quantity:" +
                            item[i].quantity
                    );
                } else {
                    item[i].quantity = item[i].quantity - quantity;
                    System.out.println(
                        "InventoryDemo Sold Successfully!\r\n" +
                            "\r\n" +
                            "Sold Quantity: " +
                            quantity +
                            "\n" +
                            "Remaining Stock:" +
                            item[i].quantity
                    );
                }
                return;
            }
        }
        throw new ProductNotFoundException("product not availble");
    }

    public void displatdetails() {
        System.out.println(" InventoryDemo Inventory--> ");
        for (int i = 0; i < count; i++) {
            System.out.println(
                item[i].prodid +
                    " " +
                    item[i].prodname +
                    " " +
                    item[i].quantity +
                    " " +
                    item[i].price
            );
        }
    }
}
