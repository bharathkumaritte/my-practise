package methods;

import java.util.Random;
import java.util.Scanner;

// using methods to do rock paper scciror
public class RockPaperScissorsMethods {

    static int cscore;
    static int uscore;
    static int tie;

    public void gamestart() {
        System.out.println("choice 0 ->rock\n choice 1->paper\n choice 2->sciisor");

        Scanner sc = new Scanner(System.in);
        int uchoice = sc.nextInt();
        Random rc = new Random();
        //System.out.println("choice 0 ->rock\n choice 1->paper\n choice 2->sciisor");
        //int uchoice=sc.nextInt();
        int cchoice = rc.nextInt(3);
        //System.out.println(" game starts");
        String arr[] = { "r", "p", "s" };
        if (0 > uchoice || uchoice > 2) {
            System.out.println("invalid input");
            return;
        }
        System.out.println(" game starts");
        String usc = arr[uchoice];
        String csc = arr[cchoice];
        System.out.println("computer choice is:" + csc);
        System.out.println("user choice is:" + usc);
        //game logic
        if (usc.equals(csc)) {
            tie++;
        } else if (
            (usc.equals("r") && csc.equals("s")) ||
            (usc.equals("p") && csc.equals("r")) ||
            (usc.equals("s") && csc.equals("p"))
        ) {
            System.out.println("user wins  the match");
            uscore++;
        } else {
            System.out.println("computer winns the match");
            cscore++;
        }
    }

    public void score() {
        System.out.println("computer score is :" + cscore);
        System.out.println("user score is :" + uscore);
        System.out.println("tie score is :" + tie);
    }

    public static void main(String[] args) {
        RockPaperScissorsMethods r = new RockPaperScissorsMethods();
        //		r.gamestart();
        Scanner sc = new Scanner(System.in);
        //		r.score();
        System.out.println(" game menu:\n 1.startgame\n 2->score\n 3->exit");
        boolean start = true;
        while (start) {
            //Scanner sc=new Scanner(System.in);
            System.out.println("enter choice ");
            int uchoice = sc.nextInt();
            switch (uchoice) {
                case 1:
                    r.gamestart();
                    break;
                case 2:
                    r.score();
                    break;
                case 3:
                    System.out.println(" thankyou for playing and come again & play");
                    start = false;
                    break;
                default:
                    System.out.println("inavalid choice ");
            }
        }
    }
}
