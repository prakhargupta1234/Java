package Context;

import java.util.Arrays;
import java.util.Scanner;

public class Reserved_Reversals {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();

		for (int k = 0; k < t; k++) {
			int n = sc.nextInt();
			int[] arr = new int[n];

			
			int mine = Integer.MAX_VALUE;
			int maxe = Integer.MIN_VALUE;
			int mino = Integer.MAX_VALUE;
			int maxo = Integer.MIN_VALUE;

			for (int i = 0; i < n; i++) {
				arr[i] = sc.nextInt();

				
				if (arr[i] % 2 == 0) {
					mine = Math.min(mine, arr[i]);
					maxe = Math.max(maxe, arr[i]);
				} else {
					mino = Math.min(mino, arr[i]);
					maxo = Math.max(maxo, arr[i]);
				}
			}

			if (Reserved_Reversals(n, arr, mine, maxe, mino, maxo)) {
				System.out.println("YES");
			} else {
				System.out.println("NO");
			}
		}
	}

	private static boolean Reserved_Reversals(int n, int[] a, int mine, int maxe, int mino, int maxo) {

		
		int[] b = new int[n];
		for (int i = 0; i < n; i++) {
			b[i] = a[i];
		}

		Arrays.sort(b);

		for (int i = 0; i < n; i++) {
			if ((a[i] % 2) != (b[i] % 2)) {
				return false;
			}
		}

		return true;
	}
}