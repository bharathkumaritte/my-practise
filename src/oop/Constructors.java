package oop;

public class Constructors {

    int sid;
    long phone;
    String stname;

    //	public void asign() {
    //		sid=45;
    //		phone=898921;
    //	stname="bhararth";}
    //default constucor
    public Constructors() {
        System.out.println("i am deafult  constructor");
    }

    public Constructors(int sid, String stname) {
        System.out.println("paramert 2 constructor");
    }

    public static void main(String[] args) {
        Constructors cs = new Constructors();
        Constructors cs2 = new Constructors(102, "ram");
    }
}
