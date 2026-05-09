package Contest;

import java.util.Scanner;

public class Exit_Door {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int[] arr = new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j] = sc.nextInt();
			}
			System.out.println(Exit_Door(arr, n));
		}

	}

	private static int Exit_Door(int[] arr, int n) {
		int ans = 0;
		for (int p = n; p >= 1; p--) {
			int pos = -1;
			for (int i = 0; i < n; i++) {
				if (arr[i] == p) {
					pos = i;
					break;
				}
			}
			int l = 0;
			int ri = 0;
			for (int i = 0; i < pos; i++)
				if (arr[i] != 0)
					l++;
			for (int i = pos + 1; i < n; i++)
				if (arr[i] != 0)
					ri++;

			ans += Math.min(l, ri);
			arr[pos] = 0;
		}
		return ans;
	}
}
