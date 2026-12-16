package arrays;

import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

    public static void main(String[] args) {
        String game[] = { "r", "s", "p" };
        Scanner sc = new Scanner(System.in);
        System.out.println("enter choice from (0-2)");
        int us = sc.nextInt();
        while (us < 0 || us >= 3) {
            System.out.println("invalid choice and choice again");
            us = sc.nextInt(); //us: is number  user number to be used for finding uc
        }
        String uc = game[us];
        System.out.println("user choice :" + uc); //uc:->user choice in string

        Random rm = new Random();
        int comch = rm.nextInt(3);
        String comchoice = game[comch];
        System.out.println("computer choice is " + comchoice); //computer choice converted in game array using random number  genreated
        if (
            (uc.equals("r") && comchoice.equals("s")) ||
            (uc.equals("p") && comchoice.equals("r")) ||
            (uc.equals("s") && comchoice.equals("p"))
        ) {
            System.out.println("user wins game");
        } else if (uc.equals(comchoice)) {
            System.out.println("game is tie");
        } else {
            // if it is not user won or  tie then game should be  computer won
            System.out.println("computer wins game");
        }
    }
}
