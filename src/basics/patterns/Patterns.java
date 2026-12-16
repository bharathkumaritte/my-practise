package basics.patterns;

public class Patterns {

    public static void main(String[] args) {
        //4*4 char pateern
        //	for(char i='D';i>='A';i--)//rows condition
        //		{
        //		for(char j ='D';j>='A';j--)//colm condition
        //			{
        //			System.out.print(" "+j);
        //		}
        //		System.out.println();
        //	}
        //FOR DIAGONAL STAR----------------------------------->
        //		for(int i=1;i<=4;i++) {
        //			for(int j=1;j<=4;j++) {
        //				if(i==j) {
        //					System.out.print(" * ");
        //				}
        //				else{
        //					System.out.print(" _ ");
        //				}
        //			}
        //			System.out.println();}
        //for cross pattern----------------------------------------->
        //		for(int i=1;i<=5;i++) {
        //			for(int j=1;j<=5;j++) {
        //				if(i==j||i+j==6) {
        //					System.out.print(" *");
        //				}
        //				else {
        //					System.out.print(" -");
        //				}
        //
        //			}
        //			System.out.println();
        //		}
        //pyarmid pattern-------------------------------->
        //		for(int i=1;i<=4;i++) {
        //			for(int j=1;j<=i;j++) {  // for reverse pyaramid  make only (j=4;j>=i;j--)
        //				System.out.print(" *");
        //			}
        //			System.out.println();
        //
        //		}
        //right side pattern----------------------->
        //		for(int i=1;i<=4;i++) {
        //			for(int j=1;j<=i;j++) {
        //				System.out.print(i);
        //
        //			}
        //			System.out.println();
        //		}
        //--------------------------------------->
        //		for(int i=1;i<=4;i++) {
        //			for(int j=1;j<=i;j++) {
        //				System.out.print(j);
        //
        //			}
        //			System.out.println();	}
        //--------------------------------------------->
        //		for(int i=4;i>=1;i--) {
        //			for(int j=1;j<=i;j++) {
        //				System.out.print(i);
        //
        //			}
        //			System.out.println();	}
        //--------------------------------------->
        //	for(int i=4;i>=1;i--) {
        //		for(int j=1;j<=i;j++) {
        //			System.out.print(j);
        //		}
        //		System.out.println();
        //	}
        //--------------------------------->
        //	for(int i=1;i<=4;i++) {
        //		for(int j=2;j<=i;j++) {
        //			System.out.print(" ");
        //		}
        //		for(int k=4;k>=i;k--) {
        //			System.out.print("*");
        //		}
        //		System.out.println();
        //	}
        //-------------------------------->
        //		for(int i=1;i<=4;i++) {
        //			for(int j=1;j<=4-i;j++) {
        //				System.out.print(" ");
        //			}
        //			for(int k=1;k<=i;k++) {
        //				System.out.print("*");
        //			}
        //			System.out.println();
        //		}
        //-------------------------------------->
        //		for(int i=1;i<=4;i++) {
        //			for(int j=1;j<=4-i;j++) {
        //				System.out.print(" ");
        //			}
        //			for(int k=1;k<=i;k++) {
        //				System.out.print(i);
        //			}
        //			System.out.println();
        //		}
        //---------------------------------------->
        //		for(int i=1;i<=4;i++) {
        //			for(int j=1;j<=4-i;j++) {
        //				System.out.print(" ");
        //			}
        //			for(int k=i;k>=1;k--) {
        //				System.out.print(k);
        //			}
        //			System.out.println();
        //		}
    }
}
