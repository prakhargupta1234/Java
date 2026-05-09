package Contest;

import java.util.Scanner;

public class Subsequences_of_Subsequences {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int k = sc.nextInt();
			int[] arr = new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j] = sc.nextInt();
			}
			System.out.println(Subsequences_of_Subsequences(n, k, arr));

		}
	}

	private static int Subsequences_of_Subsequences(int n, int k, int[] arr) {
		if (n == k) {
			return 1;
		}

		boolean same = true;
		for (int i = 1; i < n; i++) {
			if (arr[i] != arr[0]) {
				same = false;
				break;
			}
		}
		if (same && k > 1) {
			return 1;
		}
		int rank = get_rank(arr);
		int ans = 1 << rank;
		return ans;
	}

	private static int get_rank(int[] arr) {

		int[] abs = new int[30];
		int rank = 0;
		for (int i = 0; i < arr.length; i++) {
			rank = rank + inset(abs, arr[i]);
		}
		return rank;
	}

	private static int inset(int[] abs, int i) {

		for (int bit = 29; bit >= 0; bit--) {

			if ((i & (1 << bit)) == 0) {
				continue;
			}
			if (abs[bit] == 0) {
				abs[bit] = i;
				return 1;

			}
			i = i ^ abs[bit];
		}
		return 0;
	}

}
