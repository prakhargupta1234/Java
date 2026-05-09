package Contest;

import java.util.Scanner;

public class Zero_Permutation_Score {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			System.out.println(Zero_Permutation_Score(n));
		}
	}

	private static int Zero_Permutation_Score(int n) {
		if (n <= 2) {
			return 0;
		}
		int num = n / 2;

		if (n % 2 == 0) {
			int ans = num - 1;
			return ans * ans;
		} else {
			return num * (num - 1);
		}
	}
}
