package methods;

public class CommandLineSalary {

    int age = 23;

    public static void main(String[] args) {
        //int age=24;
        int total = 0;
        //CommandLineSalary dd= new CommandLineSalary();
        //System.out.println(dd.age);
        System.out.println(args[0] + args[1]);
        //anual salry through wrapper and command linne
        //	for(int i=0;i<=12;i++) {
        //	int num[i]= new Integer.parseInt(args[i]);
        //	//int total=0;
        //	 total=total+num;
        //	}
        int m1 = Integer.parseInt(args[0]);
        int m2 = Integer.parseInt(args[1]);
        int m3 = Integer.parseInt(args[2]);
        int m4 = Integer.parseInt(args[3]);
        int m5 = Integer.parseInt(args[4]);
        int m6 = Integer.parseInt(args[5]);
        total = m1 + m2 + m3 + m4 + m5 + m6;
        System.out.println("total salary " + total);
    }
}
