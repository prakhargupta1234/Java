package Contest;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Scanner;

public class GCND {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();

		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int[] arr = new int[n];
			for (int j = 0; j < n; j++) {
				arr[j] = sc.nextInt();
			}

			int max = max(arr);
			int mx = 0;
			int smx = 0;
			for (int j = 0; j < arr.length; j++) {
				if (arr[j] == max) {
					mx++;
				} else if (arr[j] == max - 1) {
					smx++;
				}
			}

			if (mx >= 2) {
				System.out.println(max - 1);
			} else if (smx == n - 1) {
				System.out.println(max - 2);

			} else {
				System.out.println(max - 1);
			}
		}
	}

	public static int max(int[] arr) {
		int max = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
		}
		return max;
	}

}
