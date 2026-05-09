package TwoDArrayAssignment;

import java.util.Arrays;
import java.util.Scanner;

public class AggressiveCows {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int c = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println(Aggressive(arr, c));
	}

	public static int Aggressive(int[] arr, int c) {
		int ans = 0;
		int low = 0;
		int high = arr[arr.length - 1] - arr[0];
		while (low <= high) {
			int mid = (high + low) / 2;

			if (isItSafe(arr, c, mid) == true) {
				ans = mid;
				low = mid + 1;
			} else {
				high = mid - 1;
			}
		}
		return ans;
	}

	public static boolean isItSafe(int[] arr, int c, int mid) {
		Arrays.sort(arr);
		int pos = arr[0];
		int cow = 1;
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] - pos >= mid) {
				pos = arr[i];
				cow++;
			}
			if (cow==c) {
				return true;
			}
		}

		return false;

	}

}
