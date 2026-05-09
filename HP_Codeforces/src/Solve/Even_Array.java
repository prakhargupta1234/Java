package Solve;

import java.util.Scanner;

public class Even_Array {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for (int k=0;k<t;k++) {
            int n = sc.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            int evenMismatch = 0;
            int oddMismatch = 0;

            for (int i = 0; i < n; i++) {
                if (i % 2 != a[i] % 2) {
                    if (i % 2 == 0) evenMismatch++;
                    else oddMismatch++;
                }
            }

            if (evenMismatch != oddMismatch) {
                System.out.println(-1);
            } else {
                System.out.println(evenMismatch);
            }
        }
    }
}