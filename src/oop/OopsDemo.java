package oop;

public class OopsDemo {

    int sid;
    String sname;
    double smarks;
    static String instistute = "codegyan";

    public static void main(String[] args) {
        OopsDemo s1 = new OopsDemo();
        OopsDemo s2 = new OopsDemo();
        s1.sid = 100;
        s1.smarks = 87.98;
        s1.sname = "bharath";
        s2.sid = 20;
        System.out.println(s1);
        System.out.println(s2);
        s1.sname = "kumar";
        int a;
        System.out.println(instistute);
        String instistute = "kumar fuddnd  it";
        System.out.println(s1.sid);
        System.out.println(s2.sid);
        System.out.println(s1.sname);
        instistute = "bjauid";
        System.out.println(s1.instistute);
        System.out.println(instistute);
    }
}
