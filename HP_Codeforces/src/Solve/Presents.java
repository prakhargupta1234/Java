package Solve;

import java.util.Scanner;

public class Presents {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		int[] p = new int[n + 1];
		int[] result = new int[n + 1];

		for (int i = 1; i <= n; i++) {
			p[i] = sc.nextInt();
		}

		for (int i = 1; i <= n; i++) {
			result[p[i]] = i;
		}

		for (int i = 1; i <= n; i++) {
			System.out.print(result[i] + " ");
		}
	}
}