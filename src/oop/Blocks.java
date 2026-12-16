package oop;

public class Blocks {

    int bid;
    String bname;
    static String deptname;

    static {
        deptname = "accounts";
        System.out.println("static block is executed");
    }

    {
        System.out.println("instance block");
        System.out.println("employee started");
    }

    public static void main(String[] args) {
        Blocks bc = new Blocks(); //  needed for insyance block to instaize
        bc.bid = 234;
        bc.bname = "kuamr";
        deptname = "cse";
        System.out.println(bc.deptname + " " + bc.bid + " " + bc.bname);
        String deptname = "haiudiu";

        Blocks bc2 = new Blocks();
        bc2.bid = 23224;
        bc2.bname = "kasdrwasuamr";
        System.out.println(bc2.deptname + " " + bc2.bid + " " + bc2.bname);
        System.out.println(deptname);

        Blocks bc3 = bc2; //bc3 is refrence var of bc2
        System.out.println(bc3.bid + " " + bc3.bname);
        bc3.bid = 23456;
        bc3.bname = "kumar";
        System.out.println(bc3.bid + " " + bc3.bname);
        System.out.println(bc2.deptname + " " + bc2.bid + " " + bc2.bname); // here both are refering same object than change one  other will change
    }
}
