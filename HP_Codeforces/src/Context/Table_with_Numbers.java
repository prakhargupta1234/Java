package Context;

import java.util.Scanner;

public class Table_with_Numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int h = sc.nextInt();
			int l = sc.nextInt();
			int[] arr = new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j] = sc.nextInt();

			}

			System.out.println(Table_with_Numbers(arr, n, h, l));
		}

	}

	private static int Table_with_Numbers(int[] arr, int n, int h, int l) {
		int ch = 0;
		int cl = 0;

		for (int i = 0; i < n; i++) {
			
			if (arr[i] <= h) {
				ch++;
			}
			if (arr[i] <= l) {
				cl++;
			}
		}

		int ans = Math.min(ch, Math.min(cl, n / 2));

		return ans;

	}

}
