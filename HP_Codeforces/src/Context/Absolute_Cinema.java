package Context;

import java.util.Scanner;

public class Absolute_Cinema {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();

		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			long[] arr = new long[n];
			for (int j = 0; j < n; j++) {
				arr[j] = sc.nextLong();
			}

			long[] ans = Absolute_Cinema(n, arr);
			StringBuilder sb = new StringBuilder();
			for (int j = 0; j < ans.length; j++) {
				System.out.print(ans[j]+" ");
			}
			System.out.println();
			
		}
	}

	private static long[] Absolute_Cinema(int n, long[] arr) {
		long[] ans = new long[n];
		long start = 0;
		long check = 0;

		for (int i = 1; i < n - 1; i++) {
			ans[i] = (arr[i - 1] + arr[i + 1] - 2 * arr[i]) / 2;
			start += ans[i];
			check += ans[i] * i;
		}

		ans[n - 1] = (arr[0] - check) / (n - 1);
		ans[0] = arr[1] - arr[0] + start + ans[n - 1];

		return ans;
	}

}