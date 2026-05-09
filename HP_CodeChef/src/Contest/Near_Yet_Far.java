package Contest;

import java.util.Scanner;

public class Near_Yet_Far {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int k = sc.nextInt();
			long[] arr = new long[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j] = sc.nextLong();
			}

			System.out.println(Near_Yet_Far(n, k, arr));

		}
	}

	private static long Near_Yet_Far(int n, int k, long[] arr) {
		if (n < 2) {
			System.out.println(0);

		}

		long max = 0;

		if (k== 2) {
			long odd = Long.MAX_VALUE, maxOdd = Long.MIN_VALUE;
			for (int i = 0; i < n; i += 2) {
				odd = Math.min(odd, arr[i]);
				maxOdd = Math.max(maxOdd, arr[i]);
			}
			max = Math.max(max, maxOdd - odd);

			long min = Long.MAX_VALUE, maxEven = Long.MIN_VALUE;
			for (int i = 1; i < n; i += 2) {
				min = Math.min(min, arr[i]);
				maxEven = Math.max(maxEven, arr[i]);
			}
			max = Math.max(max, maxEven - min);

		} else {
			
			long min = arr[0];
			long runningMax = arr[0];

			for (int j = 2; j < n; j++) {
				min = Math.min(min, arr[j - 2]);
				runningMax = Math.max(runningMax, arr[j - 2]);

				max = Math.max(max, Math.abs(arr[j] - min));
				max = Math.max(max, Math.abs(arr[j] - runningMax));
			}

			if (n > 3) {
				long idx = arr[1];
				for (int j = 3; j < n; j++) {
					idx = Math.min(idx, arr[j - 2]); 
				}
			}
			
		}

		return  max;
	}

}
