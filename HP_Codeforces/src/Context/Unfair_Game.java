package Context;

import java.util.Scanner;

public class Unfair_Game {

	public static void main(String[] args) {
		calculate();
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			long n = sc.nextLong();
			long k = sc.nextLong();
			System.out.println(Unfair_Game(n, k));
		}
	}

	static long[][] nCr = new long[32][32];

	static void calculate() {
		for (int i = 0; i < 32; i++) {
			nCr[i][0] = 1;
			for (int j = 1; j <= i; j++)
				nCr[i][j] = nCr[i - 1][j - 1] + nCr[i - 1][j];
		}
	}

	private static long Unfair_Game(long n, long k) {
		int d = 0;
		long temp = n;
		while (temp > 1) {
			temp >>= 1;
			d++;
		}

		long w = 0;

		for (int i = 0; i < d; i++) {
			for (int c = 0; c <= i; c++) {
				if (i + 1 + c <= k) {
					w += nCr[i][c];
				}
			}
		}

		if (d + 1 <= k)
			w++;

		return n - w;
	}
}
