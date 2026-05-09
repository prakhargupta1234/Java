package Lec6;

import java.util.Scanner;

public class shopping_game {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t > 0) {
            int a = sc.nextInt(); // Aayush max
            int h = sc.nextInt(); // Harshit max

            int turn = 1;    // turn number (1-based)
            int asum = 0;    // Aayush's total bought
            int hsum = 0;    // Harshit's total bought

            while (true) {
                if (turn % 2 != 0) {
                    // Aayush's turn (odd turn)
                    if (asum + turn > a) {
                        System.out.println("Harshit"); // Aayush can't buy → he loses
                        break;
                    }
                    asum += turn;
                } else {
                    // Harshit's turn (even turn)
                    if (hsum + turn > h) {
                        System.out.println("Aayush"); // Harshit can't buy → he loses
                        break;
                    }
                    hsum += turn;
                }
                turn++;
            }

            t--;
        }

       
    }
}
