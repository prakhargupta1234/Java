package Array_Assignment1;

import java.util.Scanner;

public class HelpRamu {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int c1 = sc.nextInt();
			int c2 = sc.nextInt();
			int c3 = sc.nextInt();
			int c4 = sc.nextInt();

			int n = sc.nextInt();// r
			int m = sc.nextInt();// c

			int[] risk = new int[n];
			int[] cab = new int[m];

			for (int j = 0; j < risk.length; j++) {
				risk[j] = sc.nextInt();

			}
			for (int j = 0; j < cab.length; j++) {
				cab[j] = sc.nextInt();
			}

			System.out.println(HelpRamu(c1, c2, c3, c4, n, m, risk, cab));

		}

	}

	public static int HelpRamu(int c1, int c2, int c3, int c4, int n, int m, int[] risk, int[] cab) {
		int rcost = 0;
		int ccost = 0;

		for (int i = 0; i < risk.length; i++) {
			rcost = rcost + Math.min(risk[i] * c1, c2);
		}

		rcost = Math.min(rcost, c3);

		for (int i = 0; i < cab.length; i++) {
			ccost = ccost + Math.min(cab[i] * c1, c2);
		}

		ccost = Math.min(c3, ccost);

		int total = 0;
		total = Math.min(ccost + rcost, c4);
		return total;
	}

}
