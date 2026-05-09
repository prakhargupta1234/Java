package Contest;

import java.util.Scanner;

public class Counting_MEX_Is_Fun {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Counting_MEX_Is_Fun();
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int k = sc.nextInt();
			if (n == 1) {
				
				if (k==1) {
					System.out.println(1);
				}else {
					System.out.println(0);
				}
			} else if (n == 2) {
				
				if (k==3) {
					System.out.println(2);
				}else {
					System.out.println(0);
				}
			} else {
				int j = k - 3;
				if (j < 0 || j > n - 2) {
					System.out.println(0);
				} else {
					System.out.println(st[n][j]);
				}
			}
		}
	}

	static final long modulo = 1_000_000_007;
	static long[][] st;

	private static void Counting_MEX_Is_Fun() {
		int MAX_N = 5005;
		st = new long[MAX_N][MAX_N];

		st[2][0] = 2;

		for (int i = 3; i < MAX_N; i++) {
			for (int j = 0; j <= i - 2; j++) {
				long star = 0;
				long stop = 0;

				star = (st[i - 1][j] * (i - 2)) % modulo;

				if (j > 0) {
					stop = (st[i - 1][j - 1] * 2) % modulo;
				}

				st[i][j] = (star + stop) % modulo;
			}
		}
	}
}



