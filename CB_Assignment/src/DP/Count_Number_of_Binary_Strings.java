package DP;

import java.util.Scanner;

public class Count_Number_of_Binary_Strings {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            System.out.println(countBinaryStrings(n));
        }
    }

    static long countBinaryStrings(int n) {
        if (n == 1) return 2;
        if (n == 2) return 3;

        long a = 2; 
        long b = 3; 
        long c = 0;

        for (int i = 3; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }

        return c;
    }
}