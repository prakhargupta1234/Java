package Contest;

import java.util.Scanner;

public class Max_Adds {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			long m = sc.nextLong();
			Long[] arr1 = new Long[n];
			Long[] arr2 = new Long[n];
			for (int j = 0; j < arr1.length; j++) {
				arr1[j] = sc.nextLong();
			}

			for (int j = 0; j < arr2.length; j++) {
				arr2[j] = sc.nextLong();
			}

			System.out.println(Max_Adds(n, m, arr1, arr2));
		}
	}

	private static long Max_Adds(int n, long m, Long[] arr1, Long[] arr2) {

		long k = Long.MIN_VALUE;
		long sum = 0;

		for (int i = n - 1; i >= 0; i--) {
			long val = arr1[i] + sum;
			if (val > k) {
				k = val;
			}
			sum += arr2[i];
		}

		long s = sum;
		long thold = k - s;

		long ans = 0;

		if (thold > m) {

			ans = m * k;
		} else if (thold <= 1) {

			ans = Sum(1, m) + (m * s);
		} else {

			long count = thold - 1;
			ans += count * k;

			long count2 = m - thold + 1;
			ans += Sum(thold, m) + (count2 * s);
		}

		return ans;
	}

	public static long Sum(long left, long right) {
		if (left > right)
			return 0;
		long count = right - left + 1;
		return count * (left + right) / 2;
	}

}
