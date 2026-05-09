package Contest;

import java.util.Arrays;
import java.util.Scanner;

public class Mean_Difference {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			long[] arr = new long[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j] = sc.nextLong();
			}
			System.out.println(Mean_Difference(n, arr));

		}

	}
	private static long Mean_Difference(int n, long[] arr) {
        Arrays.sort(arr);
        long[] prefix = new long[n + 1];
        prefix[0] = 0;
        
        for (int i = 1; i <= n; i++) {
            prefix[i] = prefix[i - 1] + arr[i - 1];
        }

        long res = 0;

        for (int k = 1; k <= n; k++) {
            long sum=0;
            int check = k - 1;
            if (check == 0) {
                sum = arr[0];
            } else {
                sum = arr[0] + (prefix[n] - prefix[n - check]);
            }
            long av = sum / k;
            long d = av - arr[0];
            if (d > res) res = d;
        }

        for (int k = 1; k <= n; ++k) {
            long sum=0;
            int check = k - 1;
            if (check == 0) {
                sum = arr[n - 1];
            } else {
                sum = arr[n - 1] + prefix[check];
            }
            long av = sum / k;
            long d = arr[n - 1] - av;
            if (d > res) res = d;
        }

        return res;
    }
}