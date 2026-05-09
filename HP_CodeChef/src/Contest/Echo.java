package Contest;

import java.util.Arrays;
import java.util.Scanner;

public class Echo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int t = sc.nextInt();
		for (int k = 0; k < t; k++) {
			int n = sc.nextInt();
			int p = sc.nextInt();
			long[] arr = new long[n];
			for (int i = 0; i < n; i++) {
				arr[i] = sc.nextLong();
			}
			System.out.println(Echo(n, p, arr));
		}

	}

	private static long Echo(int n, int p, long[] arr) {
		long[] sec = new long[n + 1];
		for (int i = 0; i < n; i++) {
			sec[i + 1] = sec[i] ^ arr[i];
		}

		long[] max = new long[n - 1];
		for (int i = 0; i < n - 1; i++) {
			max[i] = sec[i + 1];
		}

		if (p == 1) {
			long min = max[0];
			for (long v : max) {
				if (v < min) {
					min = v;
				}
			}
			return min;
		} else if (p == n) {
			long t = sec[n];
			long mval= Long.MAX_VALUE;
			for (long val : max) {
				mval = Math.min(mval, t ^ val);
			}
			return mval;
		} else {
			Arrays.sort(max);
			long mxor = Long.MAX_VALUE;
			for (int i = 0; i < max.length - 1; i++) {
				mxor = Math.min(mxor, max[i] ^ max[i + 1]);
			}
			return mxor;
		}

	}
}